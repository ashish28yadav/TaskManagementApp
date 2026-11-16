package com.ashish.taskmanagementapp.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Lexend Deca typography mapping for Figma-generated styles.
 * Uses default system sans-serif fallback until Lexend Deca font binaries are added to res/font.
 */
val LexendDecaFontFamily = FontFamily.Default

object AppTypes {
    val type_Lexend_Deca_Semi_Bold_24px = TextStyle(
        fontFamily = LexendDecaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp
    )

    val type_Lexend_Deca_Regular_14px = TextStyle(
        fontFamily = LexendDecaFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )

    val type_Lexend_Deca_Semi_Bold_19px = TextStyle(
        fontFamily = LexendDecaFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 19.sp,
        lineHeight = 24.sp
    )
}
