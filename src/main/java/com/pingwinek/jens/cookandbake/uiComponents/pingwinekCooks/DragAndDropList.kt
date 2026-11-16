package com.pingwinek.jens.cookandbake.uiComponents.pingwinekCooks

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.round
import androidx.compose.ui.zIndex
import kotlinx.coroutines.flow.distinctUntilChanged

@Composable
fun <T: Any> DragAndDropList(
    spacing: Dp = 0.dp,
    listContent: List<T>,
    key: (T) -> Any,
    sort: (T) -> Int,
    activeItem: T?,
    onFirstVisibleIndexChanged: (Int) -> Unit = {},
    onFirstVisibleScrollOffsetChanged: (Int) -> Unit = {},
    onChangeActiveItem: (T?) -> Unit,
    onChangeSort: (Map<T, Int>) -> Unit,
    header: @Composable () -> Unit = {},
    footer: @Composable () -> Unit = {},
    itemComposable: @Composable (t: T, active: Boolean, onChangeActive: () -> Unit, onDrag: (Float) -> Unit, onDragStopped: () -> Unit) -> Unit
) {
    val lazyListState = rememberLazyListState()
    val onFirstVisibleIndexCallback by rememberUpdatedState(onFirstVisibleIndexChanged)
    val onFirstVisibleScrollOffsetCallback by rememberUpdatedState(onFirstVisibleScrollOffsetChanged)

    val dragAndDropState = rememberDragAndDropState(
        spacing = spacing,
        listContent = listContent,
        key = key,
        sort = sort,
        activeItem = activeItem,
        onChangeActiveItem = onChangeActiveItem,
        onChangeSort = onChangeSort
    )

    LaunchedEffect(lazyListState) {
        snapshotFlow { lazyListState.firstVisibleItemIndex }
            .distinctUntilChanged()
            .collect { index ->
                onFirstVisibleIndexCallback(index)
            }
    }
    LaunchedEffect(lazyListState) {
        snapshotFlow { lazyListState.firstVisibleItemScrollOffset }
            .distinctUntilChanged()
            .collect { offset ->
                onFirstVisibleScrollOffsetCallback(offset)
            }
    }

    LazyColumn(
        state = lazyListState,
        verticalArrangement = Arrangement.spacedBy(spacing)
    ) {
        item {
            header()
        }

        dragAndDropItems(
            state = dragAndDropState,
            itemComposable = itemComposable
        )

        item {
            footer()
        }
    }
}

@Composable
fun <T: Any> rememberDragAndDropState(
    spacing: Dp = 0.dp,
    listContent: List<T>,
    key: (T) -> Any,
    sort: (T) -> Int,
    activeItem: T?,
    onChangeActiveItem: (T?) -> Unit,
    onChangeSort: (Map<T, Int>) -> Unit
): DragAndDropState<T> {
    val density = LocalDensity.current
    val offsetYState = remember(listContent) { mutableFloatStateOf(0f) }
    val temporaryRankState = remember(listContent) { mutableStateOf<Int?>(null) }
    val mapOffsetsYState =
        remember(listContent) { mutableStateOf(listContent.associateBy({ it }, { 0f })) }

    return remember(
        listContent,
        activeItem,
        spacing
    ) {
        DragAndDropState(
            spacing = spacing,
            listContent = listContent,
            key = key,
            sort = sort,
            activeItem = activeItem,
            onChangeActiveItem = onChangeActiveItem,
            onChangeSort = onChangeSort,
            density = density,
            offsetYState = offsetYState,
            temporaryRankState = temporaryRankState,
            mapOffsetsYState = mapOffsetsYState
        )
    }
}

fun <T: Any> LazyListScope.dragAndDropItems(
    state: DragAndDropState<T>,
    itemComposable: @Composable (t: T, active: Boolean, onChangeActive: () -> Unit, onDrag: (Float) -> Unit, onDragStopped: () -> Unit) -> Unit
) {

    items(
            items = state.sortedEntries,
            key = { entry -> state.key(entry.key) }
    ) { entry ->
        val zIndex = if (entry.key == state.activeItem) 1f else 0f
        val shadow = state.density.run { (if (entry.key == state.activeItem) 10f else 0f).toDp() }
        val localOffsetY = if (entry.key == state.activeItem) state.offsetY else (state.mapOffsetsY[entry.key] ?: 0f)

        val changeActive = fun() {
            state.onChangeActive(if (entry == state.activeItem) null else entry.key)
        }

        Box(
            modifier = Modifier
                .onGloballyPositioned { coordinates ->
                    state.reportPosition(
                        entry.key,
                        coordinates.positionInRoot().y,
                        coordinates.boundsInRoot().height
                    )
                }
                .offset { Offset(0f, localOffsetY).round() }
                .zIndex(zIndex)
                .shadow(shadow)
        ) {
            itemComposable(
                entry.key,
                entry.key == state.activeItem,
                changeActive,
                state.onDrag,
                state.onDragStopped
            )
        }
    }
}

