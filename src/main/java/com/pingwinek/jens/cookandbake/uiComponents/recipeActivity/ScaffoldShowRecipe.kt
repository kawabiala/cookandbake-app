package com.pingwinek.jens.cookandbake.uiComponents.recipeActivity

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.models.ImageInfo
import com.pingwinek.jens.cookandbake.models.Ingredient
import com.pingwinek.jens.cookandbake.models.Tag
import com.pingwinek.jens.cookandbake.uiComponents.PingwinekCooksComposableHelpers
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.PingwinekCooksTabElement
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.SpacerSmall
import kotlinx.coroutines.flow.distinctUntilChanged

@Composable
fun ScaffoldShowRecipe(
    paddingValues: PaddingValues,
    tabMode: TabMode,
    deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout,
    recipeTitle: String,
    recipeDescription: String,
    recipeInstruction: String,
    recipeHasAttachment: Boolean,
    attachedTags: List<Tag>,
    ingredients: List<Ingredient>,
    imageGalleryInfos: List<ImageInfo>,
    isLoadingAttachment: Boolean,
    onTitleInTopBarChanged: (Boolean) -> Unit,
    onIngredientFunctionsMode: (Boolean) -> Unit,
    onAddIngredient: () -> Unit,
    onDeleteIngredient: (String) -> Unit,
    onAttachmentClicked: () -> Unit,
    onChangeSortIngredient: (Map<Ingredient, Int>) -> Unit,
    onEditIngredient: (String) -> Unit,
    onImageSelected: (String) -> Unit,
    onAddImage: (Boolean) -> Unit,
    onTabModeChange: (TabMode) -> Unit,
) {

    val sortedTags by remember(attachedTags) {
        derivedStateOf { attachedTags.sortedBy { it.sort }.map { it.label } }
    }

    val tabItemIngredients = PingwinekCooksComposableHelpers.PingwinekCooksTabItem(
        tabNameId = R.string.ingredients,
        tabIcon = Icons.AutoMirrored.Filled.ReceiptLong,
        content = {
            ShowIngredients(
                ingredients = ingredients,
                onIngredientsFunctionsMode = onIngredientFunctionsMode,
                onEditIngredient = onEditIngredient,
                onAddIngredient = onAddIngredient,
                onDeleteIngredient = onDeleteIngredient,
                onChangeSort = onChangeSortIngredient
            )
        }
    )

    val tabItemInstruction = PingwinekCooksComposableHelpers.PingwinekCooksTabItem(
        tabNameId = R.string.instruction,
        tabIcon = Icons.Filled.Receipt,
        content = {
            ShowInstruction(
                paddingValues = paddingValues,
                instruction = recipeInstruction,
            )
        }
    )

    val tabItemGallery = PingwinekCooksComposableHelpers.PingwinekCooksTabItem(
        tabNameId = R.string.gallery,
        tabIcon = Icons.Filled.Image,
        content = {
            ShowImageGallery(
                images = imageGalleryInfos,
                deviceLayout = deviceLayout,
                onSelect = onImageSelected,
                onAddImage = onAddImage
            )
        }
    )

    val tabItemsForSmartphonePortrait = remember(ingredients, recipeInstruction, imageGalleryInfos) {
        listOf(
            tabItemIngredients,
            tabItemInstruction,
            tabItemGallery
        )
    }

    val tabItemsForSmartphoneLandscape = remember(recipeInstruction, imageGalleryInfos) {
        listOf(
            tabItemInstruction,
            tabItemGallery
        )
    }

    val tabModesForSmartphonePortrait = remember {
        listOf(
            TabMode.INGREDIENTS,
            TabMode.INSTRUCTION,
            TabMode.IMAGE
        )
    }

    val tabModesForSmartphoneLandscape = remember {
        listOf(
            TabMode.INSTRUCTION,
            TabMode.IMAGE
        )
    }

    val paddingLeft by remember(paddingValues) {
        derivedStateOf {
            paddingValues.calculateStartPadding(LayoutDirection.Ltr)
        }
    }

    val paddingRight by remember(paddingValues) {
        derivedStateOf {
            paddingValues.calculateEndPadding(LayoutDirection.Ltr)
        }
    }

    if (deviceLayout == PingwinekCooksComposableHelpers.DeviceLayout.SmartphoneLandscape) {
        val selectedTabPosition = tabModesForSmartphoneLandscape.indexOf(tabMode).let { index ->
            if (index >= 0) index else 0
        }
        SmartphoneLandscapeLayout(
            paddingValues = paddingValues,
            paddingLeft = paddingLeft,
            paddingRight = paddingRight,
            recipeTitle = recipeTitle,
            recipeDescription = recipeDescription,
            sortedTags = sortedTags,
            recipeHasAttachment = recipeHasAttachment,
            isLoadingAttachment = isLoadingAttachment,
            onTitleInTopBarChanged = onTitleInTopBarChanged,
            onAttachmentClicked = onAttachmentClicked,
            ingredients = ingredients,
            onIngredientFunctionsMode = onIngredientFunctionsMode,
            onEditIngredient = onEditIngredient,
            onAddIngredient = onAddIngredient,
            onDeleteIngredient = onDeleteIngredient,
            onChangeSortIngredient = onChangeSortIngredient,
            tabItems = tabItemsForSmartphoneLandscape,
            selectedTabPosition = selectedTabPosition,
            onTabPositionChange = { position ->
                onTabModeChange(tabModesForSmartphoneLandscape[position])
            }
        )
    } else {
        // all other layouts use the SmartphonePortraitLayout
        val selectedTabPosition = tabModesForSmartphonePortrait.indexOf(tabMode).let { index ->
            if (index >= 0) index else 0
        }
        SmartphonePortraitLayout(
            paddingValues = paddingValues,
            paddingLeft = paddingLeft,
            paddingRight = paddingRight,
            recipeTitle = recipeTitle,
            recipeDescription = recipeDescription,
            sortedTags = sortedTags,
            recipeHasAttachment = recipeHasAttachment,
            isLoadingAttachment = isLoadingAttachment,
            onAttachmentClicked = onAttachmentClicked,
            tabItems = tabItemsForSmartphonePortrait,
            selectedTabPosition = selectedTabPosition,
            onTabPositionChange = { position ->
                onTabModeChange(tabModesForSmartphonePortrait[position])
            }
        )
    }
}

