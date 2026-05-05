package com.example.myoaxaca.ui

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.NaturePeople
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myoaxaca.R
import com.example.myoaxaca.model.Recommendation
import com.example.myoaxaca.model.RecommendationCategory

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
fun OaxacaApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    val viewModel: OaxacaViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val isExpanded = windowSize == WindowWidthSizeClass.Expanded
    val activity = (LocalContext.current as Activity)

    Scaffold(
        topBar = {
            OaxacaAppBar(
                isShowingCategories = uiState.isShowingCategories,
                isShowingDetail = uiState.isShowingDetail,
                isExpanded = isExpanded,
                onBackFromDetail = { viewModel.navigateToList() },
                onBackFromList = { viewModel.navigateToCategories() }
            )
        }
    ) { innerPadding ->
        if (isExpanded) {
            if (uiState.isShowingCategories) {
                CategoriesScreen(
                    onCategoryClick = { viewModel.selectCategory(it) },
                    contentPadding = innerPadding,
                    modifier = modifier.fillMaxSize()
                )
            } else {
                Row(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    RecommendationsList(
                        recommendations = uiState.recommendations,
                        onItemClick = { viewModel.selectRecommendation(it) },
                        modifier = Modifier.weight(1f)
                    )
                    RecommendationDetail(
                        recommendation = uiState.selectedRecommendation,
                        onBackPressed = { activity.finish() },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        } else {
            when {
                uiState.isShowingCategories -> CategoriesScreen(
                    onCategoryClick = { viewModel.selectCategory(it) },
                    contentPadding = innerPadding,
                    modifier = modifier.fillMaxSize()
                )
                !uiState.isShowingDetail -> RecommendationsList(
                    recommendations = uiState.recommendations,
                    onItemClick = { viewModel.selectRecommendation(it) },
                    contentPadding = innerPadding,
                    modifier = modifier.fillMaxSize()
                )
                else -> RecommendationDetail(
                    recommendation = uiState.selectedRecommendation,
                    onBackPressed = { viewModel.navigateToList() },
                    modifier = modifier.fillMaxSize()
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OaxacaAppBar(
    isShowingCategories: Boolean,
    isShowingDetail: Boolean,
    isExpanded: Boolean,
    onBackFromDetail: () -> Unit,
    onBackFromList: () -> Unit,
    modifier: Modifier = Modifier
) {
    val showBack = (!isExpanded && !isShowingCategories)
    TopAppBar(
        title = {
            Text(
                text = when {
                    isShowingCategories || isExpanded -> stringResource(R.string.app_name)
                    else -> stringResource(R.string.recommendations_for)
                }
            )
        },
        navigationIcon = {
            if (showBack) {
                IconButton(onClick = {
                    if (isShowingDetail) onBackFromDetail() else onBackFromList()
                }) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back_button)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        modifier = modifier
    )
}

@Composable
fun CategoriesScreen(
    onCategoryClick: (RecommendationCategory) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    val categories = listOf(
        Triple(RecommendationCategory.Restaurants, R.string.category_restaurants, Icons.Filled.Restaurant),
        Triple(RecommendationCategory.Cafes, R.string.category_cafes, Icons.Filled.LocalCafe),
        Triple(RecommendationCategory.TouristSpots, R.string.category_tourist, Icons.Filled.NaturePeople),
        Triple(RecommendationCategory.Parks, R.string.category_parks, Icons.Filled.Park),
    )
    LazyColumn(
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.padding(16.dp)
    ) {
        items(categories) { (category, nameRes, icon) ->
            CategoryCard(
                nameRes = nameRes,
                icon = icon,
                onClick = { onCategoryClick(category) }
            )
        }
    }
}

@Composable
fun CategoryCard(
    nameRes: Int,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.size(16.dp))
            Text(
                text = stringResource(nameRes),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun RecommendationsList(
    recommendations: List<Recommendation>,
    onItemClick: (Recommendation) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyColumn(
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier.padding(16.dp)
    ) {
        items(recommendations, key = { it.id }) { recommendation ->
            RecommendationCard(
                recommendation = recommendation,
                onClick = { onItemClick(recommendation) }
            )
        }
    }
}

@Composable
fun RecommendationCard(
    recommendation: Recommendation,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        ) {
            Image(
                painter = painterResource(recommendation.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(100.dp)
            )
            Column(
                modifier = Modifier
                    .padding(12.dp)
                    .weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = stringResource(recommendation.nameRes),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.size(4.dp))
                Text(
                    text = stringResource(recommendation.descriptionRes),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 3
                )
            }
        }
    }
}

@Composable
fun RecommendationDetail(
    recommendation: Recommendation,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBackPressed() }
    val scrollState = rememberScrollState()
    Column(
        modifier = modifier.verticalScroll(scrollState)
    ) {
        Box {
            Image(
                painter = painterResource(recommendation.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
            )
        }
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(recommendation.nameRes),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.size(8.dp))
            Text(
                text = stringResource(recommendation.descriptionRes),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}