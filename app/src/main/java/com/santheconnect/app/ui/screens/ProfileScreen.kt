package com.santheconnect.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.santheconnect.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = KarnatakaGold.copy(alpha = 0.15f)
                )
            )
        },
        containerColor = SandBeige
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // Avatar
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(KarnatakaGold),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = null,
                    tint = LightCream,
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Explorer",
                style = MaterialTheme.typography.headlineMedium,
                color = DarkBrown
            )

            Text(
                text = "Karnataka Tourism Contributor",
                style = MaterialTheme.typography.bodyMedium,
                color = MediumBrown
            )

            Spacer(modifier = Modifier.height(40.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = LightCream)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "About SantheConnect",
                        style = MaterialTheme.typography.titleMedium,
                        color = DarkBrown
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "SantheConnect helps tourists discover authentic Karnataka experiences — from weekly village markets (Santhe) to local food, crafts, and home-based hospitality.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MediumBrown
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = LightCream)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Version",
                        style = MaterialTheme.typography.titleSmall,
                        color = MediumBrown
                    )
                    Text(
                        text = "1.0.0 (MVP)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DarkBrown
                    )
                }
            }
        }
    }
}