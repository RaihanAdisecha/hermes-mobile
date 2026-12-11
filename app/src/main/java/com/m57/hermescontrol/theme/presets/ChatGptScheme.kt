package com.m57.hermescontrol.theme.presets

import androidx.compose.ui.graphics.Color
import com.m57.hermescontrol.theme.HermesStatusColors
import com.m57.hermescontrol.theme.PaletteColors
import com.m57.hermescontrol.theme.buildTheme

// ---------------------------------------------------------------------
// ChatGPT Dark — neutral grays, green accent only on status.
// ---------------------------------------------------------------------

private val GptDarkFloor = Color(0xFF171717) // surfaceContainerLowest
private val GptDarkBg = Color(0xFF212121) // background, surface, containerLow, all "on*" ink
private val GptDarkContainer = Color(0xFF2A2A2A) // surfaceContainer
private val GptDarkContainerHigh = Color(0xFF2F2F2F) // surfaceContainerHigh, surfaceVariant, status containers
private val GptDarkContainerHighest = Color(0xFF3A3A3A) // surfaceContainerHighest, primaryContainer
private val GptDarkOutline = Color(0xFF6B6B6B)
private val GptDarkOutlineVariant = Color(0xFF3E3E3E)
private val GptDarkTextDim = Color(0xFFB4B4B4) // onSurfaceVariant
private val GptDarkTextBright = Color(0xFFECECEC) // onBackground/onSurface/inverseSurface/primary/error
private val GptDarkSecondary = Color(0xFFCFCFCF) // secondary accent + warning
private val GptDarkTertiary = Color(0xFF10A37F) // tertiary accent + success
private val GptDarkInfo = Color(0xFF6EA8FE) // info — same value as outline, distinct role

// ---------------------------------------------------------------------
// ChatGPT Light
// ---------------------------------------------------------------------

private val GptLightCeiling = Color(0xFFFFFFFF) // surfaceContainerLowest
private val GptLightBg = Color(0xFFFFFFFF) // background, surface, containerLow, all "on*" ink
private val GptLightContainer = Color(0xFFF7F7F8) // surfaceContainer
private val GptLightContainerHigh = Color(0xFFF0F0F0) // surfaceContainerHigh, surfaceVariant, status containers
private val GptLightContainerHighest = Color(0xFFE5E5E5) // surfaceContainerHighest, primaryContainer
private val GptLightOutlineVariant = Color(0xFFE0E0E0)
private val GptLightTextDim = Color(0xFF5D5D5D) // onSurfaceVariant
private val GptLightTextBright = Color(0xFF0D0D0D) // onBackground/onSurface/inverseSurface/primary/error
private val GptLightSecondary = Color(0xFF333333) // secondary accent + warning
private val GptLightTertiary = Color(0xFF10A37F) // tertiary accent + success
private val GptLightInfo = Color(0xFF2563EB) // info — same value as outline, distinct role

/**
 * ChatGPT-style theme: neutral grays (#212121 dark / #FFFFFF light) with the
 * recognisable green accent kept only for status colors.
 */
