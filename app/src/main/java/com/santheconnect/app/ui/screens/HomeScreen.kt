package com.santheconnect.app.ui.screens

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.santheconnect.app.ui.components.ErrorScreen
import com.santheconnect.app.ui.components.LoadingScreen
import com.santheconnect.app.ui.components.LocationCard
import com.santheconnect.app.ui.theme.DarkBrown
import com.santheconnect.app.ui.theme.KarnatakaGold
import com.santheconnect.app.ui.theme.SandBeige
import com.santheconnect.app.viewmodel.LocationViewModel
import com.santheconnect.app.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: LocationViewModel) {

    val locationsState by viewModel.locationsState.collectAsState()

    val selectedCategory by viewModel.selectedCategory.collectAsState()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Column {

                        Text(
                            text = "SantheConnect",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = DarkBrown
                        )

                        Text(
                            text = "Discover Karnataka's hidden gems",
                            style = MaterialTheme.typography.labelMedium,
                            color = DarkBrown.copy(alpha = 0.6f)
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KarnatakaGold.copy(alpha = 0.15f)
                )
            )
        },

        containerColor = SandBeige

    ) { padding ->

        when (val state = locationsState) {

            is UiState.Loading -> {

                LoadingScreen("Fetching locations...")
            }

            is UiState.Error -> {

                ErrorScreen(
                    message = state.message,
                    onRetry = { viewModel.loadLocations() }
                )
            }

            is UiState.Success -> {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),

                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {

                    item {

                        Row(
                            modifier = Modifier
                                .horizontalScroll(rememberScrollState())
                                .padding(
                                    horizontal = 16.dp,
                                    vertical = 10.dp
                                ),

                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            viewModel.categories.forEach { category ->

                                FilterChip(
                                    selected = selectedCategory == category,

                                    onClick = {
                                        viewModel.filterByCategory(category)
                                    },

                                    label = {
                                        Text(category)
                                    },

                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = KarnatakaGold,
                                        selectedLabelColor = DarkBrown
                                    )
                                )
                            }
                        }
                    }

                    if (state.data.isEmpty()) {

                        item {

                            Box(
                                modifier = Modifier
                                    .fillParentMaxSize()
                                    .padding(32.dp),

                                contentAlignment = Alignment.Center
                            ) {

                                Text(
                                    text = "No locations found for \"$selectedCategory\"",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = DarkBrown.copy(alpha = 0.6f)
                                )
                            }
                        }

                    } else {

                        items(
                            items = state.data,
                            key = { it.id }
                        ) { location ->

                            LocationCard(
                                location = location
                            )
                        }
                    }
                }
            }
        }
    }
}