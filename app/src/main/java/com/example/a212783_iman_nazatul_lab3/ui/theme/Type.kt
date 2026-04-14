package com.example.a212783_iman_nazatul_lab3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.a212783_iman_nazatul_lab3.R

// 1. Daftar FontFamily Adamina
val Adamina = FontFamily(
    Font(R.font.adamina_regular, FontWeight.Normal)
)

// 2. Set Typography mengikut kategori Material 3
val Typography = Typography(
    // Display digunakan untuk logo "weVOLT"
    displaySmall = TextStyle(
        fontFamily = Adamina,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp
    ),
    // Headline digunakan untuk tajuk section
    headlineSmall = TextStyle(
        fontFamily = Adamina,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp
    ),
    // Title digunakan untuk nama charger dalam Card
    titleLarge = TextStyle(
        fontFamily = Adamina,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
    ),
    // Body digunakan untuk teks biasa (lokasi, harga)
    bodyMedium = TextStyle(
        fontFamily = Adamina,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    // Label digunakan untuk rating dan status
    labelLarge = TextStyle(
        fontFamily = Adamina,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp
    )
)