val ChatGptTheme =
    buildTheme(
        dark =
            PaletteColors(
                primary = GptDarkTextBright,
                onPrimary = GptDarkBg,
                primaryContainer = GptDarkContainerHighest,
                onPrimaryContainer = GptDarkTextBright,
                secondary = GptDarkSecondary,
                onSecondary = GptDarkBg,
                secondaryContainer = GptDarkContainerHigh,
                onSecondaryContainer = GptDarkSecondary,
                tertiary = GptDarkTertiary,
                onTertiary = GptDarkBg,
                tertiaryContainer = GptDarkContainerHigh,
                onTertiaryContainer = GptDarkTertiary,
                background = GptDarkBg,
                onBackground = GptDarkTextBright,
                surface = GptDarkBg,
                onSurface = GptDarkTextBright,
                surfaceVariant = GptDarkContainerHigh,
                onSurfaceVariant = GptDarkTextDim,
                surfaceDim = GptDarkBg,
                surfaceBright = GptDarkContainerHighest,
                primaryFixed = GptDarkTextBright,
                primaryFixedDim = GptDarkTextBright,
                onPrimaryFixed = GptDarkBg,
                onPrimaryFixedVariant = GptDarkBg,
                secondaryFixed = GptDarkSecondary,
                secondaryFixedDim = GptDarkSecondary,
                onSecondaryFixed = GptDarkBg,
                onSecondaryFixedVariant = GptDarkBg,
                tertiaryFixed = GptDarkTertiary,
                tertiaryFixedDim = GptDarkTertiary,
                onTertiaryFixed = GptDarkBg,
                onTertiaryFixedVariant = GptDarkBg,
                surfaceContainerLowest = GptDarkFloor,
                surfaceContainerLow = GptDarkBg,
                surfaceContainer = GptDarkContainer,
                surfaceContainerHigh = GptDarkContainerHigh,
                surfaceContainerHighest = GptDarkContainerHighest,
                inverseSurface = GptDarkTextBright,
                inverseOnSurface = GptDarkBg,
                inversePrimary = GptLightTextBright,
                outline = GptDarkOutline,
                outlineVariant = GptDarkOutlineVariant,
                scrim = Color.Black,
                status =
                    HermesStatusColors(
                        success = GptDarkTertiary,
                        successContainer = GptDarkContainerHigh,
                        onSuccess = GptDarkBg,
                        warning = Color(0xFFE3A008),
                        warningContainer = GptDarkContainerHigh,
                        onWarning = GptDarkBg,
                        error = Color(0xFFEF4444),
                        errorContainer = GptDarkContainerHigh,
                        onError = Color(0xFFFFFFFF),
                        onErrorContainer = Color(0xFFFCA5A5),
                        info = GptDarkInfo,
                        infoContainer = GptDarkContainerHigh,
                        onInfo = GptDarkBg,
                    ),
            ),
        light =
            PaletteColors(
                primary = GptLightTextBright,
                onPrimary = GptLightBg,
                primaryContainer = GptLightContainerHighest,
                onPrimaryContainer = GptLightTextBright,
                secondary = GptLightSecondary,
                onSecondary = GptLightBg,
                secondaryContainer = GptLightContainerHigh,
                onSecondaryContainer = GptLightSecondary,
                tertiary = GptLightTertiary,
                onTertiary = GptLightBg,
                tertiaryContainer = GptLightContainerHigh,
                onTertiaryContainer = GptLightSecondary,
                background = GptLightBg,
                onBackground = GptLightTextBright,
                surface = GptLightBg,
                onSurface = GptLightTextBright,
                surfaceVariant = GptLightContainerHigh,
                onSurfaceVariant = GptLightTextDim,
                surfaceDim = GptLightContainerHighest,
                surfaceBright = GptLightBg,
                primaryFixed = GptDarkTextBright,
                primaryFixedDim = GptDarkTextBright,
                onPrimaryFixed = GptDarkBg,
                onPrimaryFixedVariant = GptDarkBg,
                secondaryFixed = GptDarkSecondary,
                secondaryFixedDim = GptDarkSecondary,
                onSecondaryFixed = GptDarkBg,
                onSecondaryFixedVariant = GptDarkBg,
                tertiaryFixed = GptDarkTertiary,
                tertiaryFixedDim = GptDarkTertiary,
                onTertiaryFixed = GptDarkBg,
                onTertiaryFixedVariant = GptDarkBg,
                surfaceContainerLowest = GptLightCeiling,
                surfaceContainerLow = GptLightBg,
                surfaceContainer = GptLightContainer,
                surfaceContainerHigh = GptLightContainerHigh,
                surfaceContainerHighest = GptLightContainerHighest,
                inverseSurface = GptLightTextBright,
                inverseOnSurface = GptLightBg,
                inversePrimary = GptDarkTextBright,
                outline = GptLightTertiary,
                outlineVariant = GptLightOutlineVariant,
                scrim = Color.Black,
                status =
                    HermesStatusColors(
                        success = GptLightTertiary,
                        successContainer = GptLightContainerHigh,
                        onSuccess = GptLightBg,
                        warning = Color(0xFFB45309),
                        warningContainer = GptLightContainerHigh,
                        onWarning = GptLightBg,
                        error = Color(0xFFDC2626),
                        errorContainer = GptLightContainerHigh,
                        onError = Color(0xFFFFFFFF),
                        onErrorContainer = Color(0xFF991B1B),
                        info = GptLightInfo,
                        infoContainer = GptLightContainerHigh,
                        onInfo = GptLightTextBright,
                    ),
            ),
    )