@Composable
fun SmartphonePortraitLayout(
    paddingValues: PaddingValues,
    paddingLeft: Dp,
    paddingRight: Dp,
    recipeTitle: String,
    recipeDescription: String,
    sortedTags: List<String>,
    recipeHasAttachment: Boolean,
    isLoadingAttachment: Boolean,
    onAttachmentClicked: () -> Unit,
    tabItems: List<PingwinekCooksComposableHelpers.PingwinekCooksTabItem>,
    selectedTabPosition: Int,
    onTabPositionChange: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(
                top = paddingValues.calculateTopPadding()
            )
    ) {
        SpacerSmall()

        Row(
            modifier = Modifier
                .padding(
                    start = paddingValues.calculateStartPadding(LayoutDirection.Ltr),
                    end = paddingValues.calculateEndPadding(LayoutDirection.Ltr)
                )
        ) {
            ShowRecipe(
                recipeTitle = recipeTitle,
                recipeDescription = recipeDescription,
                labels = sortedTags,
                hasAttachment = recipeHasAttachment,
                isAttachmentLoading = isLoadingAttachment,
                onAttachmentClicked = onAttachmentClicked,
            )
        }

        SpacerSmall()

        PingwinekCooksTabElement(
            backgroundColor = MaterialTheme.colorScheme.surfaceContainer,
            paddingLeft = paddingLeft,
            paddingRight = paddingRight,
            selectedItem = selectedTabPosition,
            onSelectedItemChange = onTabPositionChange,
            tabItems = tabItems
        )
    }
}

