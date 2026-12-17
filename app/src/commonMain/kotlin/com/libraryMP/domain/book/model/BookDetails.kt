package com.libraryMP.domain.book.model

sealed interface BookDetails {
    data class Physical(val pasteType: String, val string: String, val pages: Int) : BookDetails {}
    data class Digital(val typography: String, val type: String, val size: Float) : BookDetails {}
}