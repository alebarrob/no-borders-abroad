package barrera.alejandro.nobordersabroad.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf

data class Opacity(
    val default: Float = 1f,
    val disabled: Float = 0.38f
)

val LocalOpacity = staticCompositionLocalOf { Opacity() }