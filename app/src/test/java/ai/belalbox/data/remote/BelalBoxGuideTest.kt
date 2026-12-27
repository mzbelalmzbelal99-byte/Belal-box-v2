package ai.belalbox.data.remote

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class BelalBoxGuideTest {
    private val docs = linkedMapOf(
        "references/app.md" to "## Chat\nChoose a model in the composer.",
        "references/settings.md" to """
            ## Settings → Agents → Claude Code → Permission rules
            - Allowed commands
            ## Settings → Agents → Codex → Permissions
            - Permission mode (search terms: sandbox ask auto)
        """.trimIndent(),
        "SKILL.md" to "# BelalBox"
    )

    @Test fun onlyALeadingCommandLoadsTheGuideAndPreservesTheDraft() {
        val typed = "  /belal How do I use /compact?\nKeep \"this\" & <that>."
        assertEquals("How do I use /compact?\nKeep \"this\" & <that>.", BelalBoxGuide.question(typed))
        val outgoing = PromptExpansion.withGuide(typed, "Read ~/guide/SKILL.md")
        assertTrue(outgoing.contains("Read ~/guide/SKILL.md"))
        assertTrue(outgoing.contains("How do I use /compact?"))
        assertEquals(typed, PromptExpansion.collapse(outgoing))
        assertEquals(listOf(2..7), PromptExpansion.commandRanges(typed))
        assertEquals("", BelalBoxGuide.question("/belal"))
        for (other in listOf("What is /belal", "/belal-test", "/belal/project", "x/belal", "/belal:other")) {
            assertNull(BelalBoxGuide.question(other))
        }
    }

    @Test fun aPreexistingCustomCommandStillWins() {
        val old = CustomSlashCommand("belal", expansion = "old command")
        CustomSlashCommands.commands.add(old)
        try {
            assertNull(BelalBoxGuide.question("/belal hello"))
            assertTrue(PromptExpansion.expand("/belal hello").contains(old.expansion))
        } finally {
            CustomSlashCommands.commands.remove(old)
        }
    }

    @Test fun offlineAnswerIncludesTheCorrectAgentPathWithinBudget() {
        val excerpt = BelalBoxGuide.excerpts(docs, "Where is the Codex sandbox?", 275)
        assertTrue(excerpt.contains("Settings → Agents → Codex → Permissions"))
        assertTrue(excerpt.contains("Permission mode"))
        assertFalse(excerpt.contains("Claude Code"))
        assertTrue(excerpt.length <= 275)
    }

    @Test fun documentsAndVerifiedPathsLastOnlyForThisProcessAndHost() = runBlocking {
        val cache = BelalBoxGuide.ProcessCache()
        assertSame(docs, cache.files { docs })
        assertSame(docs, cache.files { error("assets already loaded") })
        assertEquals("phone", cache.path("phone") { "phone" })
        assertEquals("pc", cache.path("pc") { "pc" })
        assertEquals("phone", cache.path("phone") { error("already published") })
        val restarted = BelalBoxGuide.ProcessCache()
        assertEquals("updated", restarted.path("phone") { "updated" })
    }

    @Test fun overlappingRequestsShareTheFirstSuccessfulSync() = runBlocking {
        val cache = BelalBoxGuide.ProcessCache()
        val ready = CompletableDeferred<String>()
        val first = async(start = CoroutineStart.UNDISPATCHED) { cache.path("pc") { ready.await() } }
        val second = async(start = CoroutineStart.UNDISPATCHED) { cache.path("pc") { error("duplicate sync") } }
        ready.complete("verified")
        assertEquals("verified", first.await())
        assertEquals("verified", second.await())
    }

    @Test fun failedAndCancelledSyncsCanBeRetried() = runBlocking {
        val cache = BelalBoxGuide.ProcessCache()
        assertNull(cache.path("pc") { null })
        val pending = async(start = CoroutineStart.UNDISPATCHED) {
            cache.path("pc") { kotlinx.coroutines.awaitCancellation() }
        }
        pending.cancelAndJoin()
        assertEquals("ready", cache.path("pc") { "ready" })
    }

    @Test fun publishReusesFilesRepairsMissingReferencesAndIsolatesVersions() = runBlocking {
        val disk = mutableMapOf<String, String>()
        var writes = 0
        suspend fun sync() = BelalBoxGuide.publish(docs, { path, _ -> disk[path] }) { path, text ->
            writes++
            disk[path] = text
            true
        }
        val skill = requireNotNull(sync())
        assertTrue(skill.startsWith("~/.belalbox/guides/") && skill.endsWith("/belalbox/SKILL.md"))
        assertEquals(skill, sync())
        assertEquals(3, writes)
        disk.remove(skill.substringBeforeLast('/') + "/references/app.md")
        assertEquals(skill, sync())
        assertEquals(4, writes)
        docs["references/settings.md"] = "A new setting"
        assertNotEquals(skill, requireNotNull(sync()))
        assertEquals(6, disk.size)
    }

    @Test fun neverAdvertiseAnUnreadableOrConflictingPath() = runBlocking {
        assertNull(BelalBoxGuide.publish(docs, { _, _ -> null }) { _, _ -> true })
        assertNull(BelalBoxGuide.publish(docs, { _, _ -> null }) { _, _ -> false })
        assertNull(BelalBoxGuide.publish(docs, { _, _ -> "other data" }) { _, _ -> error("must not overwrite") })
    }
}
