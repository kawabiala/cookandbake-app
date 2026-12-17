package com.pingwinek.jens.cookandbake.uiComponents.recipeActivity

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import coil3.compose.AsyncImage
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.models.ImageInfo
import com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks.SpacerSmall

@Composable
fun ShowImage(
    paddingValues: PaddingValues,
    imageInfo: ImageInfo?,
    updateImageName: (String) -> Unit
) {
    var isEditImageName by remember { mutableStateOf(false) }

    val bgColor = MaterialTheme.colorScheme.primaryContainer

    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxHeight(),
        verticalArrangement = Arrangement.Center
    ) {

        if (imageInfo != null) {
            ZoomableImage(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(bgColor),
                imageInfo = imageInfo
            )

            SpacerSmall()

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (isEditImageName) {
                    EditImageName(
                        imageInfo = imageInfo,
                        saveImageName = { imageName ->
                            updateImageName(imageName)
                            isEditImageName = false
                        }
                    )
                } else {
                    ShowImageName(
                        imageInfo = imageInfo,
                        toggleIsEditImageName = { isEditImageName = true },
                    )
                }
            }
        }
    }
}

@Composable
fun ZoomableImage(
    modifier: Modifier = Modifier,
    imageInfo: ImageInfo
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero)}
    Box(
        modifier = modifier
            .fillMaxSize()
            .clipToBounds()
            .pointerInput(Unit) {
                detectTapGestures(
                    onDoubleTap = { tapOffset ->
                        if (scale > 1f) {
                            scale = 1f
                            offset = Offset.Zero
                        } else {
                            scale = 5f
                            val center = Offset(size.width / 2f, size.height / 2f)
                            offset = (center - tapOffset) * (scale - 1f)
                        }
                    }
                )
            }
            .pointerInput(Unit) {
                detectTransformGestures { _, pan, zoom, _ ->
                    scale = (scale * zoom).coerceIn(1f, 5f)
                    offset = if (scale == 1f) Offset.Zero else offset + pan
                }
            }
    ) {
        AsyncImage(
            model = imageInfo.downloadUri,
            contentDescription = imageInfo.imageName,
            contentScale = ContentScale.Fit,
            placeholder = painterResource(R.drawable.modern_flat_icon_landscape_203633_11062),
            error = painterResource(R.drawable.modern_flat_icon_landscape_203633_11062),
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    translationX = offset.x
                    translationY = offset.y
                }
        )
    }
}

@Composable
fun RowScope.ShowImageName(
    imageInfo: ImageInfo,
    toggleIsEditImageName: () -> Unit
) {
    Text(
        modifier = Modifier
            .weight(0.9f),
        text = imageInfo.imageName
    )

    IconButton(
        onClick = toggleIsEditImageName
    ) {
        Icon(Icons.Filled.Edit, stringResource(R.string.edit_image_name))
    }
}

@Composable
fun RowScope.EditImageName(
    imageInfo: ImageInfo,
    saveImageName: (String) -> Unit
) {
    var imageName by remember { mutableStateOf(imageInfo.imageName) }

    val onSave = {
        saveImageName(imageName)
    }

    TextField(
        modifier = Modifier
            .weight(0.9f),
        value = imageName,
        onValueChange = { changedString ->
            imageName = changedString
        }
    )

    IconButton(
        onClick = onSave
    ) {
        Icon(Icons.Filled.Check, stringResource(R.string.save_image_name))
    }
}

@Preview(showBackground = true, showSystemUi = false, device = "id:pixel_9")
@Composable
fun ShowImagePreview() {
    ShowImage(
        paddingValues = PaddingValues.Absolute(10.dp),
        imageInfo = ImageInfo(
            imageId = "imageId",
            downloadUri = "https://example.com/image.jpg".toUri(),
//            imageName = "Delicious Cake"
            imageName = "Very long long long long long long long image name for test purposes"
        ),
        updateImageName = {}
    )
}

