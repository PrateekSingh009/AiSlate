package com.example.aislate.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.aislate.R

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */

val tilt_neon_fontfamily = FontFamily(
    listOf(Font(R.font.tilt_neon, FontWeight.Normal))
)

val bungee_fontfamily = FontFamily(
listOf(Font(R.font.bungee, FontWeight.Normal))
)

val schibsted_grotesk_semibold_fontfamily = FontFamily(
listOf(Font(R.font.schibsted_grotesk_semibold, FontWeight.Normal))
)

val lato_fontfamily = FontFamily(
listOf(Font(R.font.lato, FontWeight.Normal))
)

val cantera_one_fontfamily = FontFamily(
listOf(Font(R.font.cantora_one, FontWeight.Normal))
)

val zen_antique_fontfamily = FontFamily(
    listOf(Font(R.font.zen_antique, FontWeight.Normal))
)