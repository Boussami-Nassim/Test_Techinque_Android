package fr.leboncoin.androidrecruitmenttestapp.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.adevinta.spark.ExperimentalSparkApi
import com.adevinta.spark.components.iconbuttons.toggle.IconToggleButtonGhost
import com.adevinta.spark.components.iconbuttons.toggle.IconToggleButtonIcons
import com.adevinta.spark.icons.LikeFill
import com.adevinta.spark.icons.LikeOutline
import com.adevinta.spark.icons.SparkIcons
import fr.leboncoin.androidrecruitmenttestapp.R

@OptIn(ExperimentalSparkApi::class)
@Composable
fun FavoriteToggle(
    isFavorite: Boolean,
    onFavoriteChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    IconToggleButtonGhost(
        checked = isFavorite,
        onCheckedChange = onFavoriteChange,
        icons = IconToggleButtonIcons(
            checked = SparkIcons.LikeFill,
            unchecked = SparkIcons.LikeOutline,
        ),
        modifier = modifier,
        contentDescription = stringResource(
            if (isFavorite) R.string.favorite_remove else R.string.favorite_add,
        ),
    )
}
