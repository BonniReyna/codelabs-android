package com.example.myoaxaca.data

import com.example.myoaxaca.R
import com.example.myoaxaca.model.Recommendation
import com.example.myoaxaca.model.RecommendationCategory

object LocalOaxacaDataProvider {

    val recommendations = listOf(
        // Restaurantes
        Recommendation(
            id = 1,
            nameRes = R.string.rest_casa_oaxaca,
            descriptionRes = R.string.rest_casa_oaxaca_desc,
            imageRes = R.drawable.casaoaxacarest,
            category = RecommendationCategory.Restaurants
        ),
        Recommendation(
            id = 2,
            nameRes = R.string.rest_danzantes,
            descriptionRes = R.string.rest_danzantes_desc,
            imageRes = R.drawable.losdanzantesrest,
            category = RecommendationCategory.Restaurants
        ),
        Recommendation(
            id = 3,
            nameRes = R.string.rest_biznaga,
            descriptionRes = R.string.rest_biznaga_desc,
            imageRes = R.drawable.labiznagarest,
            category = RecommendationCategory.Restaurants
        ),
        Recommendation(
            id = 4,
            nameRes = R.string.rest_zandunga,
            descriptionRes = R.string.rest_zandunga_desc,
            imageRes = R.drawable.zandungarest,
            category = RecommendationCategory.Restaurants
        ),
        // Cafeterías
        Recommendation(
            id = 5,
            nameRes = R.string.cafe_brujula,
            descriptionRes = R.string.cafe_brujula_desc,
            imageRes = R.drawable.cafebrujulacaf,
            category = RecommendationCategory.Cafes
        ),
        Recommendation(
            id = 6,
            nameRes = R.string.cafe_itanoni,
            descriptionRes = R.string.cafe_itanoni_desc,
            imageRes = R.drawable.itanonicaf,
            category = RecommendationCategory.Cafes
        ),
        Recommendation(
            id = 7,
            nameRes = R.string.cafe_cuiles,
            descriptionRes = R.string.cafe_cuiles_desc,
            imageRes = R.drawable.loscuilescaf,
            category = RecommendationCategory.Cafes
        ),
        Recommendation(
            id = 8,
            nameRes = R.string.cafe_negro,
            descriptionRes = R.string.cafe_negro_desc,
            imageRes = R.drawable.negrocafecaf,
            category = RecommendationCategory.Cafes
        ),
        // Turísticos
        Recommendation(
            id = 9,
            nameRes = R.string.tour_monte_alban,
            descriptionRes = R.string.tour_monte_alban_desc,
            imageRes = R.drawable.montealanturistic,
            category = RecommendationCategory.TouristSpots
        ),
        Recommendation(
            id = 10,
            nameRes = R.string.tour_santo_domingo,
            descriptionRes = R.string.tour_santo_domingo_desc,
            imageRes = R.drawable.exconventodesantodomingodeguzmanturistic,
            category = RecommendationCategory.TouristSpots
        ),
        Recommendation(
            id = 11,
            nameRes = R.string.tour_textil,
            descriptionRes = R.string.tour_textil_desc,
            imageRes = R.drawable.museotextilturistic,
            category = RecommendationCategory.TouristSpots
        ),
        Recommendation(
            id = 12,
            nameRes = R.string.tour_hierve,
            descriptionRes = R.string.tour_hierve_desc,
            imageRes = R.drawable.hierveelaguaturistic,
            category = RecommendationCategory.TouristSpots
        ),
        // Parques
        Recommendation(
            id = 13,
            nameRes = R.string.park_etnobotanico,
            descriptionRes = R.string.park_etnobotanico_desc,
            imageRes = R.drawable.jardinetnobotanicooaxacapark,
            category = RecommendationCategory.Parks
        ),
        Recommendation(
            id = 14,
            nameRes = R.string.park_llano,
            descriptionRes = R.string.park_llano_desc,
            imageRes = R.drawable.parqueelllanopark,
            category = RecommendationCategory.Parks
        ),
        Recommendation(
            id = 15,
            nameRes = R.string.park_fortin,
            descriptionRes = R.string.park_fortin_desc,
            imageRes = R.drawable.cerrodelfortinpark,
            category = RecommendationCategory.Parks
        ),
        Recommendation(
            id = 16,
            nameRes = R.string.park_juarez,
            descriptionRes = R.string.park_juarez_desc,
            imageRes = R.drawable.parquejuarezpark,
            category = RecommendationCategory.Parks
        )
    )

    fun getByCategory(category: RecommendationCategory) =
        recommendations.filter { it.category == category }

    val defaultRecommendation = recommendations.first()
}