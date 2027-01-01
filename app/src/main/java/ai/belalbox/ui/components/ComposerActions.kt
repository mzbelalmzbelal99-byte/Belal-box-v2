// Adapted from Mangi-11/Eta 0fbbd4b, AgentChatInputBar.kt, 2026-12-16, GPL-3.0.
package ai.belalbox.ui.components

import ai.belalbox.domain.model.ModelQuota
import ai.belalbox.i18n.L
import ai.belalbox.theme.AppColors
import ai.belalbox.theme.ChatType
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistAdd
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.HeadsetMic
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.Close1
import top.yukonga.miuix.kmp.icon.symbol.Send
import top.yukonga.miuix.kmp.symbol.rememberSymbolPainter

internal enum class ComposerAction { Inactive, Record, Transcribe, Send, Queue, Stop }

@Composable
internal fun ComposerActions(
    name: String,
    quota: ModelQuota?,
    familyColor: Color,
    onModel: () -> Unit,
    onAttach: () -> Unit,
    onCall: (() -> Unit)?,
    callActive: Boolean,
    onDictate: (() -> Unit)?,
    action: ComposerAction,
    blocked: String?,
    warning: Boolean,
    separateStop: Boolean,
    onStop: () -> Unit,
    onPrimary: () -> Unit
) {
    val button = if (rememberTalkBackOn()) 48.dp else 40.dp
    val colors = MaterialTheme.colorScheme
    val choices = LocalComposerChoices.current
    val feedback = androidx.compose.ui.platform.LocalHapticFeedback.current
    val callLabel = if (callActive) L.components.chatInputBar.openVoiceCall else L.components.chatInputBar.startVoiceCall
    val dictateLabel = L.components.chatInputBar.liveDictation
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val modelSpace = with(LocalDensity.current) { 96.sp.toDp() }
        val buttons = 3 + (if (separateStop) 1 else 0) + (if (onCall != null) 1 else 0) + (if (onDictate != null) 1 else 0)
        val overflow = onCall != null && onDictate != null && maxWidth < button * buttons + modelSpace
        val reserved = button * (if (overflow) buttons - 1 else buttons)
        val narrow = maxWidth - reserved < minOf(80.dp, modelSpace)
        val stacked = narrow && maxHeight >= 132.dp
        val model: @Composable (Modifier) -> Unit = { space ->
            Surface(
                onClick = {
                    feedback.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.ContextClick)
                    onModel()
                },
                modifier = space.heightIn(min = 48.dp)
                    .then(if (choices == null) Modifier else Modifier.chatAnchor(choices.model, 14.dp)),
                shape = RoundedCornerShape(14.dp), color = Color.Transparent
            ) {
                ComposerModelLabel(name, quota, familyColor)
            }
        }
        Column {
            if (stacked) model(Modifier.fillMaxWidth())
            Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
                // Tiny floating windows can scroll secondary tools without moving Stop or Send.
                Row(
                    Modifier.weight(1f).then(if (narrow) Modifier.horizontalScroll(rememberScrollState()) else Modifier),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AttachButton(button, onAttach)
                    // Match the width already reserved above while the new agent registers its menu.
                    if (choices != null) Box(Modifier.size(button)) { AgentControlsButton(button) }
                    if (!stacked) model(if (narrow) Modifier.width(modelSpace) else Modifier.weight(1f))
                    if (overflow && onCall != null && onDictate != null) {
                        val anchor = rememberChatAnchor()
                        var open by remember(anchor) { mutableStateOf(false) }
                        val toolTint = if (callActive) colors.primary else colors.onSurfaceVariant
                        IconButton({ open = true }, Modifier.size(button).chatAnchor(anchor, button / 2)) {
                            Icon(BelalIcons.More, "$callLabel, $dictateLabel", Modifier.size(22.dp).chatAnchorContent(anchor), tint = toolTint)
                        }
                        ChatDropdownMenu(anchor, open, { open = false }, visual = { Icon(BelalIcons.More, null) }) {
                            ChatMenuRow(callLabel, BelalIcons.Call, active = callActive) { open = false; onCall() }
                            ChatMenuRow(dictateLabel, BelalIcons.Voice) { open = false; onDictate() }
                        }
                    } else {
                        val toolShape = RoundedCornerShape(13.dp)
                        if (onCall != null) {
                            IconButton(onCall, Modifier.size(button).clip(toolShape)
                                .background(colors.onSurface.copy(alpha = .05f))
                                .semantics { if (callActive) stateDescription = L.common.active }) {
                                Icon(BelalIcons.Call, callLabel, Modifier.size(22.dp),
                                    tint = if (callActive) colors.primary else colors.onSurfaceVariant)
                            }
                        }
                        if (onDictate != null) {
                            IconButton(onDictate, Modifier.size(button).clip(toolShape)
                                .background(colors.onSurface.copy(alpha = .05f))) {
                                Icon(BelalIcons.Voice, dictateLabel, Modifier.size(22.dp), tint = colors.onSurfaceVariant)
                            }
                        }
                    }
                }
                if (separateStop) {
                    ComposerButton(ComposerAction.Stop, null, false, Modifier.size(button), onStop)
                }
                ComposerButton(action, blocked, warning, Modifier.size(button), onPrimary)
            }
        }
    }
}

