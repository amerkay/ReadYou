package me.ash.reader.ui.component.base

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import me.ash.reader.R
import me.ash.reader.ui.page.settings.SettingItem

@Composable
fun HeadersSettingItem(
    value: Map<String, String>?,
    onValueChange: (Map<String, String>?) -> Unit,
) {
    var dialogVisible by remember { mutableStateOf(false) }
    SettingItem(
        title = stringResource(R.string.custom_http_headers),
        desc = value.orEmpty().size.let { count ->
            if (count == 0) stringResource(R.string.none)
            else pluralStringResource(R.plurals.headers_count, count, count)
        },
        onClick = { dialogVisible = true },
    ) {}

    HeadersDialog(
        visible = dialogVisible,
        initialHeaders = value.orEmpty(),
        onDismissRequest = { dialogVisible = false },
        onConfirm = {
            onValueChange(it.takeIf { m -> m.isNotEmpty() })
            dialogVisible = false
        },
    )
}
