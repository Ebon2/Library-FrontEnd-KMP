package com.libraryMP.ui.book.common.state

sealed interface BookDetailsData {
    data class Physical(
        val pasteType: String = "",
        val dedicatory: String? = "",
        val pages: Int? = null,
    ): BookDetailsData

    data class Digital(
        val typography: String = "",
        val format: String = "",
        val sizeMb: Float? = null,
    ): BookDetailsData

    data object Empty: BookDetailsData
}