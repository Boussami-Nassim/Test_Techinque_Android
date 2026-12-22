package fr.leboncoin.androidrecruitmenttestapp.ui.component

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.res.stringResource
import com.adevinta.spark.components.snackbars.SnackbarHostState
import fr.leboncoin.androidrecruitmenttestapp.R
import fr.leboncoin.domain.result.DataError

/**
 * Shows [error] in the screen's snackbar with a Retry action, then calls [onShown] so the
 * ViewModel can clear it. Shared by every screen to keep error messages consistent.
 */
@Composable
fun DataErrorSnackbarEffect(
    error: DataError?,
    hostState: SnackbarHostState,
    onRetry: () -> Unit,
    onShown: () -> Unit,
) {
    if (error == null) return

    val message = stringResource(error.toMessageRes())
    val actionLabel = stringResource(R.string.action_retry)
    val currentOnRetry by rememberUpdatedState(onRetry)
    val currentOnShown by rememberUpdatedState(onShown)

    LaunchedEffect(error, hostState) {
        val result = hostState.showSnackbar(
            message = message,
            actionLabel = actionLabel,
            duration = SnackbarDuration.Long,
        )
        currentOnShown()
        if (result == SnackbarResult.ActionPerformed) currentOnRetry()
    }
}
