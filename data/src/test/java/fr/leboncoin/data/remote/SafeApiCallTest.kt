package fr.leboncoin.data.remote

import fr.leboncoin.domain.result.DataError
import fr.leboncoin.domain.result.DataResult
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

class SafeApiCallTest {

    @Test
    fun `successful call returns its value`() = runTest {
        val result = safeApiCall { 42 }

        assertEquals(DataResult.Success(42), result)
    }

    @Test
    fun `io exception maps to network error`() = runTest {
        val result = safeApiCall { throw IOException("no connection") }

        assertEquals(DataResult.Error(DataError.NETWORK), result)
    }

    @Test
    fun `http exception maps to server error`() = runTest {
        val result = safeApiCall { throw HttpException(Response.error<Unit>(500, "".toResponseBody())) }

        assertEquals(DataResult.Error(DataError.SERVER), result)
    }

    @Test
    fun `any other exception maps to unknown error`() = runTest {
        val result = safeApiCall { throw IllegalStateException("malformed payload") }

        assertEquals(DataResult.Error(DataError.UNKNOWN), result)
    }

    @Test
    fun `cancellation is rethrown instead of returned as an error`() = runTest {
        val thrown = runCatching {
            safeApiCall { throw CancellationException("cancelled") }
        }.exceptionOrNull()

        assertTrue(thrown is CancellationException)
    }
}
