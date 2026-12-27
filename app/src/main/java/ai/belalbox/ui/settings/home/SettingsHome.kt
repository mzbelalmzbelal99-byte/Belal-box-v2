// Adapted from Mangi-11/Eta 0fbbd4b, screens/settings/SettingsScreen.kt, GPL-3.0.
package ai.belalbox.ui.settings.home

import ai.belalbox.i18n.L
import ai.belalbox.theme.isAppInDarkTheme
import ai.belalbox.ui.settings.SettingsRowItem
import ai.belalbox.ui.settings.SettingsSection
import ai.belalbox.ui.settings.SettingsSection.*
import ai.belalbox.ui.settings.components.SettingsGap
import ai.belalbox.ui.settings.components.SettingsGroupLabel
import ai.belalbox.ui.settings.components.SettingsList
import ai.belalbox.ui.settings.navigation.SettingsAvailability
import ai.belalbox.ui.settings.navigationGroup
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/** No runtime, account or package reads in the drawer's preparation slot. */
@Composable
internal fun SettingsHome(access: SettingsAvailability, open: (SettingsSection) -> Unit) {
    val card = ai.belalbox.ui.settings.components.settingsCardColor()
    val (blue, green, amber, orange, violet) = homeAccents()
    val icons = SettingsHomeIcons
    fun row(section: SettingsSection, icon: ImageVector, tint: Color, title: String = section.title) =
        SettingsRowItem(icon, tint, title,
            subtitle = section.homeSummary.takeIf { it.isNotBlank() },
            id = section.name) { open(section) }
    val personal = listOf(
        row(APPEARANCE, icons.Appearance, green),
        row(CHAT_NAVIGATION, icons.Chat, blue),
        row(BATTERY, icons.Battery, green),
        row(NOTIFICATIONS, icons.Alerts, amber, L.settings.home.notifications),
        row(LANGUAGE, icons.Language, violet, L.settings.home.language),
        row(HOME_SCREEN, icons.Home, orange)
    )
    val ai = listOf(
        row(AGENTS, icons.Agents, blue),
        row(JARVIS, icons.Voice, violet),
        row(TEAMS, icons.Teams, green)
    )
    val workspace = listOf(
        row(TERMINAL, icons.Terminal, green),
        row(CONNECTIONS, icons.Connections, blue),
        row(DEVICE_TOOLS, icons.Device, green),
        row(EXTENSIONS, icons.Extensions, orange)
    )
    val app = buildList {
        add(row(DATA_RECOVERY, icons.Recovery, green))
        add(row(ABOUT_HELP, icons.Info, blue))
        if (access.allows(DEVELOPER)) add(row(DEVELOPER, icons.Developer, violet))
    }
    SettingsList {
        item("nav:personal:THEMES", "theme") {
            ThemeCard(orange) { open(THEMES) }
            Spacer(Modifier.height(SettingsGap))
        }
        item("label:personal") { SettingsGroupLabel(L.settings.home.groupPersonalize) }
        navigationGroup("personal", personal, card)
        item("label:ai") { SettingsGroupLabel(L.settings.home.groupAgents) }
        navigationGroup("ai", ai, card)
        item("label:workspace") { SettingsGroupLabel(L.settings.home.groupWorkspace) }
        navigationGroup("workspace", workspace, card)
        item("label:app") { SettingsGroupLabel(L.settings.home.groupApp) }
        navigationGroup("app", app, card)
    }
}

/** Search results keep the extra context omitted from the main list. */
internal val SettingsSection.homeSummary: String
    get() = when (this) {
        SettingsSection.APPEARANCE -> L.settings.home.appearanceHint
        SettingsSection.AGENTS -> L.settings.home.agentsHint
        SettingsSection.LANGUAGE -> L.settings.home.languageHint
        SettingsSection.JARVIS -> L.settings.home.jarvisHint
        SettingsSection.TEAMS -> L.settings.home.teamsHint
        SettingsSection.TERMINAL -> L.settings.home.terminalHint
        SettingsSection.DEVELOPER -> L.settings.home.developerHint
        SettingsSection.HOME_SCREEN -> L.settings.home.homeHint
        else -> subtitle
    }

@Composable
internal fun homeAccents(): List<Color> {
    val dark = isAppInDarkTheme()
    val blue = if (dark) Color(0xFF3287FF) else Color(0xFF1264D5)
    val green = if (dark) Color(0xFF28BC4B) else Color(0xFF098340)
    val amber = if (dark) Color(0xFFECA900) else Color(0xFF996200)
    val orange = if (dark) Color(0xFFFF850D) else Color(0xFFC45300)
    val violet = if (dark) Color(0xFFA388FF) else Color(0xFF7651C7)
    return listOf(blue, green, amber, orange, violet)
}
