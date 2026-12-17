package com.libraryMP.domain.book.model

import kotlinx.datetime.LocalDate
import kotlin.uuid.Uuid

class PreviewBook(
    id: Uuid,
    title: String,
    author: String
) : Book(
    id = id,
    title = title,
    author = author,
    publicationDate = LocalDate(1,1,1),
    totalAccount = 0,
    activeLoans = 0,
    availableItems = 0,
)