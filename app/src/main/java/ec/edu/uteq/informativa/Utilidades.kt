package ec.edu.uteq.informativa

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.bumptech.glide.Glide

/** Abre un enlace externo (navegador o app de YouTube) mediante un Intent implícito. */
fun Context.abrirEnlace(url: String) {
    if (url.isBlank()) return
    try {
        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(this, "No hay una aplicación para abrir el enlace", Toast.LENGTH_SHORT).show()
    }
}

/** Carga una imagen desde Internet con Glide. */
fun ImageView.cargar(url: String) {
    Glide.with(this)
        .load(url)
        .placeholder(R.drawable.placeholder)
        .error(R.drawable.placeholder)
        .into(this)
}

fun TextView.subrayar() {
    paintFlags = paintFlags or Paint.UNDERLINE_TEXT_FLAG
}

private val MESES = arrayOf(
    "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
    "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"
)

fun nombreMes(mes: Int): String = MESES.getOrElse(mes - 1) { mes.toString() }
