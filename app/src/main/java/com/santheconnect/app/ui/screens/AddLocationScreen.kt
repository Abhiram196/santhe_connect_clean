package com.santheconnect.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.santheconnect.app.ui.components.LoadingScreen
import com.santheconnect.app.ui.theme.KarnatakaGold
import com.santheconnect.app.ui.theme.DarkBrown
import com.santheconnect.app.ui.theme.SandBeige
import com.santheconnect.app.viewmodel.AddLocationViewModel
import com.santheconnect.app.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddLocationScreen(viewModel: AddLocationViewModel) {
    val submitState by viewModel.submitState.collectAsState()
    val name by viewModel.name.collectAsState()
    val category by viewModel.category.collectAsState()
    val description by viewModel.description.collectAsState()
    val village by viewModel.village.collectAsState()
    val marketDay by viewModel.marketDay.collectAsState()
    val specialty by viewModel.specialty.collectAsState()

    var categoryExpanded by remember { mutableStateOf(false) }
    var marketDayExpanded by remember { mutableStateOf(false) }

    // Show success snackbar
    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(submitState) {
        when (submitState) {
            is UiState.Success -> {
                snackbarHostState.showSnackbar("Location added successfully!")
                viewModel.resetState()
            }
            is UiState.Error -> {
                snackbarHostState.showSnackbar(
                    (submitState as UiState.Error).message
                )
                viewModel.resetState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Location") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KarnatakaGold.copy(alpha = 0.15f)
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = SandBeige
    ) { padding ->

        if (submitState is UiState.Loading) {
            LoadingScreen("Submitting...")
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Share a hidden gem",
                style = MaterialTheme.typography.headlineMedium,
                color = DarkBrown
            )

            OutlinedTextField(
                value = name,
                onValueChange = { viewModel.name.value = it },
                label = { Text("Location Name *") },
                placeholder = { Text("e.g. Dharwad Santhe") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Category Dropdown
            ExposedDropdownMenuBox(
                expanded = categoryExpanded,
                onExpandedChange = { categoryExpanded = it }
            ) {
                OutlinedTextField(
                    value = category,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category *") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = categoryExpanded,
                    onDismissRequest = { categoryExpanded = false }
                ) {
                    viewModel.categories.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                viewModel.category.value = option
                                categoryExpanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = village,
                onValueChange = { viewModel.village.value = it },
                label = { Text("Village / Town") },
                placeholder = { Text("e.g. Dharwad") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = description,
                onValueChange = { viewModel.description.value = it },
                label = { Text("Description") },
                placeholder = { Text("Describe this place...") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            OutlinedTextField(
                value = specialty,
                onValueChange = { viewModel.specialty.value = it },
                label = { Text("Specialty") },
                placeholder = { Text("e.g. Dharwad Peda, Silk Sarees...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Market Day Dropdown
            ExposedDropdownMenuBox(
                expanded = marketDayExpanded,
                onExpandedChange = { marketDayExpanded = it }
            ) {
                OutlinedTextField(
                    value = marketDay,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Market Day") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = marketDayExpanded) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = marketDayExpanded,
                    onDismissRequest = { marketDayExpanded = false }
                ) {
                    viewModel.marketDays.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                viewModel.marketDay.value = option
                                marketDayExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { viewModel.submitLocation() },
                modifier = Modifier.fillMaxWidth(),
                enabled = name.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = KarnatakaGold)
            ) {
                Text(
                    text = "Submit Location",
                    color = DarkBrown,
                    modifier = Modifier.padding(vertical = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}