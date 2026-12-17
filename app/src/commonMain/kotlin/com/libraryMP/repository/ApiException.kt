package com.libraryMP.repository

import com.libraryMP.model.ErrorResponse

class ApiException (
    val errorResponse: ErrorResponse
): Exception(errorResponse.message)