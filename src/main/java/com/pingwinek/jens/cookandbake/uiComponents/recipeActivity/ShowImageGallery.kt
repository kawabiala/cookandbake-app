package com.pingwinek.jens.cookandbake.uiComponents.recipeActivity

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.models.ImageInfo
import com.pingwinek.jens.cookandbake.uiComponents.PingwinekCooksComposableHelpers

@Composable
fun ShowImageGallery(
    images: List<ImageInfo>,
    deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout,
    onSelect: (String) -> Unit,
    onAddImage: (Boolean) -> Unit
) {

    LazyVerticalStaggeredGrid(
        modifier = Modifier
            .padding(top = 4.dp),
        columns = when (deviceLayout) {
            PingwinekCooksComposableHelpers.DeviceLayout.SuperSmall -> {
                StaggeredGridCells.Fixed(1)
            }
            PingwinekCooksComposableHelpers.DeviceLayout.SmartphonePortrait -> {
                StaggeredGridCells.Fixed(2)
            }
            else -> {
                StaggeredGridCells.Fixed(3)
            }
        },
        verticalItemSpacing = 4.dp,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        items(items = images) { imageInfo ->
            Log.i("ShowImageGallery", "Uri: ${imageInfo.downloadUri}, name: ${imageInfo.imageName}")

            AsyncImage(
                model = imageInfo.downloadUri,
                contentDescription = imageInfo.imageName,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .clip(ShapeDefaults.Small)
                    .clickable {
                        onSelect(imageInfo.imageId)
                    },
                error = painterResource(R.drawable.modern_flat_icon_landscape_203633_11062),
                onError = { error -> Log.i("ShowImageGallery", "AsyncImage ends with error: $error") },
            )
        }

        item {
            AddImage(onAddImage)
        }
    }
}

@Composable
fun AddImage(
    onAddImage: (Boolean) -> Unit
) {
    Surface(
        color = Color.Transparent,
        shape = ShapeDefaults.Small,
        border = BorderStroke(
            width = DividerDefaults.Thickness,
            color = DividerDefaults.color
        ),
        modifier = Modifier
            .aspectRatio(1f)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            AddImageAction(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                icon = Icons.Filled.Camera,
                text = stringResource(R.string.take_picture),
                onClick = { onAddImage(true) }
            )
            HorizontalDivider()
            AddImageAction(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                icon = Icons.Filled.Image,
                text = stringResource(R.string.choose_from_gallery),
                onClick = { onAddImage(false) }
            )
        }
    }
}

@Composable
fun AddImageAction(
    icon: ImageVector,
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .clickable { onClick() }
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = text
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
