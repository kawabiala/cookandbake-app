package com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks

import android.app.Activity
import android.content.ContextWrapper
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRailItemColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.uiComponents.PingwinekCooksComposableHelpers
import com.pingwinek.jens.cookandbake.uiComponents.spacing
import java.util.LinkedList

@Composable
fun PingwinekCooksScaffold(
    title: @Composable () -> Unit = {},
    deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout,
    showDropDown: Boolean = false,
    dropDownOptions: List<PingwinekCooksComposableHelpers.OptionItem> = LinkedList(),
    optionItemLeft: PingwinekCooksComposableHelpers.OptionItem? = null,
    optionItemMid: PingwinekCooksComposableHelpers.OptionItem? = null,
    optionItemRight: PingwinekCooksComposableHelpers.OptionItem? = null,
    selectedNavigationBarItem: Int = 0,
    navigationBarVisible: Boolean = true,
    navigationBarEnabled: Boolean = false,
    navigationBarItems: List<PingwinekCooksComposableHelpers.OptionItem> = LinkedList(),
    onSelectedNavigationItemChange: (Int) -> Unit = {},
    showFab: Boolean = false,
    fabIcon: ImageVector? = null,
    fabIconLabel: String = "",
    fabContainerColor: Color = FloatingActionButtonDefaults.containerColor,
    fabIconColor: Color = IconButtonDefaults.iconButtonColors().contentColor,
    fabContainerSecondaryColor: Color = FloatingActionButtonDefaults.containerColor,
    fabIconSecondaryColor: Color = IconButtonDefaults.iconButtonColors().contentColor,
    fabMenuItems: List<PingwinekCooksComposableHelpers.OptionItem> = listOf(),
    onFabClicked: () -> Unit = {},
    snackbarMessage: String? = null,
    onHasShownSnackbar: () -> Unit = {},
    scaffoldContent: @Composable (PaddingValues) -> Unit = {}
) {
    val view = LocalView.current
    val context = LocalContext.current

    DisposableEffect(deviceLayout) {
        var currentContext = context
        while (currentContext is ContextWrapper) {
            if (currentContext is Activity) break
            currentContext = currentContext.baseContext
        }
        val window = (currentContext as? Activity)?.window

        if (window != null && deviceLayout == PingwinekCooksComposableHelpers.DeviceLayout.SmartphoneLandscape) {
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.hide(WindowInsetsCompat.Type.statusBars())
            insetsController.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

            onDispose {
                insetsController.show(WindowInsetsCompat.Type.statusBars())
            }
        } else {
            onDispose {}
        }
    }

    val bottomPadding = if (navigationBarVisible) {
        PaddingValues()
    } else {
        WindowInsets.navigationBars.only(WindowInsetsSides.Bottom).asPaddingValues()
    }

    val topAppBarColors = TopAppBarDefaults.topAppBarColors(
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    )

    /**
     * redefining selectedIconColor and selectedIndicatorColor
     * all other colors are default
     */
    val navigationBarItemColors = NavigationBarItemColors(
        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
        selectedTextColor = NavigationBarItemDefaults.colors().selectedTextColor,
        selectedIndicatorColor = MaterialTheme.colorScheme.primaryContainer,
        unselectedIconColor = NavigationBarItemDefaults.colors().unselectedIconColor,
        unselectedTextColor = NavigationBarItemDefaults.colors().unselectedTextColor,
        disabledIconColor = NavigationBarItemDefaults.colors().disabledIconColor,
        disabledTextColor = NavigationBarItemDefaults.colors().disabledTextColor
    )

    val navigationRailItemColors = NavigationRailItemColors(
        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
        selectedTextColor = NavigationBarItemDefaults.colors().selectedTextColor,
        selectedIndicatorColor = MaterialTheme.colorScheme.primaryContainer,
        unselectedIconColor = NavigationBarItemDefaults.colors().unselectedIconColor,
        unselectedTextColor = NavigationBarItemDefaults.colors().unselectedTextColor,
        disabledIconColor = NavigationBarItemDefaults.colors().disabledIconColor,
        disabledTextColor = NavigationBarItemDefaults.colors().disabledTextColor
    )

    val navigationSuiteItemColors = NavigationSuiteDefaults.itemColors(
        navigationBarItemColors,
        navigationRailItemColors
    )

    val navigationSuiteColors = NavigationSuiteDefaults.colors(
        navigationBarContainerColor = MaterialTheme.colorScheme.surfaceContainer,
        navigationRailContainerColor = MaterialTheme.colorScheme.surfaceContainer
    )

    val layoutType = with(currentWindowAdaptiveInfoV2()) {
        if (!navigationBarVisible) {
            NavigationSuiteType.None
        } else if (deviceLayout == PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait) {
            NavigationSuiteType.NavigationBar
        } else {
            NavigationSuiteType.NavigationRail
        }
    }

    NavigationSuiteScaffold(
        layoutType = layoutType,
        navigationSuiteColors = navigationSuiteColors,
        navigationSuiteItems = {
            if (navigationBarVisible) {
                navigationBarItems.forEachIndexed { index, menuItem ->
                    val isRail = layoutType == NavigationSuiteType.NavigationRail
                    val itemModifier = if (isRail && index == 0) {
                        Modifier.padding(top = 16.dp)
                    } else {
                        Modifier
                    }

                    item(
                        selected = selectedNavigationBarItem == index && navigationBarEnabled,
                        onClick = {
                            onSelectedNavigationItemChange(index)
                            menuItem.onClick()
                        },
                        icon = {
                            if (isRail) {
                                Row(
                                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = menuItem.icon,
                                        contentDescription = stringResource(menuItem.labelResourceId)
                                    )
                                    Text(
                                        text = stringResource(menuItem.labelResourceId)
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = menuItem.icon,
                                    contentDescription = stringResource(menuItem.labelResourceId)
                                )
                            }
                        },
                        label = if (isRail) null else {
                            {
                                Text(
                                    text = stringResource(menuItem.labelResourceId)
                                )
                            }
                        },
                        modifier = itemModifier,
                        enabled = navigationBarEnabled,
                        colors = navigationSuiteItemColors
                    )
                }
            }
        }
    ) {

        Scaffold(
            modifier = Modifier
                .padding(bottomPadding),
            contentWindowInsets =
                WindowInsets.displayCutout.only(WindowInsetsSides.Horizontal)
                    .add(WindowInsets(
                MaterialTheme.spacing.mainWindowPadding.value.toInt(),
                MaterialTheme.spacing.mainWindowPadding.value.toInt(),
                MaterialTheme.spacing.mainWindowPadding.value.toInt(),
                MaterialTheme.spacing.mainWindowPadding.value.toInt(),
            )),
            snackbarHost = {
                Snackbar(
                    snackbarMessage = snackbarMessage,
                    onHasShown = onHasShownSnackbar
                )
            },
            topBar = {
                PingwinekCooksTopAppBar(
                    title = title,
                    showDropDown = showDropDown,
                    dropDownOptions = dropDownOptions,
                    optionItemLeft = optionItemLeft,
                    optionItemMid = optionItemMid,
                    optionItemRight = optionItemRight,
                    topBarColors = topAppBarColors,
                )
            },
            floatingActionButton = {
                if (showFab && fabIcon != null) {
                    FloatingActionButtonMenu(
                        visible = fabMenuItems.isNotEmpty(),
                        fabContainerColor = fabContainerColor,
                        fabIconColor = fabIconColor,
                        fabIconLabel = fabIconLabel,
                        fabIcon = fabIcon,
                        fabContainerSecondaryColor = fabContainerSecondaryColor,
                        fabIconSecondaryColor = fabIconSecondaryColor,
                        fabMenuItems = fabMenuItems,
                        onFabClicked = onFabClicked
                    )
                }
            }
        ) { paddingValues ->
            scaffoldContent(paddingValues)
        }
    }
}

