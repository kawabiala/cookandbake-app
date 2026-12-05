package com.pingwinek.jens.cookandbake.uiComponents.recipeActivity

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.ShapeDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.pingwinek.jens.cookandbake.R
import com.pingwinek.jens.cookandbake.models.ImageInfo
import com.pingwinek.jens.cookandbake.uiComponents.PingwinekCooksComposableHelpers

@Composable
fun ShowImageGallery(
    images: List<ImageInfo>,
    deviceLayout: PingwinekCooksComposableHelpers.DeviceLayout,
    onSelect: (String) -> Unit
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
    }
}