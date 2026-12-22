package fr.leboncoin.domain.result

/**
 * Outcome of a data-layer operation. Callers handle both cases explicitly
 */
sealed interface DataResult<out T> {
    data class Success<T>(val data: T) : DataResult<T>
    data class Error(val error: DataError) : DataResult<Nothing>
}

/** Typed failure reasons exposed by the data layer. */
enum class DataError {
    /** No connection, DNS failure, timeout. */
    NETWORK,

    /** The server answered with a non-2xx status. */
    SERVER,

    /** The requested item isn't stored locally (e.g. removed by a refresh). */
    NOT_FOUND,

    /** Anything else (e.g. malformed payload). */
    UNKNOWN,
}
