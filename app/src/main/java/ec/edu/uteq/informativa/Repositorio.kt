package ec.edu.uteq.informativa

import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.serialization.json.JsonObject

/** Consultas a las tablas de Supabase usando el SDK de Kotlin (postgrest-kt). */
object Repositorio {

    private const val LIMITE = 10L

    suspend fun obtenerNoticias(): List<Noticia> =
        SupabaseConfig.cliente.from("noticias")
            .select(Columns.list("titulo", "categoria", "fecha_publicacion", "url", "imagen", "datos_api")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList<JsonObject>()
            .map { it.aNoticia() }

    suspend fun obtenerVideos(): List<Video> =
        SupabaseConfig.cliente.from("videos_youtube")
            .select(Columns.list("titulo", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList<JsonObject>()
            .map { it.aVideo() }

    suspend fun obtenerRevistas(): List<Revista> =
        SupabaseConfig.cliente.from("revistas")
            .select(Columns.list("titulo", "anio", "mes", "url", "imagen")) {
                order("anio", Order.DESCENDING)
                order("mes", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList<JsonObject>()
            .map { it.aRevista() }
}
