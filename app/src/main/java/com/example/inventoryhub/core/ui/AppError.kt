package com.example.inventoryhub.core.ui

sealed class AppError {
    object Network : AppError()
    object Unauthorized : AppError()
    data class Validation(val message: String) : AppError()
    data class Unknown(val message: String? = null) : AppError()
    object ServerError : AppError()
}