package fr.leboncoin.androidrecruitmenttestapp.ui.screen.albums

import androidx.annotation.StringRes
import fr.leboncoin.androidrecruitmenttestapp.R

enum class AlbumsFilter(@param:StringRes val labelRes: Int) {
    ALL(R.string.albums_filter_all),
    FAVORITES(R.string.albums_filter_favorites),
}
