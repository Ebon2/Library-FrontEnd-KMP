package com.libraryMP.util

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException
import kotlin.uuid.Uuid

fun String?.toUuid(): Uuid? = runCatching {
    this ?: return null
    Uuid.parse(this)
}.getOrNull()

fun String.forceUuid(): Uuid = Uuid.parse(this)


suspend inline fun <T> runCatchingIO(
    dispatcher: CoroutineDispatcher = Dispatchers.IO,
    crossinline block: suspend () -> T
): Result<T> = withContext(dispatcher) {
    runCatching { block() }
        .onFailure { if (it is CancellationException) throw it }
}