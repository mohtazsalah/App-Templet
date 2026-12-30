package app.moataz.apptemplet.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class AppDimensions(
    val none: Dp = 0.dp,
    val xxs: Dp = 2.dp,
    val xs: Dp = 4.dp,
    val small: Dp = 8.dp,
    val medium: Dp = 16.dp,
    val large: Dp = 24.dp,
    val xl: Dp = 32.dp,
    val xxl: Dp = 48.dp,
    val huge: Dp = 64.dp,

    // Corner Radii
    val radiusSmall: Dp = 4.dp,
    val radiusMedium: Dp = 8.dp,
    val radiusLarge: Dp = 16.dp,
    val radiusXLarge: Dp = 24.dp,

    // UI Element Sizes
    val buttonHeight: Dp = 48.dp,
    val toolbarHeight: Dp = 56.dp,
    val iconSmall: Dp = 16.dp,
    val iconMedium: Dp = 24.dp,
    val iconLarge: Dp = 32.dp
)

val LocalAppDimensions = staticCompositionLocalOf { AppDimensions() }

val androidx.compose.material3.MaterialTheme.dimens: AppDimensions
    @Composable
    get() = LocalAppDimensions.current
