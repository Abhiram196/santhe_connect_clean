package com.santheconnect.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.santheconnect.app.data.model.Location
import com.santheconnect.app.ui.theme.*

@Composable
fun LocationCard(
    location: Location,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = LightCream)
    ) {
        Column {

            // IMAGE SECTION
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp
                        )
                    )
            ) {

                if (!location.imageUrl.isNullOrEmpty()) {

                    AsyncImage(
                        model = location.imageUrl,
                        contentDescription = location.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )

                } else {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        KarnatakaGold,
                                        Terracotta
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = location.name
                                .take(2)
                                .uppercase(),
                            style = MaterialTheme.typography.headlineLarge,
                            color = LightCream
                        )
                    }
                }

                // CATEGORY BADGE
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = KarnatakaGold
                ) {

                    Text(
                        text = location.category,
                        modifier = Modifier.padding(
                            horizontal = 8.dp,
                            vertical = 4.dp
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = DarkBrown
                    )
                }
            }

            // CONTENT SECTION
            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                Text(
                    text = location.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = DarkBrown,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                if (!location.description.isNullOrEmpty()) {

                    Text(
                        text = location.description ?: "",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MediumBrown,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // VILLAGE
                    if (!location.village.isNullOrEmpty()) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = null,
                                tint = Terracotta,
                                modifier = Modifier.size(14.dp)
                            )

                            Spacer(modifier = Modifier.width(2.dp))

                            Text(
                                text = location.village ?: "Unknown",
                                style = MaterialTheme.typography.labelMedium,
                                color = MediumBrown
                            )
                        }
                    }

                    // MARKET DAY
                    if (
                        !location.marketDay.isNullOrEmpty() &&
                        location.marketDay != "N/A"
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Filled.Schedule,
                                contentDescription = null,
                                tint = MysoreGreen,
                                modifier = Modifier.size(14.dp)
                            )

                            Spacer(modifier = Modifier.width(2.dp))

                            Text(
                                text = location.marketDay ?: "",
                                style = MaterialTheme.typography.labelMedium,
                                color = MysoreGreen
                            )
                        }
                    }
                }
            }
        }
    }
}