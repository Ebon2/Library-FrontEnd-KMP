package com.libraryMP.ui.book.common.state

import com.libraryMP.ui.common.status.Status
import io.ktor.client.utils.EmptyContent.status
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.uuid.Uuid

data class BookModifiableState(
    val id: String? = null,
    val title: String = "",
    val author: String = "",
    val year: Int? = null,
    val month: Int? = null,
    val day: Int? = null,
    val totalAccount: Int? = null,
    val bookDetailsData: BookDetailsData = BookDetailsData.Empty,
) {

    private fun comproveDetails(): Boolean = when (val stt = bookDetailsData) {
        is BookDetailsData.Empty -> false
        is BookDetailsData.Digital -> (stt.sizeMb ?: 0f) > 0f && stt.format.isNotEmpty() && stt.typography.isNotEmpty()
        is BookDetailsData.Physical -> (stt.pages ?: 0) > 0 && stt.pasteType.isNotEmpty()
    }
    val validDate: LocalDate?
        get() {
            val y = year ?: return null
            val m = month ?: return null
            val d = day ?: return null
            return runCatching { LocalDate(y, m, d) }.getOrNull()
        }

    val isButtonEnabled: Boolean
        get() = title.isNotBlank() &&
                author.isNotBlank() &&
                validDate != null &&
                comproveDetails()
}
