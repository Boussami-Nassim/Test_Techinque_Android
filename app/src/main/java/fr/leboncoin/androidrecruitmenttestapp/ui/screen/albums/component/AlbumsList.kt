package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums.AlbumsFilter
import fr.leboncoin.domain.model.Album

@Composable
internal fun AlbumsList(
    albums: List<Album>,
    filter: AlbumsFilter,
    onItemSelected: (Album) -> Unit,
    onFavoriteChange: (albumId: Int, isFavorite: Boolean) -> Unit,
    bottomPadding: Dp,
) {
    // A new list state per filter: switching filters starts from the top.
    key(filter) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(top = 8.dp, bottom = bottomPadding + 16.dp),
        ) {
            items(
                items = albums,
                key = { album -> album.id }
            ) { album ->
                AlbumItem(
                    album = album,
                    onItemSelected = onItemSelected,
                    onFavoriteChange = { isFavorite -> onFavoriteChange(album.id, isFavorite) },
                )
            }
        }
    }
}
