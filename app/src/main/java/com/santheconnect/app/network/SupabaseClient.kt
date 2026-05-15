package com.santheconnect.app.network

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClientProvider {

    val client = createSupabaseClient(
        supabaseUrl = "https://breulaocegklvutsxcsj.supabase.co",
        supabaseKey = "sb_publishable_bvUg5VtwySpg1THwIj_McA_OjD0vKaC"
    ) {
        install(Postgrest)
    }
}