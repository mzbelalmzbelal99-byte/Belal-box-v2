// Adapted from Mangi-11/Eta 0fbbd4b, AgentAppShell.kt, TopBarButtons.kt,
// SymbolIcons.kt and ConversationPaneChrome.kt, 2026-12-15, GPL-3.0.
// Belal Aurora (2.4.0): squircle chrome buttons with tonal fills and the custom icon pack.
package ai.belalbox.ui.components

import ai.belalbox.i18n.L
import ai.belalbox.theme.BelalShapes
import ai.belalbox.theme.LocalUiSurfaceConfig
import ai.belalbox.theme.adjustBlur
import ai.belalbox.theme.isAppInDarkTheme
import ai.belalbox.ui.foundation.LocalReducedMotion
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.blur.Backdrop
import top.yukonga.miuix.kmp.glass.GlassIconButton
import top.yukonga.miuix.kmp.glass.GlassTopAppBarDefaults
import top.yukonga.miuix.kmp.glass.glassPress
import top.yukonga.miuix.kmp.material.GlassDefaults
import top.yukonga.miuix.kmp.material.GlassShape
import top.yukonga.miuix.kmp.symbol.VariableSymbol
import top.yukonga.miuix.kmp.symbol.rememberSymbolPainter
import top.yukonga.miuix.kmp.symbol.toImageVector

@Composable
internal fun chatSymbolVector(symbol: VariableSymbol): ImageVector =
    remember(symbol) { symbol.toImageVector(weight = symbol.defaultWeight, defaultSize = 24.dp) }

@Composable
internal fun ChatCircleButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    backdrop: Backdrop? = LocalChatPage.current,
    size: Dp = GlassTopAppBarDefaults.ButtonSize,
    accent: Boolean = false,
    content: @Composable () -> Unit
) {
    val config = LocalUiSurfaceConfig.current
    // Miuix 0.9.5-rc06 GlassIconButton always disables shading internally.
    if (backdrop != null && config.liquid == null) {
        GlassIconButton(
            onClick = onClick,
            backdrop = backdrop,
            // The explicit backdrop already includes the header band at the selected strength.
            inheritTopBarMaterial = false,
            material = GlassTopAppBarDefaults.buttonMaterial().adjustBlur(config.blurPercent),
            size = size,
            modifier = modifier,
            content = content
        )
    } else {
        val interaction = remember { MutableInteractionSource() }
        val reducedMotion = LocalReducedMotion.current
        val shape = remember(size) { RoundedCornerShape(size * 0.36f) }
        val colors = MaterialTheme.colorScheme
        val paint = if (backdrop == null) {
            val fill = if (accent) colors.primaryContainer else colors.surfaceContainer
            val line = if (accent) colors.primary.copy(alpha = .22f) else colors.outlineVariant.copy(alpha = .85f)
            Modifier.clip(shape).background(fill).border(1.dp, line, shape)
        } else {
            Modifier.appGlassPanel(
                backdrop = backdrop,
                shape = remember(size) { GlassShape(size * 0.36f) },
                style = GlassDefaults.style(isAppInDarkTheme()),
                material = GlassTopAppBarDefaults.buttonMaterial(),
                stroke = GlassTopAppBarDefaults.buttonStroke(),
            ).clip(shape)
        }
        Box(
            modifier.size(size).then(paint)
                .then(if (reducedMotion) Modifier else Modifier.glassPress(interaction))
                .clickable(interactionSource = interaction, indication = null, role = Role.Button, onClick = onClick),
            contentAlignment = Alignment.Center
        ) { content() }
    }
}

internal val ChatActionSlot = 48.dp
internal val ChatActionCircle = 40.dp
internal val ChatActionIcon = 22.dp
internal val NewChatIconSize = 21.dp
internal val ChatTitleGap = 4.dp

/** Reserve the full Compose minimum touch area without enlarging the painted
 * button or the bounds used to animate the More menu. */
@Composable
internal fun ChatHeaderButton(
    onClick: () -> Unit,
    backdrop: Backdrop?,
    anchor: ChatAnchor? = null,
    accent: Boolean = false,
    content: @Composable () -> Unit
) {
    val slot = Modifier.size(ChatActionSlot).wrapContentSize(Alignment.Center)
    ChatCircleButton(
        onClick = onClick,
        backdrop = backdrop,
        size = ChatActionCircle,
        accent = accent,
        modifier = if (anchor == null) slot else slot.chatAnchor(anchor, ChatActionCircle / 2),
        content = content
    )
}

@Composable
internal fun ChatSymbolButton(
    symbol: VariableSymbol,
    label: String,
    onClick: () -> Unit,
    backdrop: Backdrop? = LocalChatPage.current,
    tint: Color = MaterialTheme.colorScheme.onSurface,
    anchor: ChatAnchor? = null
) {
    ChatHeaderButton(onClick, backdrop, anchor) {
        Icon(
            rememberSymbolPainter(symbol), label,
            Modifier.size(ChatActionIcon).chatAnchorContent(anchor), tint = tint
        )
    }
}

@Composable
internal fun ChatDrawerButton(
    label: String,
    onClick: () -> Unit,
    backdrop: Backdrop? = LocalChatPage.current,
    tint: Color = MaterialTheme.colorScheme.primary
) {
    ChatHeaderButton(onClick, backdrop, accent = true) {
        Icon(BelalIcons.Menu, label, Modifier.size(ChatActionIcon), tint = tint)
    }
}

internal val NewChatIcon: ImageVector get() = BelalIcons.Compose

@Composable
internal fun NewChatButton(onClick: () -> Unit, backdrop: Backdrop? = LocalChatPage.current) {
    ChatHeaderButton(onClick, backdrop, accent = true) {
        Icon(NewChatIcon, L.chat.screen.newChat, Modifier.size(NewChatIconSize), tint = MaterialTheme.colorScheme.primary)
    }
}
