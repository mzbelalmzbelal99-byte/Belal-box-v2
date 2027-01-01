// Adapted from Mangi-11/Eta 0fbbd4b, AgentWorkProcess.kt, GPL-3.0, 2026-12-15.
package ai.belalbox.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.symbol.ChevronForward
import top.yukonga.miuix.kmp.icon.symbol.MemoryFunction
import top.yukonga.miuix.kmp.icon.symbol.MultiSelect
import top.yukonga.miuix.kmp.symbol.rememberSymbolPainter

internal class WorkContext(val onExpand: () -> Unit) {
    val thoughts = mutableStateMapOf<String, Boolean>()
}
internal data class WorkStep(val id: String, val active: Boolean, val connect: Boolean)
internal val LocalWorkContext = staticCompositionLocalOf<WorkContext?> { null }
internal val LocalWorkStep = compositionLocalOf<WorkStep?> { null }

internal val WorkEnter = fadeIn(tween(160)) + expandVertically(
    spring(Spring.DampingRatioNoBouncy, Spring.StiffnessMediumLow), expandFrom = Alignment.Top
)
internal val WorkExit = fadeOut(tween(120)) + shrinkVertically(
    spring(Spring.DampingRatioNoBouncy, Spring.StiffnessMediumLow), shrinkTowards = Alignment.Top
)

@Composable
internal fun Modifier.workConnector(expanded: Boolean): Modifier {
    val step = LocalWorkStep.current ?: return this
    val ink = messageInk() ?: return this
    // the live step's rail wears the primary accent; finished steps stay quiet
    val color = if (step.active) MaterialTheme.colorScheme.primary.copy(alpha = if (ink.dark) .58f else .44f)
        else ink.base.copy(alpha = if (ink.dark) .14f else .10f)
    val stroke = if (step.active) 1.25f else 1f
    return drawBehind {
        // Aligns precisely with the center of the inset 24.dp badge (4.dp start padding + 12.dp half width)
        val x = if (layoutDirection == LayoutDirection.Rtl) size.width - 16.dp.toPx() else 16.dp.toPx()
        val start = 30.dp.toPx()
        drawLine(color, Offset(x, 0f), Offset(x, 3.dp.toPx()), stroke.dp.toPx(), StrokeCap.Round)
        if ((step.connect || expanded) && size.height > start) {
            drawLine(color, Offset(x, start), Offset(x, size.height), stroke.dp.toPx(), StrokeCap.Round)
        }
    }
}

@Composable
internal fun Modifier.workShimmer(active: Boolean): Modifier {
    if (!active) return this
    val highlight = MaterialTheme.colorScheme.onSurface
    val transition = rememberInfiniteTransition(label = "work")
    val phase = transition.animateFloat(
        0f, 1f, infiniteRepeatable(tween(1600, easing = LinearEasing)), label = "shimmer"
    )
    return graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }.drawWithCache {
        val band = maxOf(size.width * .35f, 72.dp.toPx())
        val sweep = Brush.horizontalGradient(
            listOf(Color.Transparent, highlight, Color.Transparent),
            startX = 0f, endX = band * 2f
        )
        onDrawWithContent {
            drawContent()
            val left = (size.width + 2f * band) * phase.value - 2f * band
            translate(left = left) {
                drawRect(brush = sweep, size = Size(band * 2f, size.height), blendMode = BlendMode.SrcAtop)
            }
        }
    }
}

@Composable
internal fun WorkIcon(active: Boolean, thought: Boolean = false) {
    val colors = MaterialTheme.colorScheme
    val tint = when {
        active -> colors.primary
        thought -> ai.belalbox.theme.AppColors.accentAlt
        else -> colors.onSurfaceVariant
    }
    val disc = when {
        active -> colors.primary.copy(alpha = .16f)
        thought -> ai.belalbox.theme.AppColors.accentAlt.copy(alpha = .14f)
        else -> colors.onSurfaceVariant.copy(alpha = .10f)
    }
    Box(
        Modifier.size(24.dp).clip(RoundedCornerShape(7.dp)).background(disc),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            rememberSymbolPainter(if (thought || active) MiuixIcons.Symbol.MemoryFunction else MiuixIcons.Symbol.MultiSelect),
            null, Modifier.size(14.dp),
            // a reasoning row wears its own violet; the running step keeps the primary accent
            tint = tint
        )
    }
    Spacer(Modifier.width(8.dp))
}

@Composable
internal fun WorkChevron(expanded: Boolean) {
    val angle = animateFloatAsState(
        if (expanded) 90f else 0f,
        spring(stiffness = Spring.StiffnessMediumLow), label = "workChevron"
    )
    Icon(
        rememberSymbolPainter(MiuixIcons.Symbol.ChevronForward), null,
        Modifier.padding(horizontal = 4.dp).size(13.dp).graphicsLayer { rotationZ = angle.value },
        tint = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
