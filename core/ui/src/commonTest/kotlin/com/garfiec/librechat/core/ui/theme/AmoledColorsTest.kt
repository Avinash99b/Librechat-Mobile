package com.garfiec.librechat.core.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import kotlin.test.Test
import kotlin.test.assertEquals

class AmoledColorsTest {

    @Test
    fun darkSurfacesBecomePureBlackAndInkAccentsOutlinesSurvive() {
        val dark = darkColorScheme(
            primary = Color(0xFFABCDEF),
            error = Color(0xFFFF5555),
            outline = Color(0xFF777777),
            outlineVariant = Color(0xFF444444),
            onSurface = Color(0xFFE6E1E5),
            onBackground = Color(0xFFE6E1E5),
            onSurfaceVariant = Color(0xFFCAC4D0),
        )
        val black = dark.amoledBlack()

        listOf(
            black.background,
            black.surface,
            black.surfaceVariant,
            black.surfaceDim,
            black.surfaceBright,
            black.surfaceTint,
            black.surfaceContainerLowest,
            black.surfaceContainerLow,
            black.surfaceContainer,
            black.surfaceContainerHigh,
            black.surfaceContainerHighest,
        ).forEach { assertEquals(Color.Black, it) }

        // Ink, accents, status roles, outlines and the inverse (snackbar) surface are untouched.
        assertEquals(dark.onSurface, black.onSurface)
        assertEquals(dark.onBackground, black.onBackground)
        assertEquals(dark.onSurfaceVariant, black.onSurfaceVariant)
        assertEquals(dark.primary, black.primary)
        assertEquals(dark.error, black.error)
        assertEquals(dark.outline, black.outline)
        assertEquals(dark.outlineVariant, black.outlineVariant)
        assertEquals(dark.inverseSurface, black.inverseSurface)
    }

    @Test
    fun switchboardTokensFollowTheBlackenedScheme() {
        val tokens = ThemeTokens.switchboard(darkColorScheme().amoledBlack(), dark = true)
        assertEquals(Color.Black, tokens.chat.canvas)
        assertEquals(Color.Black, tokens.page.surfacePrimary)
        assertEquals(Color.Black, tokens.chrome.dialog)
    }
}
