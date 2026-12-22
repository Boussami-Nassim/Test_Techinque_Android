package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.components.menu.DropdownMenuItem
import com.adevinta.spark.components.textfields.SingleChoiceDropdown
import fr.leboncoin.androidrecruitmenttestapp.R
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.AlbumsFilter

@OptIn(ExperimentalSparkApi::class)
@Composable
internal fun AlbumsFilterDropdown(
    filter: AlbumsFilter,
    onFilterSelected: (AlbumsFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by rememberSaveable { mutableStateOf(false) }

    SingleChoiceDropdown(
        value = stringResource(filter.labelRes),
        expanded = expanded,
        onExpandedChange = { expanded = it },
        onDismissRequest = { expanded = false },
        modifier = modifier,
        label = stringResource(R.string.albums_filter_label),
    ) {
        AlbumsFilter.entries.forEach { option ->
            DropdownMenuItem(
                text = { Text(text = stringResource(option.labelRes)) },
                selected = option == filter,
                onClick = {
                    onFilterSelected(option)
                    expanded = false
                },
            )
        }
    }
}
