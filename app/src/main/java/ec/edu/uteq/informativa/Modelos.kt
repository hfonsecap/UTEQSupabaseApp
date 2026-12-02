package ec.edu.uteq.informativa

import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.intOrNull

data class Noticia(
    val titulo: String,
    val categoria: String,
    val colorCategoria: String?,
    val fecha: String,
    val url: String,
    val imagen: String
)

data class Video(
    val titulo: String,
    val fecha: String,
    val url: String,
    val imagen: String
)

data class Revista(
    val titulo: String,
    val anio: Int,
    val mes: Int,
    val url: String,
    val imagen: String
)

// ---- Lectura segura de campos del JSON devuelto por Supabase ----
private fun JsonObject.texto(campo: String): String =
    (this[campo] as? JsonPrimitive)?.contentOrNull?.trim() ?: ""

private fun JsonObject.entero(campo: String): Int =
    (this[campo] as? JsonPrimitive)?.intOrNull ?: 0

private fun JsonObject.objeto(campo: String): JsonObject? = this[campo] as? JsonObject

fun JsonObject.aNoticia(): Noticia {
    // El color de la categoría viene en datos_api.objCategoriaNotc.gtColorIdentf
    val color = objeto("datos_api")?.objeto("objCategoriaNotc")?.texto("gtColorIdentf")
    return Noticia(
        titulo = texto("titulo"),
        categoria = texto("categoria"),
        colorCategoria = color?.takeIf { it.isNotEmpty() },
        fecha = texto("fecha_publicacion"),
        url = texto("url"),
        imagen = texto("imagen")
    )
}

fun JsonObject.aVideo() = Video(
    titulo = texto("titulo"),
    fecha = texto("fecha_publicacion"),
    url = texto("url"),
    imagen = texto("imagen")
)

fun JsonObject.aRevista() = Revista(
    titulo = texto("titulo"),
    anio = entero("anio"),
    mes = entero("mes"),
    url = texto("url"),
    imagen = texto("imagen")
)
