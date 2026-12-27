package ai.belalbox.ui.settings

import ai.belalbox.ui.settings.components.*
import ai.belalbox.ui.settings.home.HomeChevron
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class SettingsRowItem(
    val icon: @Composable (Modifier) -> Unit,
    val title: String,
    val id: String? = null,
    val tint: Color? = null,
    val subtitle: String? = null,
    val onClick: () -> Unit
) {
    constructor(
        icon: ImageVector, tint: Color, title: String,
        id: String? = null, subtitle: String? = null, onClick: () -> Unit
    ) : this({ modifier -> Icon(icon, null, tint = tint, modifier = modifier) },
        title, id, tint, subtitle, onClick)
}

@Composable
fun SettingsRowList(
    groups: List<List<SettingsRowItem>>,
    modifier: Modifier = Modifier
) {
    val fill = settingsCardColor()
    SettingsList(modifier) {
        groups.filter { it.isNotEmpty() }.forEachIndexed { group, rows ->
            navigationGroup(group.toString(), rows, fill)
        }
    }
}

internal fun LazyListScope.navigationGroup(
    group: String, rows: List<SettingsRowItem>, color: Color
) {
    itemsIndexed(rows, key = { index, row -> "nav:$group:${row.id ?: index}" },
        contentType = { _, _ -> "navigation" }) { index, item ->
        SettingsRow(item, index, rows.size, color)
        if (index == rows.lastIndex) Spacer(Modifier.height(SettingsGap))
    }
}

/** Inline variant for short groups embedded in a legacy form. */
@Composable
fun SettingsRowGroup(items: List<SettingsRowItem>) {
    val fill = settingsCardColor()
    Column { items.forEachIndexed { i, item -> SettingsRow(item, i, items.size, fill) } }
}

@Composable
internal fun SettingsRow(
    item: SettingsRowItem, index: Int, count: Int, color: Color
) {
    val scheme = MaterialTheme.colorScheme
    val tint = item.tint
    // With a tint the icon sits on a soft rounded disc of its own colour (34 dp slot);
    // the separator under the card follows the text edge either way.
    SettingsCardRow(index, count, color, separatorStart = if (tint != null) 66.dp else 56.dp) {
        Row(
            Modifier.fillMaxWidth().settingsFocusRing().clickable(role = Role.Button, onClick = item.onClick)
                .heightIn(min = 52.dp).padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (tint != null) {
                Box(
                    Modifier.size(34.dp).clip(RoundedCornerShape(10.dp)).background(tint.copy(alpha = .16f)),
                    contentAlignment = Alignment.Center
                ) { item.icon(Modifier.size(20.dp)) }
            } else {
                item.icon(Modifier.size(24.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(item.title, fontSize = 16.sp, lineHeight = 21.sp,
                    letterSpacing = 0.sp, fontWeight = FontWeight.Medium, color = scheme.onSurface)
                if (!item.subtitle.isNullOrBlank()) {
                    Spacer(Modifier.height(2.dp))
                    Text(item.subtitle, fontSize = 13.sp, lineHeight = 17.5.sp,
                        letterSpacing = 0.sp, color = scheme.onSurfaceVariant)
                }
            }
            HomeChevron()
        }
    }
}
