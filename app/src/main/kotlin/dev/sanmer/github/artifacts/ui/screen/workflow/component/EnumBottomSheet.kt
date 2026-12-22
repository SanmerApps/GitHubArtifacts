package dev.sanmer.github.artifacts.ui.screen.workflow.component

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import dev.sanmer.github.artifacts.R
import dev.sanmer.github.artifacts.ui.component.Dot
import dev.sanmer.github.artifacts.ui.ktx.bottom
import dev.sanmer.github.artifacts.ui.ktx.surface
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.enums.enumEntries

@OptIn(ExperimentalMaterial3Api::class)
@Composable
inline fun <reified T : Enum<T>> EnumBottomSheet(
    crossinline onClose: () -> Unit,
    title: String,
    value: T?,
    commonValues: List<T>,
    crossinline onValueChange: (T?) -> Unit
) = ModalBottomSheet(
    onDismissRequest = { onClose() },
    sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden,
        enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded)
    ),
    shape = MaterialTheme.shapes.extraLarge.bottom(0.dp),
    dragHandle = null
) {
    val query = rememberTextFieldState()
    val values = remember { mutableStateListOf<T>() }

    val searchBarState = rememberSearchBarState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        snapshotFlow { query.text }.collectLatest { text ->
            values.clear()
            values.addAll(
                if (text.isNotEmpty()) enumEntries<T>().filter {
                    it.name.contains(
                        text,
                        ignoreCase = true
                    )
                }
                else commonValues
            )
        }
    }

    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall,
        modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .padding(vertical = 30.dp)
    )

    SearchBarDefaults.InputField(
        modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .padding(horizontal = 15.dp)
            .surface(
                shape = SearchBarDefaults.inputFieldShape,
                backgroundColor = SearchBarDefaults.collapsedContainedSearchBarColor
            ),
        textFieldState = query,
        searchBarState = searchBarState,
        onSearch = {},
        leadingIcon = {
            Icon(
                painter = painterResource(R.drawable.magnifying_glass),
                contentDescription = null
            )
        },
        trailingIcon = if (searchBarState.currentValue == SearchBarValue.Expanded) {
            {
                IconButton(
                    onClick = {
                        scope.launch { searchBarState.animateToCollapsed() }
                        query.clearText()
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.x),
                        contentDescription = null
                    )
                }
            }
        } else null
    )

    FlowRow(
        modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .horizontalScroll(rememberScrollState())
            .padding(all = 15.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        maxItemsInEachRow = 3,
        maxLines = 3
    ) {
        values.forEach {
            FilterItem(
                selected = it == value,
                onClick = { onValueChange(if (it == value) null else it) },
                label = it.name
            )
        }
    }
}

@Composable
fun FilterItem(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
) = FilterChip(
    modifier = Modifier.height(FilterChipDefaults.Height),
    selected = selected,
    onClick = onClick,
    label = { Text(text = label) },
    shape = CircleShape,
    leadingIcon = {
        when {
            selected -> Icon(
                painter = painterResource(R.drawable.check_bold),
                contentDescription = null,
                modifier = Modifier.size(FilterChipDefaults.IconSize)
            )

            else -> {
                Dot(
                    modifier = Modifier
                        .padding(5.dp)
                        .size(8.dp),
                    color = LocalContentColor.current
                )

            }
        }
    }
)