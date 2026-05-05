package com.example.myoaxaca.ui

import androidx.lifecycle.ViewModel
import com.example.myoaxaca.data.LocalOaxacaDataProvider
import com.example.myoaxaca.model.Recommendation
import com.example.myoaxaca.model.RecommendationCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class OaxacaViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OaxacaUiState())
    val uiState: StateFlow<OaxacaUiState> = _uiState

    fun selectCategory(category: RecommendationCategory) {
        _uiState.update {
            it.copy(
                selectedCategory = category,
                recommendations = LocalOaxacaDataProvider.getByCategory(category),
                selectedRecommendation = LocalOaxacaDataProvider.getByCategory(category).first(),
                isShowingCategories = false,
                isShowingDetail = false
            )
        }
    }

    fun selectRecommendation(recommendation: Recommendation) {
        _uiState.update {
            it.copy(
                selectedRecommendation = recommendation,
                isShowingDetail = true
            )
        }
    }

    fun navigateToCategories() {
        _uiState.update {
            it.copy(isShowingCategories = true, isShowingDetail = false)
        }
    }

    fun navigateToList() {
        _uiState.update {
            it.copy(isShowingDetail = false)
        }
    }
}

data class OaxacaUiState(
    val selectedCategory: RecommendationCategory = RecommendationCategory.Restaurants,
    val recommendations: List<Recommendation> = LocalOaxacaDataProvider.getByCategory(
        RecommendationCategory.Restaurants
    ),
    val selectedRecommendation: Recommendation = LocalOaxacaDataProvider.defaultRecommendation,
    val isShowingCategories: Boolean = true,
    val isShowingDetail: Boolean = false
)