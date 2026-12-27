package ai.belalbox.ui.components

import org.junit.Assert.assertEquals
import org.junit.Test

/** The user-message marker counts the context blocks BelalBox added to a sent prompt (a plain search, no regex). */
class ContextBlocksTest {

    @Test
    fun countsWholeExpansionTagsOnly() {
        assertEquals(0, countContextBlocks("just a prompt"))
        assertEquals(1, countContextBlocks("<belalbox-expansion command=\"\">ctx</belalbox-expansion>\nhi"))
        assertEquals(2, countContextBlocks("<belalbox-expansion>a</belalbox-expansion><belalbox-expansion>b</belalbox-expansion>"))
        // a longer tag name is another tag (as the old `\b` pattern had it); the closing tag is not counted
        assertEquals(0, countContextBlocks("<belalbox-expansions>x</belalbox-expansions>"))
        // at the very end, and before a non-word character
        assertEquals(1, countContextBlocks("text <belalbox-expansion"))
        assertEquals(1, countContextBlocks("<belalbox-expansion-v2>"))
    }
}
