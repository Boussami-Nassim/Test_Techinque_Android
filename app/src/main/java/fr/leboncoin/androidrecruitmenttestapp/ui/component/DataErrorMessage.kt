package fr.leboncoin.androidrecruitmenttestapp.ui.component

import androidx.annotation.StringRes
import fr.leboncoin.androidrecruitmenttestapp.R
import fr.leboncoin.domain.result.DataError

@StringRes
fun DataError.toMessageRes(): Int = when (this) {
    DataError.NETWORK -> R.string.error_network
    DataError.SERVER -> R.string.error_server
    DataError.NOT_FOUND -> R.string.error_not_found
    DataError.UNKNOWN -> R.string.error_unknown
}
