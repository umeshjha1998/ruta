package dev.codesurgen.ruta

import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToInt

/*
 * Pure-Kotlin brand theme registry and accessible light/dark palette generator.
 * No android.* or androidx.* imports so host tests (test.sh) verify contrast and
 * brand resolution directly on the JVM.
 */

data class RutaPalette(
    val isDark: Boolean,
    val background: Int,
    val surface: Int,
    val surfaceContainerLow: Int,
    val surfaceContainer: Int,
    val surfaceContainerHigh: Int,
    val surfaceContainerHighest: Int,
    val surfaceContainerLowest: Int,
    val onSurface: Int,
    val onSurfaceVariant: Int,
    val outline: Int,
    val outlineVariant: Int,
    val primary: Int,
    val onPrimary: Int,
    val primaryContainer: Int,
    val onPrimaryContainer: Int,
    val secondary: Int,
    val onSecondary: Int,
    val secondaryContainer: Int,
    val onSecondaryContainer: Int,
    val tertiary: Int,
    val onTertiary: Int,
    val tertiaryContainer: Int,
    val onTertiaryContainer: Int,
    val warning: Int,
    val onWarning: Int,
    val warningContainer: Int,
    val onWarningContainer: Int,
    val error: Int,
    val onError: Int,
    val errorContainer: Int,
    val onErrorContainer: Int,
    val inverseSurface: Int,
    val inverseOnSurface: Int,
    val inversePrimary: Int
)

data class BrandThemeSpec(
    val id: String,
    val displayName: String,
    val monogram: String,
    val primarySeed: Int,
    val secondarySeed: Int,
    val tertiarySeed: Int,
    val dark: RutaPalette,
    val light: RutaPalette
)

object BrandThemeRegistry {
    const val RUTA_ID = "ruta"

    // Fixed Ruta app badge colors (never change with scooter brand).
    const val RUTA_BADGE_BG = 0xFFB7F36B.toInt()
    const val RUTA_BADGE_INK = 0xFF0E1A12.toInt()

    val RUTA_DARK = RutaPalette(
        isDark = true,
        background = 0xFF0A100C.toInt(),
        surface = 0xFF121A14.toInt(),
        surfaceContainerLow = 0xFF151E17.toInt(),
        surfaceContainer = 0xFF172119.toInt(),
        surfaceContainerHigh = 0xFF1B261D.toInt(),
        surfaceContainerHighest = 0xFF243128.toInt(),
        surfaceContainerLowest = 0xFF060A07.toInt(),
        onSurface = 0xFFF0F5EC.toInt(),
        onSurfaceVariant = 0xFFA7B5A8.toInt(),
        outline = 0xFF3B5140.toInt(),
        outlineVariant = 0xFF2A3A2E.toInt(),
        primary = 0xFFB7F36B.toInt(),
        onPrimary = 0xFF12240B.toInt(),
        primaryContainer = 0xFF2E4A1E.toInt(),
        onPrimaryContainer = 0xFFD8FBB5.toInt(),
        secondary = 0xFFBCCCAC.toInt(),
        onSecondary = 0xFF1E2B21.toInt(),
        secondaryContainer = 0xFF1E2B21.toInt(),
        onSecondaryContainer = 0xFFCFE3CF.toInt(),
        tertiary = 0xFF7FE0C4.toInt(),
        onTertiary = 0xFF0B2B23.toInt(),
        tertiaryContainer = 0xFF17453A.toInt(),
        onTertiaryContainer = 0xFFB8F3E4.toInt(),
        warning = 0xFFF0C36A.toInt(),
        onWarning = 0xFF2B1E05.toInt(),
        warningContainer = 0xFF3A2D12.toInt(),
        onWarningContainer = 0xFFFFE2B0.toInt(),
        error = 0xFFF2B8B5.toInt(),
        onError = 0xFF4A1412.toInt(),
        errorContainer = 0xFF4A1F1C.toInt(),
        onErrorContainer = 0xFFFFDAD6.toInt(),
        inverseSurface = 0xFFF0F5EC.toInt(),
        inverseOnSurface = 0xFF121A14.toInt(),
        inversePrimary = 0xFF3B6910.toInt()
    )

