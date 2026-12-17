package com.libraryMP.ui.common.status

data class BaseStatus<T>(
    val status: Status = Status.Idle,
    val data: T
){
    fun setIdle() = copy(status = Status.Idle)
    fun setError(msg: String?) = copy(
        status = Status.Err(err = msg)
    )

    fun setData(data: T) = copy(
        data = data
    )
    fun setLoading() = copy(status = Status.Loading)

}