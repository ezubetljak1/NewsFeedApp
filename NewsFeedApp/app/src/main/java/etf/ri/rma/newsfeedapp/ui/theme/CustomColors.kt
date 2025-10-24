package etf.ri.rma.newsfeedapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.compositionLocalOf

val LocalCustomColors = compositionLocalOf<CustomColors> {
    LightCustomColors
}

data class CustomColors(
    val textTitle: Color,
    val textBody: Color,
    val details: Color,
    val cardColor: Color,
    val background: Color,
    val disabledContainer: Color,
    val enabledContainer: Color,
    val disabledContainerLabel: Color,
    val enabledContainerLabel: Color
)

private val LightCustomColors = CustomColors(
    textTitle = Color(0xFF023e8a),
    textBody = Color(0xFF3B3B3B),
    details = Color(0xFFA9A9A9),
    cardColor = Color(0XFFE4E5F1),
    background = Color(0XFFFAFAFA),
    disabledContainer = Color(0XFFE4E5F1),
    enabledContainer = Color(0xFFA4C8E1),
    disabledContainerLabel = Color(0xFF818589),
    enabledContainerLabel = Color.Black
)

val DarkCustomColors = CustomColors(
    textTitle = Color(0xFFFFFFFF),//(0xFF4A6E8D),
    textBody = Color(0xFFA4C8E1),
    details = Color(0xFF808080),
    cardColor = Color(0xFF1B3A57),
    background = Color(0xFF2C3E50),
    disabledContainer = Color(0xFF1B3A57),
    enabledContainer = Color(0xFF6dd7fd),
    disabledContainerLabel = Color(0xFF818589),
    enabledContainerLabel = Color.White
)

private val MaterialLightColorScheme = lightColorScheme(
    primary = Color(0xFF6200EE),
    onPrimary = Color.White,
    background = Color(0xFFFAFAFA),
    onBackground = Color.Black
)

private val MaterialDarkColorScheme = darkColorScheme(
    primary = Color(0xFFBB86FC),
    onPrimary = Color.Black,
    background = Color(0xFF2C3E50),
    onBackground = Color.White
)



@Composable
fun MyAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val materialColorScheme = if (darkTheme) MaterialDarkColorScheme else MaterialLightColorScheme
    val customColors = if (darkTheme) DarkCustomColors else LightCustomColors // Obezbeđujemo svoje prilagođene boje

    CompositionLocalProvider(LocalCustomColors provides customColors) {
        MaterialTheme(
            colorScheme = materialColorScheme,
            typography = MaterialTheme.typography,
            shapes = MaterialTheme.shapes,
            content = content
        )
    }
}
