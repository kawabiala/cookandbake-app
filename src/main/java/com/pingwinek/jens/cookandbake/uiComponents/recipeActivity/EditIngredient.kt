package com.pingwinek.jens.cookandbake.uiComponents.recipeActivity

import android.content.res.Configuration
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.lib.Utils
import com.pingwinek.jens.cookandbake.uiComponents.PingwinekCooksComposableHelpers
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.EditPane
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.LabelledCheckBox
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.PingwinekCooksAppTheme
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.SpacerSmall
import com.pingwinek.jens.cookandbake.uiComponents.spacing

@Composable
fun EditIngredient(
    paddingValues: PaddingValues,
    deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait,
    ingredientName: String?,
    ingredientQuantity: Double?,
    ingredientQuantityVerbal: String?,
    ingredientUnity: String?,
    ingredientIsGroupHeader: Boolean,
    onCancel: () -> Unit,
    onSave: (String, Double?, String?, String?, Boolean) -> Unit
) {
    var ingredientNameTemp by remember {
        mutableStateOf(ingredientName)
    }
    var ingredientQuantityTemp by remember {
        mutableStateOf(ingredientQuantity)
    }
    var ingredientQuantityVerbalTemp by remember {
        mutableStateOf(ingredientQuantityVerbal)
    }
    var ingredientUnityTemp by remember {
        mutableStateOf(ingredientUnity)
    }
    var ingredientIsGroupHeaderTemp by remember {
        mutableStateOf(ingredientIsGroupHeader)
    }

    var tmpQuantity: String by remember { mutableStateOf(Utils.quantityToString(ingredientQuantity)) }

    val isQuantityAsNumberMissing by remember {
        derivedStateOf { (ingredientQuantityTemp == null && !ingredientQuantityVerbalTemp.isNullOrEmpty()) }
    }

    val onIngredientQuantityTextFieldChange: (String?) -> Unit = { changedString ->
        changedString?.let { str ->
            val editedString = str.replace(",", ".").replace("..", ".")
            if (editedString.endsWith(".")) {
                tmpQuantity = editedString
            } else {
                try {
                    val changedDouble = Utils.quantityToDouble(editedString)
                    tmpQuantity = Utils.quantityToString(changedDouble)
                    ingredientQuantityTemp = changedDouble
                } catch (e: Exception) {
                    Log.e("EditIngredient", e.toString())
                }
            }
        }
    }

    val onSave: () -> Unit = {
        if (!ingredientNameTemp.isNullOrEmpty()) {
            onSave(
                ingredientNameTemp!!,
                ingredientQuantityTemp,
                ingredientQuantityVerbalTemp,
                ingredientUnityTemp,
                ingredientIsGroupHeaderTemp
            )
        }
    }

    EditPane(
        paddingValues = paddingValues,
        onCancel = onCancel,
        onSave = { if (!isQuantityAsNumberMissing) onSave() }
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
                        value = ingredientNameTemp ?: "",
                        label = {
                            Text(stringResource(R.string.ingredientName))
                        },
                        onValueChange = { changedString ->
                            ingredientNameTemp = changedString
                        }
                    )

                    SpacerSmall()

                    LabelledCheckBox(
                        checked = ingredientIsGroupHeaderTemp,
                        label = stringResource(R.string.isGroupHeader),
                        onCheckedChange = { changedBoolean ->
                            ingredientIsGroupHeaderTemp = changedBoolean
                        }
                    )
                }

                if (!ingredientIsGroupHeaderTemp) {
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        TextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = tmpQuantity,
                            label = {
                                Text(stringResource(R.string.quantity_number))
                            },
                            isError = isQuantityAsNumberMissing,
                            supportingText = {
                                if (isQuantityAsNumberMissing) {
                                    Text(stringResource(R.string.ingredient_quantity_unequal_verbal))
                                }
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            onValueChange = { changedString ->
                                onIngredientQuantityTextFieldChange(changedString)
                            }
                        )

                        SpacerSmall()

                        TextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = ingredientQuantityVerbalTemp ?: "",
                            label = {
                                Text(stringResource(R.string.quantity_verbal))
                            },
                            onValueChange = { changedString ->
                                ingredientQuantityVerbalTemp = changedString
                            }
                        )

                        SpacerSmall()

                        TextField(
                            modifier = Modifier.fillMaxWidth(),
                            value = ingredientUnityTemp ?: "",
                            label = {
                                Text(stringResource(R.string.unity))
                            },
                            onValueChange = { changedString ->
                                ingredientUnityTemp = changedString
                            }
                        )
                    }
                }
            }
        } else {
            Column {
                TextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = ingredientNameTemp ?: "",
                    label = {
                        Text(stringResource(R.string.ingredientName))
                    },
                    onValueChange = { changedString ->
                        ingredientNameTemp = changedString
                    }
                )

                SpacerSmall()

                LabelledCheckBox(
                    checked = ingredientIsGroupHeaderTemp,
                    label = stringResource(R.string.isGroupHeader),
                    onCheckedChange = { changedBoolean ->
                        ingredientIsGroupHeaderTemp = changedBoolean
                    }
                )

                if (!ingredientIsGroupHeaderTemp) {
                    SpacerSmall()

                    TextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = tmpQuantity,
                        label = {
                            Text(stringResource(R.string.quantity_number))
                        },
                        isError = isQuantityAsNumberMissing,
                        supportingText = {
                            if (isQuantityAsNumberMissing) {
                                Text(stringResource(R.string.ingredient_quantity_unequal_verbal))
                            }
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        onValueChange = { changedString ->
                            onIngredientQuantityTextFieldChange(changedString)
                        }
                    )

                    SpacerSmall()

                    TextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = ingredientQuantityVerbalTemp ?: "",
                        label = {
                            Text(stringResource(R.string.quantity_verbal))
                        },
                        onValueChange = { changedString ->
                            ingredientQuantityVerbalTemp = changedString
                        }
                    )

                    SpacerSmall()

                    TextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = ingredientUnityTemp ?: "",
                        label = {
                            Text(stringResource(R.string.unity))
                        },
                        onValueChange = { changedString ->
                            ingredientUnityTemp = changedString
                        }
                    )
                }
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
fun PreviewEditIngredient(@PreviewParameter(PPEditIngredient::class) parameters: Parameters4PreviewEditIngredient) {
    PingwinekCooksAppTheme {
        Surface {
            EditIngredient(
                paddingValues = parameters.paddingValues,
                deviceLayout = parameters.deviceLayout,
                ingredientName = parameters.ingredientName,
                ingredientQuantity = parameters.ingredientQuantity,
                ingredientQuantityVerbal = parameters.ingredientQuantityVerbal,
                ingredientUnity = parameters.ingredientUnity,
                ingredientIsGroupHeader = parameters.ingredientIsGroupHeader,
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
fun PreviewEditIngredientLandscape() {
    PingwinekCooksAppTheme {
        Surface {
            EditIngredient(
                paddingValues = PaddingValues.Absolute(),
                deviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphoneLandscape,
                ingredientName = "Flour",
                ingredientQuantity = 250.0,
                ingredientQuantityVerbal = "250",
                ingredientUnity = "g",
                ingredientIsGroupHeader = false,
                onCancel = {},
                onSave = { _, _, _, _, _ -> }
            )
        }
    }
}

class PPEditIngredient : PreviewParameterProvider<Parameters4PreviewEditIngredient> {
    override val values = sequenceOf(
        Parameters4PreviewEditIngredient(
            deviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait,
            ingredientName = "Flour",
            ingredientQuantity = 250.0,
            ingredientQuantityVerbal = "250",
            ingredientUnity = "g",
            ingredientIsGroupHeader = false
        )
    )
}

data class Parameters4PreviewEditIngredient(
    val paddingValues: PaddingValues = PaddingValues.Absolute(),
    val deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout = PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait,
    val ingredientName: String? = null,
    val ingredientQuantity: Double? = null,
    val ingredientQuantityVerbal: String? = null,
    val ingredientUnity: String? = null,
    val ingredientIsGroupHeader: Boolean = false,
    val onCancel: () -> Unit = {},
    val onSave: (String, Double?, String?, String?, Boolean) -> Unit = { _, _, _, _, _ -> }
)
