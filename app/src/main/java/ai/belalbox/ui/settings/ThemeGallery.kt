package ai.belalbox.ui.settings

import ai.belalbox.ui.settings.components.*
import ai.belalbox.i18n.L
import ai.belalbox.theme.Accent
import ai.belalbox.theme.Palette
import ai.belalbox.theme.ThemeManager
import ai.belalbox.theme.label
import ai.belalbox.ui.settings.search.SearchableSetting
import ai.belalbox.ui.settings.search.searchDependency
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** Shared by Theme & colors and the drawer. */
@Composable
internal fun ThemeGallery(cardBg: Color) {
    val state = ThemeManager.appearance
    Surface(shape = RoundedCornerShape(if (inSettingsPage()) SettingsCorner else 18.dp), color = cardBg) {
        Column(Modifier.fillMaxWidth()) {
            // A search for a hidden choice leads to the switch that reveals it.
            searchDependency(!state.monet, "settings.eta.monet", L.settings.eta.monet) {
                it in setOf("settings.eta.palette", "settings.eta.accent", "settings.eta.black")
            }
            SearchableSetting(SettingsSection.THEMES, L.settings.eta.monet, hint = L.settings.eta.monetHint, keywords = "dynamic colors material you") {
                SettingsSwitch(L.settings.eta.monet, state.monet,
                        { ThemeManager.update(state.copy(monet = it)) }, hint = L.settings.eta.monetHint)
            }
            if (state.monet) {
                if (inSettingsPage()) SettingsRule()
                SearchableSetting(SettingsSection.THEMES, L.settings.eta.palette, hint = L.settings.eta.paletteHint, keywords = "monet tonal spot monochrome cmf") {
                    SettingsChoice(L.settings.eta.palette, state.palette, Palette.entries.map { it to it.label }) {
                        ThemeManager.update(state.copy(palette = it))
                    }
                }
                if (inSettingsPage()) SettingsRule()
                SearchableSetting(SettingsSection.THEMES, L.settings.eta.accent, hint = L.settings.eta.accentHint, keywords = "monet seed color") {
                    SettingsChoice(L.settings.eta.accent, state.accent, Accent.entries.map { it to it.label }) {
                        ThemeManager.update(state.copy(accent = it))
                    }
                }
                if (inSettingsPage()) SettingsRule()
                SearchableSetting(SettingsSection.THEMES, L.settings.eta.black, keywords = "monet amoled oled") {
                    SettingsSwitch(L.settings.eta.black, state.pureBlack,
                        { ThemeManager.update(state.copy(pureBlack = it)) })
                }
            }
        }
    }
}
