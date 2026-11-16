package com.pingwinek.jens.cookandbake.uiComponents.recipeActivity

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.models.Ingredient
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.DragAndDropList
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.ListPane
import com.pingwinek.jens.cookandbake.uiComponents.spacing

@Composable
fun ShowIngredients(
    header: @Composable () -> Unit = {},
    ingredients: List<Ingredient>,
    onIngredientsFunctionsMode: (Boolean) -> Unit,
    onHeaderVisible: (Boolean) -> Unit = {},
    onHeaderScrollOffsetChanged: (Int) -> Unit = {},
    onEditIngredient: (String) -> Unit,
    onAddIngredient: () -> Unit,
    onDeleteIngredient: (String) -> Unit,
    onChangeSort: (Map<Ingredient, Int>) -> Unit
) {
    var sortedIngredients by remember(ingredients) {
        mutableStateOf(ingredients.sortedBy { ingredient -> ingredient.sort })
    }

    var activeItem: Ingredient? by remember(ingredients) {
        mutableStateOf(null)
    }

    val onFirstVisibleIndexChanged: (Int) -> Unit = { index ->
        onHeaderVisible(index == 0)
    }

    val onChangeActiveItem: (Ingredient?) -> Unit = { ingredient ->
        if (activeItem == ingredient) {
            activeItem = null
            onIngredientsFunctionsMode(false)
        } else {
            onIngredientsFunctionsMode(ingredient != null)
            activeItem = ingredient
        }
    }

    Column(
        modifier = Modifier
            .padding(top = 4.dp)
    ) {

        DragAndDropList(
            spacing = MaterialTheme.spacing.spacerSmall,
            listContent = sortedIngredients,
            key = { ingredient -> ingredient.id },
            sort = { ingredient -> ingredient.sort },
            activeItem = ingredients.find { it == activeItem },
            onFirstVisibleIndexChanged = onFirstVisibleIndexChanged,
            onFirstVisibleScrollOffsetChanged = onHeaderScrollOffsetChanged,
            onChangeActiveItem = onChangeActiveItem,
            onChangeSort = onChangeSort,
            header = header,
            footer = {
                Column {
                    AddIngredientPane(
                        onClick = onAddIngredient
                    )
                }
            },
        ) { ingredient, active, onChangeActive, onDrag, onDragStopped ->

            val color = if (ingredient.isGroupHeader) Color.Unspecified else MaterialTheme.colorScheme.surfaceContainerHigh
            val paddingValues = PaddingValues(
                start = MaterialTheme.spacing.standardPadding,
                top = if (ingredient.isGroupHeader) MaterialTheme.spacing.standardPadding * 2 else MaterialTheme.spacing.standardPadding,
                end = MaterialTheme.spacing.standardPadding,
                bottom = if (ingredient.isGroupHeader) 0.dp else MaterialTheme.spacing.standardPadding
            )

            ListPane(
                modifier = Modifier
                    .clickable { onChangeActive() },
                color = color,
                contentColor = MaterialTheme.colorScheme.onBackground,
                paddingValues = paddingValues
            ) {
                IngredientPane(
                    showButtons = active,
                    onEditIngredient = onEditIngredient,
                    onDeleteIngredient = onDeleteIngredient,
                    onDrag = onDrag,
                    onDragStopped = onDragStopped,
                    ingredient = ingredient
                )
            }
        }
    }
}

@Composable
fun AddIngredientPane(
    onClick: () -> Unit
) {
    ListPane(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = DividerDefaults.Thickness,
                color = DividerDefaults.color,
                shape = ShapeDefaults.Small
            )
            .clickable { onClick() },
        color = Color.Transparent,
        paddingValues = PaddingValues(MaterialTheme.spacing.standardPadding)
    ) {
        val text = stringResource(R.string.add_ingredient)

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = text,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text)
        }
    }
}