    val RUTA_LIGHT = RutaPalette(
        isDark = false,
        background = 0xFFF5F8F3.toInt(),
        surface = 0xFFFBFDF9.toInt(),
        surfaceContainerLow = 0xFFF1F5EE.toInt(),
        surfaceContainer = 0xFFEAEFE7.toInt(),
        surfaceContainerHigh = 0xFFE3E9DF.toInt(),
        surfaceContainerHighest = 0xFFDCE3D7.toInt(),
        surfaceContainerLowest = 0xFFFFFFFF.toInt(),
        onSurface = 0xFF141C16.toInt(),
        onSurfaceVariant = 0xFF414E43.toInt(),
        outline = 0xFF6B7B6D.toInt(),
        outlineVariant = 0xFFC4CFC5.toInt(),
        primary = 0xFF336900.toInt(),
        onPrimary = 0xFFFFFFFF.toInt(),
        primaryContainer = 0xFFD3F7A6.toInt(),
        onPrimaryContainer = 0xFF102200.toInt(),
        secondary = 0xFF465C48.toInt(),
        onSecondary = 0xFFFFFFFF.toInt(),
        secondaryContainer = 0xFFDCE8DC.toInt(),
        onSecondaryContainer = 0xFF162417.toInt(),
        tertiary = 0xFF006856.toInt(),
        onTertiary = 0xFFFFFFFF.toInt(),
        tertiaryContainer = 0xFFB8F3E4.toInt(),
        onTertiaryContainer = 0xFF00211A.toInt(),
        warning = 0xFF7D5300.toInt(),
        onWarning = 0xFFFFFFFF.toInt(),
        warningContainer = 0xFFFFE2B0.toInt(),
        onWarningContainer = 0xFF281800.toInt(),
        error = 0xFFB3261E.toInt(),
        onError = 0xFFFFFFFF.toInt(),
        errorContainer = 0xFFF9DEDC.toInt(),
        onErrorContainer = 0xFF410E0B.toInt(),
        inverseSurface = 0xFF29322B.toInt(),
        inverseOnSurface = 0xFFEFF4EC.toInt(),
        inversePrimary = 0xFFB7F36B.toInt()
    )

    val RUTA_DEFAULT = BrandThemeSpec(
        id = RUTA_ID,
        displayName = "Ruta",
        monogram = "R",
        primarySeed = 0xFFB7F36B.toInt(),
        secondarySeed = 0xFF2E4A1E.toInt(),
        tertiarySeed = 0xFF7FE0C4.toInt(),
        dark = RUTA_DARK,
        light = RUTA_LIGHT
    )

    private fun brand(
        id: String,
        name: String,
        monogram: String,
        primarySeed: Int,
        secondarySeed: Int,
        tertiarySeed: Int
    ) = BrandThemeSpec(
        id = id,
        displayName = name,
        monogram = monogram,
        primarySeed = primarySeed,
        secondarySeed = secondarySeed,
        tertiarySeed = tertiarySeed,
        dark = derivePalette(primarySeed, tertiarySeed, isDark = true),
        light = derivePalette(primarySeed, tertiarySeed, isDark = false)
    )

    val BRANDS: List<BrandThemeSpec> = listOf(
        // Hero VIDA: Vibrant Orange (#FF5722), Deep Black (#000000), Hero Red (#FF0000)
        brand(Brand.HERO_VIDA.id, "Hero VIDA", "V", 0xFFFF5722.toInt(), 0xFF000000.toInt(), 0xFF26A69A.toInt()),
        // TVS iQube: Curious Blue (#2484C6), Thunder Black (#231F20), Bay Blue (#253C80)
        brand(Brand.TVS_IQUBE.id, "TVS iQube", "Q", 0xFF2484C6.toInt(), 0xFF231F20.toInt(), 0xFF38B2AC.toInt()),
        // Ola Electric: Electric Green (#16AA51), Jet Black (#000000), Lime Yellow (#D6DF22)
        brand("ola_electric", "Ola Electric", "O", 0xFF16AA51.toInt(), 0xFF000000.toInt(), 0xFF2EC4B6.toInt()),
        // Ather Energy: Ather Green (#56B33B), Charcoal (#292A2D)
        brand("ather_energy", "Ather Energy", "A", 0xFF56B33B.toInt(), 0xFF292A2D.toInt(), 0xFF26B5A8.toInt()),
        // Bajaj Chetak: Electric Turquoise (#47BCC8), Black (#000000)
        brand("bajaj_chetak", "Bajaj Chetak", "C", 0xFF47BCC8.toInt(), 0xFF000000.toInt(), 0xFF5AA9E6.toInt()),
        // Simple Energy: Electric Orange-Red (#FF3B30), Stealth Black (#000000), Cyan (#00D4FF)
        brand("simple_energy", "Simple Energy", "S", 0xFFFF3B30.toInt(), 0xFF000000.toInt(), 0xFF00D4FF.toInt()),
        // River Mobility: Monsoon Blue (#2B5B84), Matte Black (#1C1C1C), Spring Yellow (#F5C518)
        brand("river_mobility", "River Mobility", "R", 0xFF2B5B84.toInt(), 0xFF1C1C1C.toInt(), 0xFF3BA99C.toInt()),
        // Ultraviolette: Aviation Red (#E62E2D), Stealth Black (#0B0B0B), Gunmetal Grey (#4A4D50)
        brand("ultraviolette", "Ultraviolette", "U", 0xFFE62E2D.toInt(), 0xFF4A4D50.toInt(), 0xFF48B5C4.toInt())
    )

