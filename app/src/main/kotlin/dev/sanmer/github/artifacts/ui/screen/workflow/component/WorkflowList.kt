package dev.sanmer.github.artifacts.ui.screen.workflow.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import dev.sanmer.github.artifacts.R
import dev.sanmer.github.model.workflow.Workflow

@Composable
fun WorkflowList(
    workflows: LazyPagingItems<Workflow>,
    workflow: Workflow?,
    onWorkflowChange: (Workflow?) -> Unit,
    modifier: Modifier = Modifier,
    state: LazyListState = rememberLazyListState(),
    contentPadding: PaddingValues = PaddingValues(0.dp)
) = LazyColumn(
    modifier = modifier,
    state = state,
    contentPadding = contentPadding + PaddingValues(all = 15.dp),
    verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)
) {
    items(
        count = workflows.itemCount,
        key = workflows.itemKey { it.id }
    ) { index ->
        workflows[index]?.let {
            WorkflowItem(
                shapes = ListItemDefaults.segmentedShapes(index, workflows.itemCount),
                workflow = it,
                selected = it == workflow,
                onClick = { onWorkflowChange(if (it == workflow) null else it) }
            )
        }
    }
}

@Composable
private fun WorkflowItem(
    shapes: ListItemShapes,
    workflow: Workflow,
    selected: Boolean,
    onClick: () -> Unit
) = ListItem(
    shapes = shapes,
    colors = ListItemDefaults.colors(
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
    ),
    onClick = onClick,
    contentPadding = PaddingValues(all = 15.dp),
    content = { WorkflowItem(workflow = workflow) },
    trailingContent = if (selected) {
        {
            Icon(
                painter = painterResource(R.drawable.check_circle_fill),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(30.dp)
            )
        }
    } else null
)