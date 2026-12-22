package fr.leboncoin.androidrecruitmenttestapp.ui.screen.details.component

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.components.appbar.TopAppBar
import com.adevinta.spark.components.iconbuttons.IconButtonGhost
import com.adevinta.spark.icons.ArrowLeft
import com.adevinta.spark.icons.SparkIcons
import fr.leboncoin.androidrecruitmenttestapp.R
import fr.leboncoin.androidrecruitmenttestapp.ui.component.FavoriteToggle

/** Back arrow, plus the favorite toggle once the album is loaded ([isFavorite] not null). */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalSparkApi::class)
@Composable
internal fun DetailsTopBar(
    onBack: () -> Unit,
    isFavorite: Boolean?,
    onFavoriteChange: (Boolean) -> Unit,
) {
    TopAppBar(
        title = { Text(text = stringResource(R.string.details_title)) },
        navigationIcon = {
            IconButtonGhost(
                icon = SparkIcons.ArrowLeft,
                onClick = onBack,
                contentDescription = stringResource(R.string.details_back),
            )
        },
        actions = {
            if (isFavorite != null) {
                FavoriteToggle(
                    isFavorite = isFavorite,
                    onFavoriteChange = onFavoriteChange,
                )
            }
        },
    )
}
