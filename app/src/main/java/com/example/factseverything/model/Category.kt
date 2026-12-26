package com.example.factseverything.model

import com.example.factseverything.R


enum class Category (
    val displayName: String,
    val iconResId: Int,
) {
        ANIMALS(
            "Животные",
            R.drawable.pets
        ),

    HISTORY(
    "История",
    R.drawable.history
    ),

    SCIENCE(
        "Наука",
        R.drawable.science
    ),

    RANDOM(
        "Случайная",
        R.drawable.random
    ),
}