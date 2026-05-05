package com.example.myoaxaca.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Recommendation(
    val id: Int,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes: Int,
    val category: RecommendationCategory
)

enum class RecommendationCategory {
    Restaurants,
    Cafes,
    TouristSpots,
    Parks
}