    private val BY_ID: Map<String, BrandThemeSpec> = BRANDS.associateBy { it.id }

    fun of(brandId: String?): BrandThemeSpec = if (brandId == null) RUTA_DEFAULT else BY_ID[brandId] ?: RUTA_DEFAULT

    /**
     * Resolves the active theme from connection state and scooter metadata only (no MAC/PIN sniffing).
     * Disconnected, unknown, or demo-without-profile states return [RUTA_DEFAULT].
     */
    fun resolve(connected: Boolean, brand: Brand?): BrandThemeSpec =
        if (!connected || brand == null) RUTA_DEFAULT else of(brand.id)

    fun derivePalette(primarySeed: Int, tertiarySeed: Int, isDark: Boolean): RutaPalette {
        val hue = hueOf(primarySeed)
        val tHue = hueOf(tertiarySeed)
        if (isDark) {
            val bg = hsl(hue, 0.16f, 0.05f)
            val surface = hsl(hue, 0.14f, 0.09f)
            val surfaceLow = hsl(hue, 0.14f, 0.11f)
            val surfaceContainer = hsl(hue, 0.14f, 0.13f)
            val surfaceHigh = hsl(hue, 0.14f, 0.16f)
            val surfaceHighest = hsl(hue, 0.14f, 0.20f)
            val surfaceLowest = hsl(hue, 0.16f, 0.03f)
            val onSurface = hsl(hue, 0.12f, 0.94f)
            val onSurfaceVariant = ensureContrast(hsl(hue, 0.10f, 0.72f), surfaceHigh, 4.5)
            val outline = ensureContrast(hsl(hue, 0.12f, 0.45f), surface, 2.2)
            val outlineVariant = hsl(hue, 0.14f, 0.22f)

            val primary = ensureContrast(hsl(hue, 0.78f, 0.74f), surfaceHigh, 4.8)
            val onPrimary = ensureContrast(hsl(hue, 0.65f, 0.12f), primary, 4.8)
            val primaryContainer = hsl(hue, 0.55f, 0.24f)
            val onPrimaryContainer = ensureContrast(hsl(hue, 0.80f, 0.90f), primaryContainer, 4.8)

            val secondary = ensureContrast(hsl(hue, 0.22f, 0.76f), surfaceHigh, 4.5)
            val onSecondary = ensureContrast(hsl(hue, 0.24f, 0.14f), secondary, 4.5)
            val secondaryContainer = hsl(hue, 0.18f, 0.18f)
            val onSecondaryContainer = ensureContrast(hsl(hue, 0.20f, 0.88f), secondaryContainer, 4.5)

            val tertiary = ensureContrast(hsl(tHue, 0.65f, 0.72f), surfaceHigh, 4.8)
            val onTertiary = ensureContrast(hsl(tHue, 0.65f, 0.12f), tertiary, 4.8)
            val tertiaryContainer = hsl(tHue, 0.50f, 0.22f)
            val onTertiaryContainer = ensureContrast(hsl(tHue, 0.70f, 0.88f), tertiaryContainer, 4.8)

            return RutaPalette(
                isDark = true,
                background = bg,
                surface = surface,
                surfaceContainerLow = surfaceLow,
                surfaceContainer = surfaceContainer,
                surfaceContainerHigh = surfaceHigh,
                surfaceContainerHighest = surfaceHighest,
                surfaceContainerLowest = surfaceLowest,
                onSurface = onSurface,
                onSurfaceVariant = onSurfaceVariant,
                outline = outline,
                outlineVariant = outlineVariant,
                primary = primary,
                onPrimary = onPrimary,
                primaryContainer = primaryContainer,
                onPrimaryContainer = onPrimaryContainer,
                secondary = secondary,
                onSecondary = onSecondary,
                secondaryContainer = secondaryContainer,
                onSecondaryContainer = onSecondaryContainer,
                tertiary = tertiary,
                onTertiary = onTertiary,
                tertiaryContainer = tertiaryContainer,
                onTertiaryContainer = onTertiaryContainer,
                warning = 0xFFF0C36A.toInt(),
                onWarning = 0xFF2B1E05.toInt(),
                warningContainer = 0xFF3A2D12.toInt(),
                onWarningContainer = 0xFFFFE2B0.toInt(),
                error = 0xFFF2B8B5.toInt(),
                onError = 0xFF4A1412.toInt(),
                errorContainer = 0xFF4A1F1C.toInt(),
                onErrorContainer = 0xFFFFDAD6.toInt(),
                inverseSurface = onSurface,
                inverseOnSurface = surface,
                inversePrimary = hsl(hue, 0.70f, 0.36f)
            )
        } else {
            val bg = hsl(hue, 0.14f, 0.96f)
            val surface = hsl(hue, 0.12f, 0.985f)
            val surfaceLow = hsl(hue, 0.12f, 0.945f)
            val surfaceContainer = hsl(hue, 0.12f, 0.925f)
            val surfaceHigh = hsl(hue, 0.12f, 0.90f)
            val surfaceHighest = hsl(hue, 0.12f, 0.87f)
            val surfaceLowest = 0xFFFFFFFF.toInt()
            val onSurface = hsl(hue, 0.16f, 0.11f)
            val onSurfaceVariant = ensureContrast(hsl(hue, 0.12f, 0.31f), surfaceHigh, 4.8)
            val outline = ensureContrast(hsl(hue, 0.10f, 0.45f), surface, 2.5)
            val outlineVariant = hsl(hue, 0.12f, 0.79f)

            val primary = ensureContrast(hsl(hue, 0.78f, 0.36f), surfaceHigh, 4.8)
            val onPrimary = 0xFFFFFFFF.toInt()
            val primaryContainer = hsl(hue, 0.75f, 0.90f)
            val onPrimaryContainer = ensureContrast(hsl(hue, 0.75f, 0.15f), primaryContainer, 4.8)

            val secondary = ensureContrast(hsl(hue, 0.24f, 0.34f), surfaceHigh, 4.5)
            val onSecondary = 0xFFFFFFFF.toInt()
            val secondaryContainer = hsl(hue, 0.22f, 0.89f)
            val onSecondaryContainer = ensureContrast(hsl(hue, 0.24f, 0.15f), secondaryContainer, 4.5)

            val tertiary = ensureContrast(hsl(tHue, 0.70f, 0.32f), surfaceHigh, 4.8)
            val onTertiary = 0xFFFFFFFF.toInt()
            val tertiaryContainer = hsl(tHue, 0.65f, 0.89f)
            val onTertiaryContainer = ensureContrast(hsl(tHue, 0.70f, 0.14f), tertiaryContainer, 4.8)

            return RutaPalette(
                isDark = false,
                background = bg,
                surface = surface,
                surfaceContainerLow = surfaceLow,
                surfaceContainer = surfaceContainer,
                surfaceContainerHigh = surfaceHigh,
                surfaceContainerHighest = surfaceHighest,
                surfaceContainerLowest = surfaceLowest,
                onSurface = onSurface,
                onSurfaceVariant = onSurfaceVariant,
                outline = outline,
                outlineVariant = outlineVariant,
                primary = primary,
                onPrimary = onPrimary,
                primaryContainer = primaryContainer,
                onPrimaryContainer = onPrimaryContainer,
                secondary = secondary,
                onSecondary = onSecondary,
                secondaryContainer = secondaryContainer,
                onSecondaryContainer = onSecondaryContainer,
                tertiary = tertiary,
                onTertiary = onTertiary,
                tertiaryContainer = tertiaryContainer,
                onTertiaryContainer = onTertiaryContainer,
                warning = 0xFF7D5300.toInt(),
                onWarning = 0xFFFFFFFF.toInt(),
                warningContainer = 0xFFFFE2B0.toInt(),
                onWarningContainer = 0xFF281800.toInt(),
                error = 0xFFB3261E.toInt(),
                onError = 0xFFFFFFFF.toInt(),
                errorContainer = 0xFFF9DEDC.toInt(),
                onErrorContainer = 0xFF410E0B.toInt(),
                inverseSurface = hsl(hue, 0.14f, 0.18f),
                inverseOnSurface = hsl(hue, 0.12f, 0.94f),
                inversePrimary = hsl(hue, 0.78f, 0.74f)
            )
        }
    }

