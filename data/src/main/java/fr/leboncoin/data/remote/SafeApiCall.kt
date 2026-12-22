package fr.leboncoin.data.remote

import fr.leboncoin.domain.result.DataError
import fr.leboncoin.domain.result.DataResult
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Runs a network call and maps its outcome to a [DataResult].
 * Single place where network exceptions are translated, so repositories stay free of try/catch.
 */
suspend fun <T> safeApiCall(block: suspend () -> T): DataResult<T> =
    try {
        DataResult.Success(block())
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        DataResult.Error(DataError.NETWORK)
    } catch (e: HttpException) {
        DataResult.Error(DataError.SERVER)
    } catch (e: Exception) {
        DataResult.Error(DataError.UNKNOWN)
    }