@Composable
fun SmartphoneLandscapeLayout(
    paddingValues: PaddingValues,
    paddingLeft: Dp,
    paddingRight: Dp,
    recipeTitle: String,
    recipeDescription: String,
    sortedTags: List<String>,
    recipeHasAttachment: Boolean,
    isLoadingAttachment: Boolean,
    onTitleInTopBarChanged: (Boolean) -> Unit,
    onAttachmentClicked: () -> Unit,
    ingredients: List<Ingredient>,
    onIngredientFunctionsMode: (Boolean) -> Unit,
    onEditIngredient: (String) -> Unit,
    onAddIngredient: () -> Unit,
    onDeleteIngredient: (String) -> Unit,
    onChangeSortIngredient: (Map<Ingredient, Int>) -> Unit,
    tabItems: List<PingwinekCooksComposableHelpers.PingwinekCooksTabItem>,
    selectedTabPosition: Int,
    onTabPositionChange: (Int) -> Unit
) {
    var headerVisible by remember { mutableStateOf(true) }
    var headerScrollOffset by remember { mutableIntStateOf(0) }
    var titleHeight by remember { mutableIntStateOf(Int.MAX_VALUE) }

    val titleInTopBar by remember {
        derivedStateOf {
            !headerVisible ||
                    headerScrollOffset > titleHeight
        }
    }

    val onTitleInTopBarCallback by rememberUpdatedState(onTitleInTopBarChanged)

    LaunchedEffect(titleInTopBar) {
        snapshotFlow { titleInTopBar }
            .distinctUntilChanged()
            .collect { inTopBar ->
                onTitleInTopBarCallback(inTopBar)
            }
    }

    val onHeaderVisible: (Boolean) -> Unit = { visible ->
        headerVisible = visible
    }

    val onHeaderScrollOffsetChanged: (Int) -> Unit = { offset ->
        headerScrollOffset = offset
    }

    val onTitleHeightChanged: (Int) -> Unit = { height ->
        titleHeight = height
    }

    Column {
        Row(
            modifier = Modifier
                .padding(
                    top = paddingValues.calculateTopPadding()
                )
        ) {
            Column(
                modifier = Modifier
                    .weight(4f)
                    .padding(
                        start = paddingValues.calculateStartPadding(LayoutDirection.Ltr),
                        end = paddingValues.calculateEndPadding(LayoutDirection.Ltr)
                    )
            ) {
                ShowIngredients(
                    header = {
                        ShowRecipe(
                            recipeTitle = recipeTitle,
                            recipeDescription = recipeDescription,
                            labels = sortedTags,
                            hasAttachment = recipeHasAttachment,
                            isAttachmentLoading = isLoadingAttachment,
                            onTitleHeightChanged = onTitleHeightChanged,
                            onAttachmentClicked = onAttachmentClicked,
                        )

                        SpacerSmall()
                    },
                    ingredients = ingredients,
                    onIngredientsFunctionsMode = onIngredientFunctionsMode,
                    onHeaderVisible = onHeaderVisible,
                    onHeaderScrollOffsetChanged = onHeaderScrollOffsetChanged,
                    onEditIngredient = onEditIngredient,
                    onAddIngredient = onAddIngredient,
                    onDeleteIngredient = onDeleteIngredient,
                    onChangeSort = onChangeSortIngredient
                )

            }

            Column(
                modifier = Modifier
                    .weight(6f)
            ) {
                PingwinekCooksTabElement(
                    backgroundColor = MaterialTheme.colorScheme.surfaceContainer,
                    paddingLeft = paddingLeft,
                    paddingRight = paddingRight,
                    selectedItem = selectedTabPosition,
                    onSelectedItemChange = onTabPositionChange,
                    tabItems = tabItems
                )
            }
        }
    }
}