package com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.pingwinek.jens.cookandbake.R

@Composable
fun EditPane(
    paddingValues: PaddingValues = PaddingValues.Absolute(),
    cancelButtonColors: ButtonColors = ButtonDefaults.filledTonalButtonColors(),
    saveButtonColors: ButtonColors = ButtonDefaults.buttonColors(),
    isSaveEnabled: Boolean = true,
    isScrollable: Boolean = true,
    onCancel: () -> Unit,
    onSave: () -> Unit,
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxHeight()
    ) {
        SpacerSmall()

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            FilledTonalButton(
                colors = cancelButtonColors,
                onClick = onCancel
            ) {
                Text(stringResource(R.string.close))
            }
            Button(
                colors = saveButtonColors,
                enabled = isSaveEnabled,
                onClick = onSave
            ) {
                Text(stringResource(R.string.save))
            }
        }

        SpacerMedium()

        Box(
            modifier = if (isScrollable) {
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .imePadding()
            } else {
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .imePadding()
            }
        ) {
            content()
        }
    }
}

@Preview(
    device = "id:pixel_9",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
fun PreviewEditPane(@PreviewParameter(PPPeditPane::class) parameters: Parameters4EditPane) {

    EditPane(
        paddingValues = parameters.paddingValues,
        isSaveEnabled = true,
        onCancel = parameters.onCancel,
        onSave = parameters.onSave,
        content = parameters.content
    )
}

class PPPeditPane: PreviewParameterProvider<Parameters4EditPane> {
    override val values = sequenceOf(
        Parameters4EditPane(PaddingValues.Absolute(), {}, {}, { Text("This is example content") })
    )
}

data class Parameters4EditPane(
    val paddingValues: PaddingValues = PaddingValues.Absolute(),
    val onCancel: () -> Unit = {},
    val onSave: () -> Unit = {},
    val content: @Composable () -> Unit
)
