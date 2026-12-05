package com.pingwinek.jens.cookandbake.uiComponents.recipeActivity

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Attachment
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.SpacerSmall

@Composable
fun ShowRecipe(
    recipeTitle: String,
    recipeDescription: String,
    labels: List<String>,
    titleMaxLines: Int = 1,
    descriptionMaxLines: Int = 1,
    hasAttachment: Boolean,
    isAttachmentLoading: Boolean,
    onTitleHeightChanged: (Int) -> Unit = {},
    onAttachmentClicked: () -> Unit,
) {

    Column(
        modifier = Modifier
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .weight(70f)
            ) {
                Text(
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = titleMaxLines,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.onSizeChanged { size ->
                        onTitleHeightChanged(size.height)
                    },
                    text = recipeTitle
                )

                if (recipeDescription.isNotEmpty()) {
                    Text(
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = descriptionMaxLines,
                        overflow = TextOverflow.Ellipsis,
                        text = recipeDescription
                    )
                }
            }
        }

        if (labels.isNotEmpty()) {
            SpacerSmall()
            Text(
                text = labels.joinToString(" • "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (hasAttachment || isAttachmentLoading) {
            AttachmentLabel(
                isAttachmentLoading = isAttachmentLoading,
                onClick = onAttachmentClicked
            )
        }
    }
}

@Composable
fun AttachmentLabel(
    isAttachmentLoading: Boolean,
    onClick: () -> Unit
) {
    AssistChip(
        onClick = onClick,
        enabled = !isAttachmentLoading,
        label = { Text(stringResource(R.string.show_attachment)) },
        leadingIcon = {
            if (isAttachmentLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(AssistChipDefaults.IconSize),
                    strokeWidth = 2.dp
                )
            } else {
                Icon(
                    imageVector = Icons.Filled.Attachment,
                    contentDescription = stringResource(R.string.show_attachment)
                )
            }
        }
    )
}