@Composable
internal fun ComposerButton(
    action: ComposerAction,
    blocked: String?,
    warning: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val muted = blocked != null || action == ComposerAction.Inactive
    val flat by animateColorAsState(
        when {
            muted -> colors.onSurface.copy(alpha = if (colors.surface.luminance() < .5f) .10f else .06f)
            action == ComposerAction.Stop -> colors.onSurface
            warning -> AppColors.warning
            else -> colors.primary
        }, tween(160), label = "Composer action"
    )
    // Belal Box v2: the send/queue/record actions glow on a primary → tertiary gradient,
    // the flat states (muted, stop, warning) keep their animated colour.
    val gradient = !muted && action != ComposerAction.Stop && !warning
    val fill: Brush = if (gradient) Brush.linearGradient(listOf(colors.primary, colors.tertiary))
        else Brush.horizontalGradient(listOf(flat, flat))
    val ink = when {
        muted -> colors.onSurfaceVariant
        action == ComposerAction.Stop -> colors.surface
        warning -> if (AppColors.warning.luminance() > .18f) Color.Black else Color.White
        else -> if (maxOf(colors.primary.luminance(), colors.tertiary.luminance()) < .58f) Color.White
            else Color(0xFF14161B)
    }
    val label = when (action) {
        ComposerAction.Stop -> L.common.stop
        ComposerAction.Queue -> L.queue.add
        ComposerAction.Record -> L.components.chatInputBar.recordVoiceNote
        ComposerAction.Transcribe -> L.components.chatInputBar.recordAndTranscribe
        else -> L.common.send
    }
    val actionShape = RoundedCornerShape(13.dp)
    Box(modifier, contentAlignment = Alignment.Center) {
        Box(
            Modifier.size(36.dp)
                .then(
                    if (gradient) Modifier.border(0.75.dp, Color.White.copy(alpha = .24f), actionShape)
                    else Modifier
                )
                .background(fill, actionShape),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = action,
                transitionSpec = {
                    (fadeIn(tween(130)) + scaleIn(tween(160), initialScale = .72f)) togetherWith
                        (fadeOut(tween(90)) + scaleOut(tween(110), targetScale = .72f))
                },
                contentAlignment = Alignment.Center,
                label = "Composer glyph"
            ) { glyph ->
                when (glyph) {
                    ComposerAction.Stop -> Icon(BelalIcons.Stop, null, Modifier.size(14.dp), tint = ink)
                    ComposerAction.Queue -> Icon(BelalIcons.Queue, null, Modifier.size(19.dp), tint = ink)
                    ComposerAction.Record, ComposerAction.Transcribe -> Icon(BelalIcons.Mic, null, Modifier.size(19.dp), tint = ink)
                    else -> Icon(BelalIcons.Send, null, Modifier.size(19.dp), tint = ink)
                }
            }
        }
        // Only the glyph animates. Replacing this target cancels a down in progress
        // if, for example, the agent finishes before a finger lifts from Queue.
        key(action, blocked, warning) {
            Box(Modifier.matchParentSize().clip(RoundedCornerShape(16.dp))
                .clickable(enabled = action != ComposerAction.Inactive, role = Role.Button, onClick = onClick)
                .semantics {
                    contentDescription = label
                    if (blocked != null) stateDescription = blocked
                })
        }
    }
}

/** Use the space actually left by controls, voice and queue actions, including in a floating window. */
@Composable
internal fun ComposerModelLabel(name: String, quota: ModelQuota?, familyColor: Color) {
    val left = quota?.pillRemaining
    val pct = quota?.pillText
    val density = androidx.compose.ui.platform.LocalDensity.current
    BoxWithConstraints(
        Modifier.fillMaxWidth().padding(horizontal = 3.dp).chatAnchorContent(LocalComposerChoices.current?.model),
        contentAlignment = Alignment.CenterStart
    ) {
        val stacked = left != null && pct != null && maxWidth < with(density) { 154.sp.toDp() }
        val showChevron = maxWidth >= with(density) { 96.sp.toDp() }
        val showIcon = maxWidth >= with(density) { 190.sp.toDp() }
        @Composable
        fun QuotaLabel() {
            if (quota != null && left != null && pct != null) {
                val quotaTint = lerp(ai.belalbox.ui.models.quotaLeftColor(left), AppColors.onBackground, .20f)
                Text(
                    if (quota.pillIsWeekly) "7d $pct" else pct,
                    fontSize = 10.sp, lineHeight = 13.sp, fontWeight = FontWeight.SemiBold,
                    color = quotaTint,
                    maxLines = 1, overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(quotaTint.copy(alpha = 0.12f))
                        .padding(horizontal = 5.dp, vertical = 1.dp)
                        .clearAndSetSemantics {
                            contentDescription = if (quota.pillIsWeekly) L.components.a11y.quotaLeftWeekly(pct)
                                else L.components.a11y.quotaLeft(pct)
                        }
                )
            }
        }
        val pillColors = MaterialTheme.colorScheme
        Row(
            Modifier
                .clip(RoundedCornerShape(50))
                .background(pillColors.surfaceVariant.copy(alpha = .75f))
                .border(1.dp, pillColors.outlineVariant, RoundedCornerShape(50))
                .padding(horizontal = 9.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showIcon) {
                Icon(BelalIcons.Spark, null, tint = familyColor, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(5.dp))
            }
            Column(Modifier.weight(1f, fill = false)) {
                Text(
                    name, modifier = Modifier.clearAndSetSemantics {
                        contentDescription = "$name, ${L.components.chatInputBar.switchModel}"
                    }, style = ChatType.effort, fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface, maxLines = 1, overflow = TextOverflow.Ellipsis
                )
                if (stacked) QuotaLabel()
            }
            if (!stacked && pct != null) {
                Spacer(Modifier.width(5.dp))
                QuotaLabel()
            }
            if (showChevron) {
                Spacer(Modifier.width(3.dp))
                Icon(BelalIcons.ChevronDown, null, Modifier.size(13.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

