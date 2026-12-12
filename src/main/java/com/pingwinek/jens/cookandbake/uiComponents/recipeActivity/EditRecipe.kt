package com.pingwinek.jens.cookandbake.uiComponents.recipeActivity

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.uiComponents.PingwinekCooksComposableHelpers
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.EditPane
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.PingwinekCooksAppTheme
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.SpacerSmall
import com.pingwinek.jens.cookandbake.uiComponents.spacing

@Composable
fun EditRecipe(
    paddingValues: PaddingValues,
    deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait,
    recipeTitle: String,
    recipeDescription: String,
    instruction: String = "",
    onCancel: () -> Unit,
    onSave: (String, String, String) -> Unit
) {
    var recipeTitleTmp by remember {
        mutableStateOf(recipeTitle)
    }

    var recipeDescriptionTmp by remember {
        mutableStateOf(recipeDescription)
    }

    var instructionTemp by remember {
        mutableStateOf(instruction)
    }

    val isSaveEnabled by remember {
        derivedStateOf {
            recipeTitleTmp.isNotEmpty()
        }
    }

    val onSave: () -> Unit = {
        if (recipeTitleTmp.isNotEmpty()) {
            onSave(recipeTitleTmp, recipeDescriptionTmp, instructionTemp)
        }
    }

    EditPane(
        paddingValues = paddingValues,
        isSaveEnabled = isSaveEnabled,
        onCancel = onCancel,
        onSave = onSave
    ) {
        if (deviceLayout == PingwinekCooksComposableHelpers.DeviceLayout.SmartphoneLandscape ||
            deviceLayout == PingwinekCooksComposableHelpers.DeviceLayout.TabletLandscape) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.spacerSmall)
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    TextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = recipeTitleTmp,
                        label = {
                            Text(stringResource(R.string.recipe_title))
                        },
                        onValueChange = { changedString ->
                            recipeTitleTmp = changedString
                        }
                    )

                    SpacerSmall()

                    TextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = recipeDescriptionTmp,
                        label = {
                            Text(stringResource(R.string.recipe_description))
                        },
                        onValueChange = { changedString ->
                            recipeDescriptionTmp = changedString
                        }
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    TextField(
                        modifier = Modifier
                            .fillMaxWidth()
                            .imePadding(),
                        value = instructionTemp,
                        label = {
                            Text(stringResource(R.string.instruction))
                        },
                        minLines = 4,
                        onValueChange = { changedString ->
                            instructionTemp = changedString
                        }
                    )
                }
            }
        } else {
            Column {
                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = recipeTitleTmp,
                    label = {
                        Text(stringResource(R.string.recipe_title))
                    },
                    onValueChange = { changedString ->
                        recipeTitleTmp = changedString
                    }
                )

                SpacerSmall()

                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = recipeDescriptionTmp,
                    label = {
                        Text(stringResource(R.string.recipe_description))
                    },
                    onValueChange = { changedString ->
                        recipeDescriptionTmp = changedString
                    }
                )

                SpacerSmall()

                TextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .imePadding(),
                    value = instructionTemp,
                    label = {
                        Text(stringResource(R.string.instruction))
                    },
                    minLines = 4,
                    onValueChange = { changedString ->
                        instructionTemp = changedString
                    }
                )
            }
        }
    }
}

@Preview(
    name = "Portrait",
    device = "id:pixel_9",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewEditRecipe(@PreviewParameter(PPEditRecipe::class) parameters: Parameters4PreviewEditRecipe) {
    PingwinekCooksAppTheme {
        Surface {
            EditRecipe(
                paddingValues = parameters.paddingValues,
                deviceLayout = parameters.deviceLayout,
                recipeTitle = parameters.recipeTitle,
                recipeDescription = parameters.recipeDescription,
                instruction = parameters.instruction,
                onCancel = parameters.onCancel,
                onSave = parameters.onSave
            )
        }
    }
}

@Preview(
    name = "Landscape 2-Column",
    device = "spec:parent=pixel_9,orientation=landscape",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewEditRecipeLandscape() {
    PingwinekCooksAppTheme {
        Surface {
            EditRecipe(
                paddingValues = PaddingValues.Absolute(),
                deviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphoneLandscape,
                recipeTitle = "Creamy Mushroom Pasta",
                recipeDescription = "Quick 20-minute vegetarian pasta dish",
                instruction = "1. Boil tagliatelle in salted water.\n2. Saute mushrooms and garlic in butter.\n3. Add heavy cream and parmesan.\n4. Toss pasta in sauce.",
                onCancel = {},
                onSave = { _, _, _ -> }
            )
        }
    }
}

class PPEditRecipe : PreviewParameterProvider<Parameters4PreviewEditRecipe> {
    override val values = sequenceOf(
        Parameters4PreviewEditRecipe(
            deviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait,
            recipeTitle = "Apple Pie",
            recipeDescription = "Classic homemade apple pie with cinnamon & lattice crust",
            instruction = "1. Preheat oven to 200°C.\n2. Mix sliced apples with sugar, cinnamon, and lemon juice.\n3. Roll out pie dough into baking dish.\n4. Fill with apple mixture and cover with lattice top.\n5. Bake for 45 minutes until golden brown."
        )
    )
}

data class Parameters4PreviewEditRecipe(
    val paddingValues: PaddingValues = PaddingValues.Absolute(),
    val deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait,
    val recipeTitle: String,
    val recipeDescription: String,
    val instruction: String,
    val onCancel: () -> Unit = {},
    val onSave: (String, String, String) -> Unit = { _, _, _ -> }
)
