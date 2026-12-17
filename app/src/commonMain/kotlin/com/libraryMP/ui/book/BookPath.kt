package com.libraryMP.ui.book

import kotlinx.serialization.Serializable

object BookPath {
    @Serializable
    data object Search

    @Serializable
    data class Details(val bookId: String)

    @Serializable
    data object New

    @Serializable
    data class Update(val bookId: String)
}