    fun contrastRatio(fg: Int, bg: Int): Double {
        val l1 = relativeLuminance(fg)
        val l2 = relativeLuminance(bg)
        val bright = max(l1, l2)
        val dark = min(l1, l2)
        return (bright + 0.05) / (dark + 0.05)
    }

    private fun relativeLuminance(argb: Int): Double {
        fun channel(c: Int): Double {
            val v = (c and 0xFF) / 255.0
            return if (v <= 0.03928) v / 12.92 else ((v + 0.055) / 1.055).pow(2.4)
        }
        return 0.2126 * channel(argb ushr 16) + 0.7152 * channel(argb ushr 8) + 0.0722 * channel(argb)
    }

    private fun ensureContrast(fg: Int, bg: Int, minRatio: Double): Int {
        if (contrastRatio(fg, bg) >= minRatio) return fg
        val bgLum = relativeLuminance(bg)
        val targetWhite = bgLum < 0.18
        var cur = fg
        val h = hueOf(fg)
        val s = satOf(fg)
        var l = lightOf(fg)
        for (i in 0 until 24) {
            l = if (targetWhite) min(0.97f, l + 0.04f) else max(0.05f, l - 0.04f)
            cur = hsl(h, s, l)
            if (contrastRatio(cur, bg) >= minRatio) return cur
        }
        return if (targetWhite) 0xFFFFFFFF.toInt() else 0xFF000000.toInt()
    }