@Composable
fun PingwinekCooksScaffold(
    title: String,
    deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout,
    showDropDown: Boolean = false,
    dropDownOptions: List<PingwinekCooksComposableHelpers.OptionItem> = LinkedList(),
    optionItemLeft: PingwinekCooksComposableHelpers.OptionItem? = null,
    optionItemMid: PingwinekCooksComposableHelpers.OptionItem? = null,
    optionItemRight: PingwinekCooksComposableHelpers.OptionItem? = null,
    selectedNavigationBarItem: Int = 0,
    navigationBarVisible: Boolean = true,
    navigationBarEnabled: Boolean = false,
    navigationBarItems: List<PingwinekCooksComposableHelpers.OptionItem> = LinkedList(),
    onSelectedNavigationItemChange: (Int) -> Unit = {},
    showFab: Boolean = false,
    fabIcon: ImageVector? = null,
    fabIconLabel: String = "",
    fabContainerColor: Color = FloatingActionButtonDefaults.containerColor,
    fabIconColor: Color = IconButtonDefaults.iconButtonColors().contentColor,
    fabContainerSecondaryColor: Color = FloatingActionButtonDefaults.containerColor,
    fabIconSecondaryColor: Color = IconButtonDefaults.iconButtonColors().contentColor,
    fabMenuItems: List<PingwinekCooksComposableHelpers.OptionItem> = listOf(),
    onFabClicked: () -> Unit = {},
    snackbarMessage: String? = null,
    onHasShownSnackbar: () -> Unit = {},
    scaffoldContent: @Composable (PaddingValues) -> Unit = {}
) = PingwinekCooksScaffold(
    title = { Text(title) },
    deviceLayout = deviceLayout,
    showDropDown = showDropDown,
    dropDownOptions = dropDownOptions,
    optionItemLeft = optionItemLeft,
    optionItemMid = optionItemMid,
    optionItemRight = optionItemRight,
    selectedNavigationBarItem = selectedNavigationBarItem,
    navigationBarVisible = navigationBarVisible,
    navigationBarEnabled = navigationBarEnabled,
    navigationBarItems = navigationBarItems,
    onSelectedNavigationItemChange = onSelectedNavigationItemChange,
    showFab = showFab,
    fabIcon = fabIcon,
    fabIconLabel = fabIconLabel,
    fabContainerColor = fabContainerColor,
    fabIconColor = fabIconColor,
    fabContainerSecondaryColor = fabContainerSecondaryColor,
    fabIconSecondaryColor = fabIconSecondaryColor,
    fabMenuItems = fabMenuItems,
    onFabClicked = onFabClicked,
    snackbarMessage = snackbarMessage,
    onHasShownSnackbar = onHasShownSnackbar,
    scaffoldContent = scaffoldContent
)

