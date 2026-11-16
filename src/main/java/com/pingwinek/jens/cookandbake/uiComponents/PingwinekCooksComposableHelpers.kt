package com.pingwinek.jens.cookandbake.uiComponents

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.window.core.layout.WindowSizeClass.Companion.HEIGHT_DP_MEDIUM_LOWER_BOUND
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_EXPANDED_LOWER_BOUND
import androidx.window.core.layout.WindowSizeClass.Companion.WIDTH_DP_MEDIUM_LOWER_BOUND
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.theming.Spacing

// Defines extension property MaterialTheme.spacing
val MaterialTheme.spacing: Spacing
    get() = Spacing()

class PingwinekCooksComposableHelpers {

    data class OptionItem(
        val labelResourceId: Int,
        var icon: ImageVector,
        var onClick: () -> Unit
    )

    data class PingwinekCooksTabItem(
        val tabNameId: Int,
        val tabIcon: ImageVector,
        val content: @Composable () -> Unit
    )

    enum class DeviceLayout {
        SmartphonePortrait,
        SmartphoneLandscape,
        TabletPortrait,
        TabletLandscape,
        SuperSmall
    }

    enum class Navigation(val label: Int, val icon: ImageVector) {
        RECIPE(R.string.recipes, Icons.Outlined.RestaurantMenu),
        LOGIN(R.string.profile, Icons.Outlined.Person)
    }
}

fun WindowAdaptiveInfo.toDeviceLayout(): PingwinekCooksComposableHelpers.DeviceLayout {
    val sizeClass = windowSizeClass

    val widthAtLeastMedium = sizeClass.isWidthAtLeastBreakpoint(WIDTH_DP_MEDIUM_LOWER_BOUND)
    val widthExpanded = sizeClass.isWidthAtLeastBreakpoint(WIDTH_DP_EXPANDED_LOWER_BOUND)
    val heightCompact = !sizeClass.isHeightAtLeastBreakpoint(HEIGHT_DP_MEDIUM_LOWER_BOUND)

    return when {
        heightCompact && widthAtLeastMedium -> PingwinekCooksComposableHelpers.DeviceLayout.SmartphoneLandscape
        heightCompact -> PingwinekCooksComposableHelpers.DeviceLayout.SuperSmall            // schmal und niedrig
        !widthAtLeastMedium -> PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait
        !widthExpanded -> PingwinekCooksComposableHelpers.DeviceLayout.TabletPortrait
        else -> PingwinekCooksComposableHelpers.DeviceLayout.TabletLandscape
    }
}

@Composable
fun rememberDeviceLayout(): PingwinekCooksComposableHelpers.DeviceLayout
    = currentWindowAdaptiveInfoV2().toDeviceLayout()

