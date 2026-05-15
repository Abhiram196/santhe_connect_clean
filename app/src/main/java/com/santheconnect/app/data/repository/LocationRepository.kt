package com.santheconnect.app.data.repository

import com.santheconnect.app.data.model.Location
import com.santheconnect.app.network.SupabaseClientProvider
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

class LocationRepository {

    private val client = SupabaseClientProvider.client

    /** Fetch all locations from Supabase */
    suspend fun getAllLocations(): Result<List<Location>> {
        return try {
            val result = client.from("locations")
                .select()
                .decodeList<Location>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /** Fetch locations filtered by category */
    suspend fun getLocationsByCategory(category: String): Result<List<Location>> {
        return try {
            val result = client.from("locations")
                .select {
                    filter {
                        eq("category", category)
                    }
                }
                .decodeList<Location>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /** Fetch locations filtered by market day */
    suspend fun getLocationsByMarketDay(day: String): Result<List<Location>> {
        return try {
            val result = client.from("locations")
                .select {
                    filter {
                        eq("market_day", day)
                    }
                }
                .decodeList<Location>()
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /** Insert a new location into Supabase */
    suspend fun addLocation(location: Location): Result<Unit> {
        return try {
            client.from("locations").insert(location)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}