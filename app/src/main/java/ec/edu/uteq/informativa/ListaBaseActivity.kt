package ec.edu.uteq.informativa

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.FrameLayout
import android.widget.ListAdapter
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

/**
 * Pantalla base: encabezado + ListView + pie.
 * Cada subclase indica su encabezado y cómo obtener el adaptador desde Supabase.
 */
abstract class ListaBaseActivity : AppCompatActivity() {

    protected abstract val layoutEncabezado: Int
    protected abstract suspend fun crearAdaptador(): ListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        val contenedor = findViewById<FrameLayout>(R.id.contenedorEncabezado)
        layoutInflater.inflate(layoutEncabezado, contenedor, true)

        val lista = findViewById<ListView>(R.id.listView)
        val progreso = findViewById<ProgressBar>(R.id.progreso)
        val mensaje = findViewById<TextView>(R.id.txtMensaje)

        lifecycleScope.launch {
            try {
                val adaptador = crearAdaptador()
                lista.adapter = adaptador
                if (adaptador.isEmpty) {
                    mensaje.text = getString(R.string.sin_datos)
                    mensaje.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                Log.e("UTEQ", "Error al consultar Supabase", e)
                mensaje.text = "Error al cargar los datos:\n${e.message}"
                mensaje.visibility = View.VISIBLE
            } finally {
                progreso.visibility = View.GONE
            }
        }
    }
}

class NoticiasActivity : ListaBaseActivity() {
    override val layoutEncabezado = R.layout.header_noticias
    override suspend fun crearAdaptador(): ListAdapter =
        NoticiasAdapter(this, Repositorio.obtenerNoticias())
}

class VideosActivity : ListaBaseActivity() {
    override val layoutEncabezado = R.layout.header_videos
    override suspend fun crearAdaptador(): ListAdapter =
        VideosAdapter(this, Repositorio.obtenerVideos())
}

class RevistasActivity : ListaBaseActivity() {
    override val layoutEncabezado = R.layout.header_revistas
    override suspend fun crearAdaptador(): ListAdapter =
        RevistasAdapter(this, Repositorio.obtenerRevistas())
}
