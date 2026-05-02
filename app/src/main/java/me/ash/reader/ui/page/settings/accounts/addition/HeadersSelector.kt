package me.ash.reader.ui.page.settings.accounts.addition

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import me.ash.reader.R
import me.ash.reader.ui.component.base.HeadersDialog

val HeadersMapSaver = listSaver<Map<String, String>, String>(
    save = { map -> map.flatMap { listOf(it.key, it.value) } },
    restore = { list ->
        list.chunked(2).filter { it.size == 2 }.associate { it[0] to it[1] }
    },
)

@Composable
fun HeadersSelector(
    value: Map<String, String>,
    modifier: Modifier = Modifier,
    onValueChange: (Map<String, String>) -> Unit,
) {
    var dialogVisible by remember { mutableStateOf(false) }
    val display = if (value.isEmpty()) {
        stringResource(R.string.none)
    } else {
        pluralStringResource(R.plurals.headers_count, value.size, value.size)
    }
    OutlinedTextField(
        value = display,
        onValueChange = {},
        readOnly = true,
        trailingIcon = {
            IconButton(onClick = { dialogVisible = true }) {
                Icon(imageVector = Icons.Default.Tune, contentDescription = null)
            }
        },
        placeholder = { Text(stringResource(R.string.custom_http_headers)) },
        label = { Text(stringResource(R.string.custom_http_headers)) },
        modifier = modifier.fillMaxWidth(),
    )

    HeadersDialog(
        visible = dialogVisible,
        initialHeaders = value,
        onDismissRequest = { dialogVisible = false },
        onConfirm = {
            onValueChange(it)
            dialogVisible = false
        },
    )
}
