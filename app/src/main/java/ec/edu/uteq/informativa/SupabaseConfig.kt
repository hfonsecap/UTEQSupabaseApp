package ec.edu.uteq.informativa

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

/**
 * Cliente único de Supabase para toda la aplicación.
 * Las tablas solo tienen permiso de lectura (RLS) para el rol anon,
 * por eso se usa la clave pública (anon / publishable).
 */
object SupabaseConfig {
    private const val SUPABASE_URL = "https://lbcwxwifxxesrwoyoezf.supabase.co"
    private const val SUPABASE_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6ImxiY3d4d2lmeHhlc3J3b3lvZXpmIiwicm9sZSI6ImFub24iLCJpYXQiOjE3OTQ4OTkwNjUsImV4cCI6MjExMDQ3NTA2NX0.Yy-OPnRWV2fdu6t_nlofNs8w69VkT98w2oLYCA2sRjc"

    val cliente: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = SUPABASE_URL,
            supabaseKey = SUPABASE_KEY
        ) {
            install(Postgrest)
        }
    }
}