class DragAndDropState<T: Any>(
    val spacing: Dp = 0.dp,
    val listContent: List<T>,
    val key: (T) -> Any,
    val sort: (T) -> Int,
    val activeItem: T?,
    val onChangeActiveItem: (T?) -> Unit,
    val onChangeSort: (Map<T, Int>) -> Unit,
    val density: Density,
    private val offsetYState: MutableFloatState,
    private val temporaryRankState: MutableState<Int?>,
    private val mapOffsetsYState: MutableState<Map<T, Float>>
) {
    data class SortItem(
        val sort: Int,
        var y: Float? = null,
        var height: Float? = null,
        val offsetY: Float = 0f
    )

    var offsetY: Float
        get() = offsetYState.floatValue
        set(value) {
            offsetYState.floatValue = value
        }

    var temporaryRank: Int?
        get() = temporaryRankState.value
        set(value) {
            temporaryRankState.value = value
        }

    var mapOffsetsY: Map<T, Float>
        get() = mapOffsetsYState.value
        set(value) {
            mapOffsetsYState.value = value
        }

    val sortedEntries: List<Map.Entry<T, SortItem>>
        get() = mappedContent.entries.sortedBy { entry -> entry.value.sort }

    val mappedContent: MutableMap<T, SortItem> = mutableMapOf<T, SortItem>().also { map ->
        listContent.sortedBy { t -> sort(t) }.forEachIndexed { index, t ->
            map[t] = SortItem(index)
        }
    }

    fun getSort(positionY: Float): Int {
        var rank = 0
        val sorted = mappedContent.entries.sortedBy { entry ->
            entry.value.sort
        }.mapNotNull { entry ->
            entry.value.y?.let { _ -> entry }
        }

        for (item in 1..<sorted.size) {
            val posYLower = sorted[item - 1].value.y!!
            val posYHigher = sorted[item].value.y!!
            val midPosY = posYLower + (posYHigher - posYLower) / 2
            if (positionY >= midPosY) {
                rank = item
            }
        }

        return sorted[rank].value.sort
    }

    fun resetActive() {
        offsetY = 0f
        temporaryRank = null
    }

    fun updateOffsets(oldRank: Int, newRank: Int) {
        val height = mappedContent[activeItem]?.height

        if (height == null) Log.e("DragAndDropList", "no height defined for active item")

        height?.let { h ->
            val heightPlusSpacing = density.run { spacing.toPx() } + h

            mapOffsetsY = mappedContent.map { entry ->
                if (entry.key == activeItem) {
                    Pair(entry.key, offsetY)
                } else if (entry.value.sort in (oldRank + 1)..newRank) {
                    Pair(entry.key, heightPlusSpacing * -1)
                } else if (entry.value.sort in newRank..<oldRank) {
                    Pair(entry.key, heightPlusSpacing)
                } else {
                    Pair(entry.key, 0f)
                }
            }.toMap()
        }
    }

    val onChangeActive = fun(activeItem: T?) {
        if (activeItem != null) resetActive()
        onChangeActiveItem(activeItem)
    }

    val onDrag = fun(deltaOffsetY: Float) {
        activeItem?.let {
            mappedContent[it]?.let { ai ->

                offsetY += deltaOffsetY

                val basePosY = ai.y

                basePosY?.let { bpY ->
                    val newRank = getSort(bpY + offsetY)

                    if (temporaryRank != newRank) {
                        val oldRank = ai.sort

                        updateOffsets(oldRank, newRank)
                        temporaryRank = newRank
                    }
                }
            }
        }
    }

    val onDragStopped = fun() {
        temporaryRank?.let { tr ->
            val oldRank = activeItem?.let { mappedContent[it]?.sort } ?: -1

            var preliminaryOffsetY = 0f
            val spacingFloat = density.run { spacing.toPx() }

            val mapResorted = mappedContent.mapNotNull { entry ->
                val oldSort = entry.value.sort

                if (oldSort == oldRank) {
                    Pair(entry.key, tr)
                } else if (oldSort in (oldRank + 1)..tr) {
                    preliminaryOffsetY += ((entry.value.height ?: 0f) + spacingFloat)
                    Pair(entry.key, oldSort - 1)
                } else if (oldSort in tr..<oldRank) {
                    preliminaryOffsetY -= ((entry.value.height ?: 0f) + spacingFloat)
                    Pair(entry.key, oldSort + 1)
                } else {
                    Pair(entry.key, oldSort)
                }
            }.toMap()

            onChangeSort(mapResorted)
            offsetY = preliminaryOffsetY
            onChangeActiveItem(null)
        }
    }

    val reportPosition: (T, Float, Float) -> Unit = { t, positionY, height ->
        mappedContent[t]?.y = positionY
        mappedContent[t]?.height = height
    }
}