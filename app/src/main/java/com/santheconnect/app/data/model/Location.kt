package com.santheconnect.app.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Location(

    val id: Long = 0,

    val name: String = "",

    val category: String = "",

    val description: String? = null,

    val latitude: Double = 0.0,

    val longitude: Double = 0.0,

    @SerialName("image_url")
    val imageUrl: String? = null,

    val village: String? = null,

    @SerialName("market_day")
    val marketDay: String? = null,

    val specialty: String? = null
)