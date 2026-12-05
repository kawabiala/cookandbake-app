package com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.pingwinek.jens.cookandbake.uiComponents.spacing

enum class SpacerMode {
    ALL,
    VERTICAL_ONLY,
    HORIZONTAL_ONLY
}

@Composable
fun SpacerSmall(
    spacerMode: SpacerMode = SpacerMode.ALL
) {
    val modifier = when (spacerMode) {
        SpacerMode.ALL -> Modifier.padding(MaterialTheme.spacing.spacerSmall)
        SpacerMode.VERTICAL_ONLY -> Modifier.padding(vertical = MaterialTheme.spacing.spacerSmall)
        SpacerMode.HORIZONTAL_ONLY -> Modifier.padding(horizontal = MaterialTheme.spacing.spacerSmall)
    }

    Spacer(modifier = modifier)
}

@Composable
fun SpacerMedium(
    spacerMode: SpacerMode = SpacerMode.ALL
) {
    val modifier = when (spacerMode) {
        SpacerMode.ALL -> Modifier.padding(MaterialTheme.spacing.spacerMedium)
        SpacerMode.VERTICAL_ONLY -> Modifier.padding(vertical = MaterialTheme.spacing.spacerMedium)
        SpacerMode.HORIZONTAL_ONLY -> Modifier.padding(horizontal = MaterialTheme.spacing.spacerMedium)
    }

    Spacer(modifier = modifier)
}

@Composable
fun SpacerLarge(
    spacerMode: SpacerMode = SpacerMode.ALL
) {
    val modifier = when (spacerMode) {
        SpacerMode.ALL -> Modifier.padding(MaterialTheme.spacing.spacerLarge)
        SpacerMode.VERTICAL_ONLY -> Modifier.padding(vertical = MaterialTheme.spacing.spacerLarge)
        SpacerMode.HORIZONTAL_ONLY -> Modifier.padding(horizontal = MaterialTheme.spacing.spacerLarge)
    }

    Spacer(modifier = modifier)
}
