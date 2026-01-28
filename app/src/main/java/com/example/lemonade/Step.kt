package com.example.lemonade

import androidx.annotation.StringRes

data class Step(
    val image: Image,
    @field:StringRes val instructions: Int
)
