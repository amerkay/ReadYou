package me.ash.reader.ui.component.base

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import me.ash.reader.R

private data class HeaderEntry(val id: Int, val name: String, val value: String)

@Composable
fun HeadersDialog(
    visible: Boolean,
    initialHeaders: Map<String, String>,
    onDismissRequest: () -> Unit,
    onConfirm: (Map<String, String>) -> Unit,
) {
    val entries = remember(visible, initialHeaders) {
        initialHeaders.entries
            .mapIndexed { index, e -> HeaderEntry(index, e.key, e.value) }
            .toMutableStateList()
    }
    var nextId by remember(visible, initialHeaders) {
        mutableIntStateOf((entries.maxOfOrNull { it.id } ?: -1) + 1)
    }

    RYDialog(
        visible = visible,
        properties = DialogProperties(usePlatformDefaultWidth = false),
        modifier = Modifier.padding(horizontal = 24.dp),
        onDismissRequest = onDismissRequest,
        title = { Text(stringResource(R.string.custom_http_headers)) },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                LazyColumn(
                    modifier = Modifier.heightIn(max = 360.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(entries, key = { it.id }) { entry ->
                        HeaderRow(
                            name = entry.name,
                            value = entry.value,
                            onNameChange = { newName ->
                                val idx = entries.indexOfFirst { it.id == entry.id }
                                if (idx >= 0) entries[idx] = entries[idx].copy(name = newName)
                            },
                            onValueChange = { newValue ->
                                val idx = entries.indexOfFirst { it.id == entry.id }
                                if (idx >= 0) entries[idx] = entries[idx].copy(value = newValue)
                            },
                            onDelete = {
                                entries.removeAll { it.id == entry.id }
                            },
                        )
                    }
                }
                Spacer(Modifier.padding(top = 8.dp))
                TextButton(
                    onClick = {
                        entries.add(HeaderEntry(nextId, "", ""))
                        nextId += 1
                    },
                ) {
                    Icon(Icons.Outlined.Add, contentDescription = null)
                    Spacer(Modifier.width(4.dp))
                    Text(stringResource(R.string.add_header))
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val map = entries
                        .filter { it.name.isNotBlank() }
                        .associate { it.name.trim() to it.value }
                    onConfirm(map)
                },
            ) { Text(stringResource(R.string.confirm)) }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text(stringResource(R.string.cancel))
            }
        },
    )
}

@Composable
private fun HeaderRow(
    name: String,
    value: String,
    onNameChange: (String) -> Unit,
    onValueChange: (String) -> Unit,
    onDelete: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = name,
            onValueChange = onNameChange,
            singleLine = true,
            label = { Text(stringResource(R.string.header_name)) },
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.None),
        )
        Spacer(Modifier.width(8.dp))
        OutlinedTextField(
            modifier = Modifier.weight(1f),
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            label = { Text(stringResource(R.string.header_value)) },
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.None),
        )
        IconButton(onClick = onDelete) {
            Icon(Icons.Outlined.Delete, contentDescription = null)
        }
    }
}
