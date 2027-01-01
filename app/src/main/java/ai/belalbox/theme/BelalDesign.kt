package ai.belalbox.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
import top.yukonga.miuix.kmp.theme.Colors

/**
 * Belal Aurora design system (2.4.0).
 *
 * One curated palette, shape scale and accent treatment shared by every screen. Screens still read
 * MaterialTheme.colorScheme / MiuixTheme, so updating the tokens here visibly redesigns the whole app
 * without touching every call site. Monet keeps its dynamic colors; everything else (layout, icons,
 * shapes, typography) still follows the new design.
 */
internal object BelalPalette {
    /** Brand indigo and aqua, the two signature Belal Aurora accents. */
    val Indigo = Color(0xFF4F46E5)
    val IndigoNight = Color(0xFF8B85FF)
    val Aurora = Color(0xFF0E8F9E)
    val AuroraNight = Color(0xFF5AD6E6)

    fun brand(raw: Colors, dark: Boolean, pureBlack: Boolean, accentSeed: Color?): Colors {
        val base = if (dark) dark(raw) else light(raw)
        val accented = if (accentSeed != null) accented(base, accentSeed, dark) else base
        if (!dark || !pureBlack) return accented
        val card = if (accentSeed == null) Color(0xFF0B0D14) else lerp(Color.Black, accented.primary, .08f)
        return accented.copy(
            background = Color.Black,
            surface = Color.Black,
            surfaceContainer = card,
            surfaceContainerHigh = lerp(card, Color.White, .04f),
            surfaceContainerHighest = lerp(card, Color.White, .08f),
            onSurfaceContainer = accented.onSurface,
            onSurfaceContainerHigh = accented.onSurfaceVariantSummary,
            onSurfaceContainerHighest = accented.onSurface,
        )
    }

    private fun accented(base: Colors, seed: Color, dark: Boolean): Colors {
        val primary = if (dark && seed.luminance() < .30f) lerp(seed, Color.White, .28f) else seed
        val ink = ThemeTokens.on(primary)
        val container = lerp(base.surfaceContainer, primary, if (dark) .30f else .14f)
        return base.copy(
            primary = primary,
            onPrimary = ink,
            primaryVariant = if (dark) lerp(primary, Color.Black, .22f) else lerp(primary, Color.Black, .16f),
            onPrimaryVariant = lerp(primary, Color.White, .80f),
            primaryContainer = container,
            onPrimaryContainer = lerp(primary, if (dark) Color.White else Color.Black, if (dark) .24f else .34f),
            disabledPrimary = lerp(base.surfaceContainer, primary, .35f),
            disabledOnPrimary = base.disabledOnSurface,
            disabledPrimaryButton = lerp(base.surfaceContainer, primary, .28f),
            disabledOnPrimaryButton = base.disabledOnSurface,
            disabledPrimarySlider = lerp(base.surfaceContainer, primary, .45f),
            sliderKeyPoint = primary,
            sliderKeyPointForeground = ink,
        )
    }

    private fun light(raw: Colors): Colors = raw.copy(
        primary = Indigo,
        onPrimary = Color.White,
        primaryVariant = Color(0xFF4338CA),
        onPrimaryVariant = Color(0xFFE0E7FF),
        primaryContainer = Color(0xFFE7E5FF),
        onPrimaryContainer = Color(0xFF221B7C),
        disabledPrimary = Color(0xFFC7C4F5),
        disabledOnPrimary = Color(0xFFF4F3FF),
        disabledPrimaryButton = Color(0xFFDDDBFA),
        disabledOnPrimaryButton = Color(0xFF9A97C9),
        disabledPrimarySlider = Color(0xFFBDB8F2),
        secondary = Color(0xFFEEF0F8),
        onSecondary = Color(0xFF1F2238),
        secondaryVariant = Color(0xFFE2E5F2),
        onSecondaryVariant = Color(0xFF3D4160),
        disabledSecondary = Color(0xFFF1F2F8),
        disabledOnSecondary = Color(0xFFA7ABC4),
        disabledSecondaryVariant = Color(0xFFE9EBF4),
        disabledOnSecondaryVariant = Color(0xFFB4B8CC),
        secondaryContainer = Color(0xFFE9ECF8),
        onSecondaryContainer = Color(0xFF5A5F7D),
        secondaryContainerVariant = Color(0xFFE3E6F3),
        onSecondaryContainerVariant = Color(0xFF666B88),
        tertiaryContainer = Color(0xFFD9F3F6),
        onTertiaryContainer = Aurora,
        tertiaryContainerVariant = Color(0xFFCFEFF3),
        background = Color(0xFFF4F5FB),
        onBackground = Color(0xFF14162B),
        onBackgroundVariant = Color(0xFF6B7090),
        surface = Color(0xFFF4F5FB),
        onSurface = Color(0xFF14162B),
        surfaceVariant = Color(0xFFE9EBF6),
        onSurfaceSecondary = Color(0xFF3D4260),
        onSurfaceVariantSummary = Color(0xFF5E6382),
        onSurfaceVariantActions = Color(0xFF7B80A0),
        disabledOnSurface = Color(0xFFA8ACC4),
        surfaceContainer = Color(0xFFFFFFFF),
        onSurfaceContainer = Color(0xFF14162B),
        onSurfaceContainerVariant = Color(0xFF6B7090),
        surfaceContainerHigh = Color(0xFFFFFFFF),
        onSurfaceContainerHigh = Color(0xFF6B7090),
        surfaceContainerHighest = Color(0xFFECEEF8),
        onSurfaceContainerHighest = Color(0xFF14162B),
        outline = Color(0xFFC9CDE3),
        dividerLine = Color(0xFFE3E6F3),
        error = Color(0xFFDC3D5B),
        onError = Color.White,
        errorContainer = Color(0xFFFDE8EC),
        onErrorContainer = Color(0xFF8A1830),
        windowDimming = Color.Black.copy(alpha = .38f),
        sliderKeyPoint = Indigo,
        sliderKeyPointForeground = Color.White,
        sliderBackground = Color(0xFFE4E6F2),
    )

