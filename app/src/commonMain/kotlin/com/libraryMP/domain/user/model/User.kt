package com.libraryMP.domain.user.model

import kotlin.uuid.Uuid

class User(
    val id: Uuid,
    val mail: String,
    val userName: String,
    val isAdmin: Boolean = false,
) {
}