@Composable
fun FloatingActionButtonMenu(
    visible: Boolean = false,
    fabContainerColor: Color,
    fabIconColor: Color,
    fabIcon: ImageVector,
    fabIconLabel: String,
    fabContainerSecondaryColor: Color,
    fabIconSecondaryColor: Color,
    fabMenuItems: List<PingwinekCooksComposableHelpers.OptionItem>,
    onFabClicked: () -> Unit
) {
    var expanded by remember(visible) { mutableStateOf(false) }

    val fabIcon by remember(expanded) {
        derivedStateOf{ if (!expanded) fabIcon else Icons.Filled.Close }
    }

    val localFabIconColor by remember(expanded) {
        derivedStateOf{ if (expanded) fabIconSecondaryColor else fabIconColor }
    }

    val localFabContainerColor by remember(expanded) {
        derivedStateOf{ if (expanded) fabContainerSecondaryColor else fabContainerColor }
    }

    val onFabClicked: () -> Unit = {
        expanded = (visible && !expanded)
        onFabClicked()
    }

    Column(
        horizontalAlignment = androidx.compose.ui.Alignment.End,
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.spacerSmall)
    ) {

        AnimatedVisibility(
            visible = expanded
        ) {
            Column(
                horizontalAlignment = androidx.compose.ui.Alignment.End,
                verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.spacerSmall)
            ) {
                fabMenuItems.forEach { menuItem ->
                    Button(
                        colors = ButtonDefaults.buttonColors(
                            containerColor = fabContainerColor,
                            contentColor = fabIconColor
                        ),
                        onClick = {
                            menuItem.onClick()
                            expanded = !expanded
                        }
                    ) {
                        Row(
                            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.spacerSmall)
                        ) {
                            Icon(
                                imageVector = menuItem.icon,
                                contentDescription = stringResource(menuItem.labelResourceId),
                            )
                            Text(
                                text = stringResource(menuItem.labelResourceId),
                            )
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            containerColor = localFabContainerColor,
            contentColor = localFabIconColor,
            onClick = onFabClicked
        ) {
            Icon(imageVector = fabIcon, contentDescription = fabIconLabel)
        }
    }
}

@Preview(
    name = "Portrait Navigation Bar",
    device = "id:pixel_9",
    showBackground = true
)
@Composable
fun PreviewPingwinekCooksScaffoldPortrait() {
    val navItems = listOf(
        PingwinekCooksComposableHelpers.OptionItem(
            labelResourceId = R.string.recipes,
            icon = Icons.Outlined.RestaurantMenu,
            onClick = {}
        ),
        PingwinekCooksComposableHelpers.OptionItem(
            labelResourceId = R.string.profile,
            icon = Icons.Outlined.Person,
            onClick = {}
        )
    )

    PingwinekCooksAppTheme {
        PingwinekCooksScaffold(
            title = "Cook & Bake",
            deviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait,
            navigationBarVisible = true,
            navigationBarEnabled = true,
            navigationBarItems = navItems,
            selectedNavigationBarItem = 0
        ) { paddingValues ->
            Text(
                text = "Scaffold Content Area (Portrait)",
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}

@Preview(
    name = "Landscape Navigation Rail",
    device = "spec:parent=pixel_9,orientation=landscape",
    showBackground = true
)
@Composable
fun PreviewPingwinekCooksScaffoldLandscape() {
    val navItems = listOf(
        PingwinekCooksComposableHelpers.OptionItem(
            labelResourceId = R.string.recipes,
            icon = Icons.Outlined.RestaurantMenu,
            onClick = {}
        ),
        PingwinekCooksComposableHelpers.OptionItem(
            labelResourceId = R.string.profile,
            icon = Icons.Outlined.Person,
            onClick = {}
        )
    )

    PingwinekCooksAppTheme {
        PingwinekCooksScaffold(
            title = "Cook & Bake",
            deviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphoneLandscape,
            navigationBarVisible = true,
            navigationBarEnabled = true,
            navigationBarItems = navItems,
            selectedNavigationBarItem = 0
        ) { paddingValues ->
            Text(
                text = "Scaffold Content Area (Landscape Rail)",
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}
