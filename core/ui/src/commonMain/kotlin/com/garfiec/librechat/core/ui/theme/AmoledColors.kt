package com.garfiec.librechat.core.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color

/**
 * [this] with every surface role painted pure black, so a dark theme reads as true AMOLED black
 * instead of the generated dark grey. Only fills change: the on-colours, accents, status roles and
 * outlines are untouched, so text and controls keep the contrast they had.
 *
 * `surfaceTint` goes black too, or Material's elevation tint would lift a sheet back off black.
 */
internal fun ColorScheme.amoledBlack(): ColorScheme = copy(
    background = Color.Black,
    surface = Color.Black,
    surfaceVariant = Color.Black,
    surfaceDim = Color.Black,
    surfaceBright = Color.Black,
    surfaceTint = Color.Black,
    surfaceContainerLowest = Color.Black,
    surfaceContainerLow = Color.Black,
    surfaceContainer = Color.Black,
    surfaceContainerHigh = Color.Black,
    surfaceContainerHighest = Color.Black,
)
