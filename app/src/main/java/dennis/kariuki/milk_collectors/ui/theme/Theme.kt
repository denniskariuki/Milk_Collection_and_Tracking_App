package dennis.kariuki.milk_collectors.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    // Customize colors if needed
)

@Composable
fun MilkCollectionTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,  // ← Apply your custom font
        content = content
    )
}
