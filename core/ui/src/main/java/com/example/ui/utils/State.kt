package com.example.ui.utils

sealed class MutationState<out T> {
    data object Idle : MutationState<Nothing>()
    data object Pending : MutationState<Nothing>()
    data class Success<out T>(val data: T) : MutationState<T>()
    data class Error(val error: Throwable) : MutationState<Nothing>()
}

sealed class QueryState<out T> {
    data class Initial<out T>(val initial: T? = null) : QueryState<T>()
    data object Loading : QueryState<Nothing>()
    data class Success<out T>(val data: T) : QueryState<T>()
    data class Error(val error: Throwable) : QueryState<Nothing>()
}