package dennis.kariuki.milk_collectors.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import dennis.kariuki.milk_collectors.R

val TwCenFont = FontFamily(
    Font(R.font.tw_cen_mt)  // Make sure the file name matches exactly
)

val AppTypography = Typography(
    bodyLarge = TextStyle(
        fontFamily = TwCenFont,
        fontSize = 16.sp
    ),
    titleLarge = TextStyle(
        fontFamily = TwCenFont,
        fontSize = 20.sp
    ),
    labelLarge = TextStyle(
        fontFamily = TwCenFont,
        fontSize = 14.sp
    )
    // Add more styles as needed
)
