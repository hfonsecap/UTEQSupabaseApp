# UTEQ Informativo – Android + Supabase

Aplicación Android nativa (Kotlin) que consulta información institucional de la Universidad Técnica Estatal de Quevedo desde Supabase y la muestra en `ListView` con adaptadores personalizados.

## Pantallas
| Pantalla | Tabla | Orden | Registros |
|---|---|---|---|
| Noticias UTEQ | `noticias` | `fecha_publicacion` desc | 10 |
| Resúmenes semanales (YouTube) | `videos_youtube` | `fecha_publicacion` desc | 10 |
| Revista Mensual UTEQ | `revistas` | `anio` desc, `mes` desc | 10 |

## Tecnologías
- Kotlin, Android Studio (AGP 9)
- SDK de Supabase para Kotlin (`postgrest-kt`) + Ktor
- `ListView` con `ArrayAdapter` personalizado y patrón ViewHolder
- Glide para cargar imágenes desde Internet
- `Intent.ACTION_VIEW` para abrir noticias, videos y revistas

## Estructura
```
app/src/main/java/ec/edu/uteq/informativa/
├── SupabaseConfig.kt     # Cliente Supabase
├── Repositorio.kt        # Consultas (select, order, limit)
├── Modelos.kt            # Noticia, Video, Revista
├── Adaptadores.kt        # Adaptadores del ListView
├── ListaBaseActivity.kt  # Pantallas de lista
├── Utilidades.kt         # Glide, Intents, meses
└── MainActivity.kt       # Menú principal
```

## Configuración
1. Ejecutar en Supabase (SQL Editor) los scripts de `sql/`.
2. Colocar la URL y la clave pública del proyecto en `SupabaseConfig.kt`.
3. Ejecutar la app en un emulador o dispositivo con Internet (Android 11 / API 30 o superior).

## Capturas
| Inicio | Noticias | Videos | Revistas |
|---|---|---|---|
| ![](capturas/01_inicio.png) | ![](capturas/02_noticias.png) | ![](capturas/03_videos.png) | ![](capturas/04_revistas.png) |