    private fun dark(raw: Colors): Colors = raw.copy(
        primary = IndigoNight,
        onPrimary = Color(0xFF15123E),
        primaryVariant = Color(0xFF736CF5),
        onPrimaryVariant = Color(0xFFD9D6FF),
        primaryContainer = Color(0xFF272457),
        onPrimaryContainer = Color(0xFFD9D6FF),
        disabledPrimary = Color(0xFF3A3870),
        disabledOnPrimary = Color(0xFF6F6D9A),
        disabledPrimaryButton = Color(0xFF33315F),
        disabledOnPrimaryButton = Color(0xFF77759F),
        disabledPrimarySlider = Color(0xFF45437C),
        secondary = Color(0xFF1D2136),
        onSecondary = Color(0xFFE7E9F7),
        secondaryVariant = Color(0xFF242942),
        onSecondaryVariant = Color(0xFFD6D9ED),
        disabledSecondary = Color(0xFF1B1F31),
        disabledOnSecondary = Color(0xFF636888),
        disabledSecondaryVariant = Color(0xFF20243A),
        disabledOnSecondaryVariant = Color(0xFF6B7090),
        secondaryContainer = Color(0xFF1E2237),
        onSecondaryContainer = Color(0xFFA7ACCB),
        secondaryContainerVariant = Color(0xFF252A42),
        onSecondaryContainerVariant = Color(0xFFA7ACCB),
        tertiaryContainer = Color(0xFF12333D),
        onTertiaryContainer = AuroraNight,
        tertiaryContainerVariant = Color(0xFF163C47),
        background = Color(0xFF0B0E1A),
        onBackground = Color(0xFFEEF0FF),
        onBackgroundVariant = Color(0xFF8A90B5),
        surface = Color(0xFF0B0E1A),
        onSurface = Color(0xFFEEF0FF),
        surfaceVariant = Color(0xFF161B2E),
        onSurfaceSecondary = Color(0xFFC3C7E2),
        onSurfaceVariantSummary = Color(0xFF9BA0C2),
        onSurfaceVariantActions = Color(0xFF7F84A8),
        disabledOnSurface = Color(0xFF565B7D),
        surfaceContainer = Color(0xFF141929),
        onSurfaceContainer = Color(0xFFEEF0FF),
        onSurfaceContainerVariant = Color(0xFF9BA0C2),
        surfaceContainerHigh = Color(0xFF1A2033),
        onSurfaceContainerHigh = Color(0xFFB4B9D8),
        surfaceContainerHighest = Color(0xFF222942),
        onSurfaceContainerHighest = Color(0xFFEEF0FF),
        outline = Color(0xFF343B58),
        dividerLine = Color(0xFF262D47),
        error = Color(0xFFFF6B85),
        onError = Color(0xFF3A0713),
        errorContainer = Color(0xFF3B1824),
        onErrorContainer = Color(0xFFFFC7D1),
        windowDimming = Color.Black.copy(alpha = .60f),
        sliderKeyPoint = IndigoNight,
        sliderKeyPointForeground = Color(0xFF0B0E1A),
        sliderBackground = Color(0xFF252C45),
    )
}

/** Shared corner radii. */
internal object BelalShapes {
    val Card = RoundedCornerShape(20.dp)
    val Inner = RoundedCornerShape(14.dp)
    val Tile = RoundedCornerShape(12.dp)
    val Composer = RoundedCornerShape(26.dp)
    val Button = RoundedCornerShape(14.dp)
    val Chip = RoundedCornerShape(50)
}

/** Material 3 shape scale used by dialogs, buttons, menus and sheets. */
internal val BelalMaterialShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
)
