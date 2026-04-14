package com.example.a212783_iman_nazatul_lab3.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    // Small digunakan untuk Ikon (Bulat terus)
    small = RoundedCornerShape(50.dp),

    // Medium digunakan untuk Card (Gaya unik: tajam sikit kat bucu tertentu)
    medium = RoundedCornerShape(bottomStart = 16.dp, topEnd = 16.dp)
)