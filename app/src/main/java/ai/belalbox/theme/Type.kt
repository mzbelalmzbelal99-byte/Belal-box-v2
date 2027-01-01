package ai.belalbox.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import top.yukonga.miuix.kmp.theme.TextStyles

// Belal Aurora type scale: confident titles, calmer body copy, tighter headings.
// The family stays the system font so Bengali and every other language keeps its native shaping.
val Typography =
  Typography(
    displayLarge = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.Bold,
      fontSize = 52.sp, lineHeight = 60.sp, letterSpacing = (-1.2).sp,
    ),
    displayMedium = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.Bold,
      fontSize = 42.sp, lineHeight = 50.sp, letterSpacing = (-0.8).sp,
    ),
    displaySmall = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold,
      fontSize = 34.sp, lineHeight = 42.sp, letterSpacing = (-0.4).sp,
    ),
    headlineLarge = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold,
      fontSize = 30.sp, lineHeight = 38.sp, letterSpacing = (-0.4).sp,
    ),
    headlineMedium = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold,
      fontSize = 26.sp, lineHeight = 33.sp, letterSpacing = (-0.3).sp,
    ),
    headlineSmall = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold,
      fontSize = 22.sp, lineHeight = 29.sp, letterSpacing = (-0.2).sp,
    ),
    titleLarge = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold,
      fontSize = 20.sp, lineHeight = 26.sp, letterSpacing = (-0.2).sp,
    ),
    titleMedium = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold,
      fontSize = 16.sp, lineHeight = 22.sp, letterSpacing = (-0.1).sp,
    ),
    titleSmall = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold,
      fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.sp,
    ),
    bodyLarge = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal,
      fontSize = 15.5.sp, lineHeight = 24.sp, letterSpacing = 0.1.sp,
    ),
    bodyMedium = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal,
      fontSize = 14.sp, lineHeight = 21.sp, letterSpacing = 0.1.sp,
    ),
    bodySmall = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal,
      fontSize = 12.5.sp, lineHeight = 18.sp, letterSpacing = 0.15.sp,
    ),
    labelLarge = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.SemiBold,
      fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.1.sp,
    ),
    labelMedium = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.Medium,
      fontSize = 12.sp, lineHeight = 16.sp, letterSpacing = 0.3.sp,
    ),
    labelSmall = TextStyle(
      fontFamily = FontFamily.Default, fontWeight = FontWeight.Medium,
      fontSize = 11.sp, lineHeight = 15.sp, letterSpacing = 0.4.sp,
    ),
  )

/** Apply one family to the app UI while preserving the existing weights and metrics. */
internal fun appTypography(f: FontFamily): Typography {
    val base = ai.belalbox.theme.Typography
    if (f == FontFamily.Default) return base
    return base.copy(
        displayLarge = base.displayLarge.copy(fontFamily = f),
        displayMedium = base.displayMedium.copy(fontFamily = f),
        displaySmall = base.displaySmall.copy(fontFamily = f),
        headlineLarge = base.headlineLarge.copy(fontFamily = f),
        headlineMedium = base.headlineMedium.copy(fontFamily = f),
        headlineSmall = base.headlineSmall.copy(fontFamily = f),
        titleLarge = base.titleLarge.copy(fontFamily = f),
        titleMedium = base.titleMedium.copy(fontFamily = f),
        titleSmall = base.titleSmall.copy(fontFamily = f),
        bodyLarge = base.bodyLarge.copy(fontFamily = f),
        bodyMedium = base.bodyMedium.copy(fontFamily = f),
        bodySmall = base.bodySmall.copy(fontFamily = f),
        labelLarge = base.labelLarge.copy(fontFamily = f),
        labelMedium = base.labelMedium.copy(fontFamily = f),
        labelSmall = base.labelSmall.copy(fontFamily = f)
    )
}


/** Miuix owns the collapsing bars and its own default text styles. */
internal fun TextStyles.withAppFont(f: FontFamily): TextStyles = copy(
    main = main.copy(fontFamily = f),
    paragraph = paragraph.copy(fontFamily = f),
    body1 = body1.copy(fontFamily = f),
    body2 = body2.copy(fontFamily = f),
    button = button.copy(fontFamily = f),
    footnote1 = footnote1.copy(fontFamily = f),
    footnote2 = footnote2.copy(fontFamily = f),
    headline1 = headline1.copy(fontFamily = f),
    headline2 = headline2.copy(fontFamily = f),
    subtitle = subtitle.copy(fontFamily = f),
    title1 = title1.copy(fontFamily = f),
    title2 = title2.copy(fontFamily = f),
    title3 = title3.copy(fontFamily = f),
    title4 = title4.copy(fontFamily = f)
)
