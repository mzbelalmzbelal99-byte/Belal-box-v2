package ai.belalbox.ui.settings.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal val SettingsGap = 14.dp
internal val SettingsCorner = 20.dp

@Composable
internal fun Modifier.settingsFocusRing(): Modifier {
    val focus = remember { mutableStateOf(false) }
    val accent = MaterialTheme.colorScheme.primary
    return onFocusChanged { focus.value = it.isFocused }.drawWithContent {
        drawContent()
        if (focus.value) drawRoundRect(accent, cornerRadius = CornerRadius(12.dp.toPx()), style = Stroke(3.dp.toPx()))
    }
}

@Composable
internal fun settingsCardColor(): Color {
    val c = MaterialTheme.colorScheme
    return if (ai.belalbox.theme.isAppInDarkTheme() && c.surface == Color.Black) Color(0xFF10131D) else c.surfaceContainer
}

@Composable
internal fun SettingsRule(start: Dp = 16.dp) {
    HorizontalDivider(Modifier.padding(start = start, end = 16.dp), thickness = 1.dp,
        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = .75f))
}

/** Measure each action against the whole line so a long label can't squeeze the next button. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun SettingsActions(
    modifier: Modifier = Modifier,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.spacedBy(8.dp),
    content: @Composable () -> Unit
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = horizontalArrangement,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        itemVerticalAlignment = Alignment.CenterVertically
    ) { content() }
}

/** Keep short readouts on one line. Long values can use the full width below their label. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun SettingsDetailRow(
    label: String, value: String, modifier: Modifier = Modifier,
    valueColor: Color = MaterialTheme.colorScheme.onSurface
) {
    FlowRow(
        modifier.fillMaxWidth().semantics(mergeDescendants = true) {},
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(label, Modifier.padding(end = 12.dp), fontSize = 12.5.sp, lineHeight = 17.sp,
            letterSpacing = 0.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontSize = 12.5.sp, lineHeight = 17.sp, letterSpacing = 0.sp,
            fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Medium, color = valueColor)
    }
}

@Composable
internal fun SettingsPreview(
    description: String? = null, label: String = ai.belalbox.i18n.L.settings.alpha.preview,
    content: @Composable ColumnScope.() -> Unit
) {
    SettingsCardRow {
        SettingsGroupLabel(label)
        val semantics = if (description == null) Modifier.semantics(mergeDescendants = true) {}
            else Modifier.clearAndSetSemantics { contentDescription = description }
        Column(Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, bottom = 16.dp).then(semantics),
            verticalArrangement = Arrangement.spacedBy(8.dp), content = content)
    }
}

@Composable
internal fun SettingsGroupLabel(title: String, recovery: Boolean = false) {
    Text(title, Modifier.semantics { heading() }.padding(horizontal = 18.dp, vertical = 8.dp),
        fontFamily = if (recovery) androidx.compose.ui.text.font.FontFamily.Default else null,
        fontSize = 12.5.sp, lineHeight = 18.sp, letterSpacing = .6.sp, fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = .92f))
}

/** Each item owns its own fill and clipping, so neither end of a group needs to be mounted. */
@Composable
internal fun SettingsCardRow(
    index: Int = 0,
    count: Int = 1,
    color: Color = settingsCardColor(),
    separatorStart: Dp = 16.dp,
    corner: Dp = SettingsCorner,
    content: @Composable () -> Unit
) {
    val top = if (index == 0) corner else 0.dp
    val bottom = if (index == count - 1) corner else 0.dp
    val shape = RoundedCornerShape(top, top, bottom, bottom)
    val border = MaterialTheme.colorScheme.outlineVariant.copy(alpha = .80f)
    Column(Modifier.fillMaxWidth()
        .clip(shape).background(color).border(1.dp, border, shape)) {
        if (index > 0) SettingsRule(separatorStart)
        content()
    }
}
