package com.libraryMP.domain.book.model

import kotlinx.datetime.LocalDate
import kotlin.uuid.Uuid

sealed class Book(
    val id: Uuid,
    val title: String,
    val author: String,
    val publicationDate: LocalDate,
    val totalAccount: Int,
    val activeLoans: Int,
    val availableItems: Int,
)