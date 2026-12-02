package ec.edu.uteq.informativa

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat

/* ===================== Noticias ===================== */
class NoticiasAdapter(context: Context, datos: List<Noticia>) :
    ArrayAdapter<Noticia>(context, 0, datos) {

    private class Holder(v: View) {
        val categoria: TextView = v.findViewById(R.id.txtCategoria)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_noticia, parent, false)
            .also { it.tag = Holder(it) }
        val h = vista.tag as Holder
        val n = getItem(position)!!

        h.categoria.text = n.categoria
        h.categoria.setTextColor(
            runCatching { Color.parseColor(n.colorCategoria) }
                .getOrDefault(ContextCompat.getColor(context, R.color.uteq_verde_claro))
        )
        h.titulo.text = n.titulo
        h.portada.cargar(n.imagen)
        h.fecha.text = "Publicada el: ${n.fecha}"
        h.enlace.text = n.url
        h.enlace.subrayar()
        h.enlace.setOnClickListener { context.abrirEnlace(n.url) }
        return vista
    }
}

/* ===================== Videos YouTube ===================== */
class VideosAdapter(context: Context, datos: List<Video>) :
    ArrayAdapter<Video>(context, 0, datos) {

    private class Holder(v: View) {
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_video, parent, false)
            .also { it.tag = Holder(it) }
        val h = vista.tag as Holder
        val v = getItem(position)!!

        h.titulo.text = v.titulo
        h.portada.cargar(v.imagen)
        h.fecha.text = "Publicado el: ${v.fecha}"
        h.enlace.text = v.url
        h.enlace.subrayar()
        // Tanto el enlace como la portada abren el video
        h.enlace.setOnClickListener { context.abrirEnlace(v.url) }
        h.portada.setOnClickListener { context.abrirEnlace(v.url) }
        return vista
    }
}

/* ===================== Revistas ===================== */
class RevistasAdapter(context: Context, datos: List<Revista>) :
    ArrayAdapter<Revista>(context, 0, datos) {

    private class Holder(v: View) {
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val anio: TextView = v.findViewById(R.id.txtAnio)
        val mes: TextView = v.findViewById(R.id.txtMes)
        val btnEnlace: LinearLayout = v.findViewById(R.id.btnEnlace)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_revista, parent, false)
            .also { it.tag = Holder(it) }
        val h = vista.tag as Holder
        val r = getItem(position)!!

        h.portada.cargar(r.imagen)
        h.titulo.text = r.titulo
        h.anio.text = "Año: ${r.anio}"
        h.mes.text = "Mes: ${nombreMes(r.mes)}"
        h.enlace.subrayar()
        h.btnEnlace.setOnClickListener { context.abrirEnlace(r.url) }
        return vista
    }
}
