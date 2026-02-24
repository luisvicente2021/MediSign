
package com.example.medisign

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.functions.Functions

object SupabaseProvider {

    val client = createSupabaseClient(
        supabaseUrl = "https://pmdtppifezaetxqpiexr.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InBtZHRwcGlmZXphZXR4cXBpZXhyIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzAyNTExNTMsImV4cCI6MjA4NTgyNzE1M30.tsYv5UR3Atfmlh7v3SaoCMccNnnGOjIaxZieL9HQ9k8"
    ) {
        install(Postgrest)
        install(Auth)
        install(Functions)  // ✅ IMPORTANTE
    }
}