    private fun hueOf(argb: Int): Float {
        val r = ((argb ushr 16) and 0xFF) / 255f
        val g = ((argb ushr 8) and 0xFF) / 255f
        val b = (argb and 0xFF) / 255f
        val mx = max(r, max(g, b))
        val mn = min(r, min(g, b))
        val d = mx - mn
        if (d == 0f) return 0f
        var h = when (mx) {
            r -> ((g - b) / d) % 6f
            g -> (b - r) / d + 2f
            else -> (r - g) / d + 4f
        }
        h *= 60f
        if (h < 0f) h += 360f
        return h
    }

    private fun satOf(argb: Int): Float {
        val r = ((argb ushr 16) and 0xFF) / 255f
        val g = ((argb ushr 8) and 0xFF) / 255f
        val b = (argb and 0xFF) / 255f
        val mx = max(r, max(g, b))
        val mn = min(r, min(g, b))
        val l = (mx + mn) / 2f
        val d = mx - mn
        return if (d == 0f) 0f else d / (1f - kotlin.math.abs(2f * l - 1f))
    }

    private fun lightOf(argb: Int): Float {
        val r = ((argb ushr 16) and 0xFF) / 255f
        val g = ((argb ushr 8) and 0xFF) / 255f
        val b = (argb and 0xFF) / 255f
        return (max(r, max(g, b)) + min(r, min(g, b))) / 2f
    }

    private fun hsl(h: Float, s: Float, l: Float): Int {
        val c = (1f - kotlin.math.abs(2f * l - 1f)) * s
        val x = c * (1f - kotlin.math.abs((h / 60f) % 2f - 1f))
        val m = l - c / 2f
        val (r1, g1, b1) = when {
            h < 60f -> Triple(c, x, 0f)
            h < 120f -> Triple(x, c, 0f)
            h < 180f -> Triple(0f, c, x)
            h < 240f -> Triple(0f, x, c)
            h < 300f -> Triple(x, 0f, c)
            else -> Triple(c, 0f, x)
        }
        val r = ((r1 + m) * 255f).roundToInt().coerceIn(0, 255)
        val g = ((g1 + m) * 255f).roundToInt().coerceIn(0, 255)
        val b = ((b1 + m) * 255f).roundToInt().coerceIn(0, 255)
        return (0xFF shl 24) or (r shl 16) or (g shl 8) or b
    }
}
