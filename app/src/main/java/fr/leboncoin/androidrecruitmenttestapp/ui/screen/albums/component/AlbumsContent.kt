package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.AlbumsFilter
import fr.leboncoin.domain.model.Album

@Composable
internal fun AlbumsContent(
    albums: List<Album>,
    filter: AlbumsFilter,
    onFilterSelected: (AlbumsFilter) -> Unit,
    onItemSelected: (Album) -> Unit,
    onFavoriteChange: (albumId: Int, isFavorite: Boolean) -> Unit,
    contentPadding: PaddingValues,
) {
    val layoutDirection = LocalLayoutDirection.current
    // The bottom inset goes to the list so it can scroll behind the navigation bar.
    val bottomPadding = contentPadding.calculateBottomPadding()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                start = contentPadding.calculateStartPadding(layoutDirection),
                top = contentPadding.calculateTopPadding(),
                end = contentPadding.calculateEndPadding(layoutDirection),
            ),
    ) {
        AlbumsFilterDropdown(
            filter = filter,
            onFilterSelected = onFilterSelected,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
        )

        if (albums.isEmpty()) {
            AlbumsEmptyContent(
                filter = filter,
                contentPadding = PaddingValues(bottom = bottomPadding),
            )
        } else {
            AlbumsList(
                albums = albums,
                filter = filter,
                onItemSelected = onItemSelected,
                onFavoriteChange = onFavoriteChange,
                bottomPadding = bottomPadding,
            )
        }
    }
}
