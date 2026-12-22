package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.adevinta.spark.SparkTheme
import fr.leboncoin.androidrecruitmenttestapp.R
import fr.leboncoin.androidrecruitmenttestapp.ui.component.CenteredContent
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.AlbumsFilter

@Composable
internal fun AlbumsEmptyContent(
    filter: AlbumsFilter,
    contentPadding: PaddingValues,
) {
    CenteredContent(contentPadding) {
        Text(
            text = stringResource(
                when (filter) {
                    AlbumsFilter.ALL -> R.string.albums_empty
                    AlbumsFilter.FAVORITES -> R.string.albums_no_favorites
                },
            ),
            style = SparkTheme.typography.body1,
            textAlign = TextAlign.Center,
        )
    }
}
