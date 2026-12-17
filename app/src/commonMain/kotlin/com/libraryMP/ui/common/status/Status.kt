package com.libraryMP.ui.common.status

sealed interface Status {
    data class Err(val err: String?): Status
    data object Loading: Status
    data object Idle: Status
}