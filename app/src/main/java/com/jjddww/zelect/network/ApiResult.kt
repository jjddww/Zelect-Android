package com.jjddww.zelect.network

import java.io.IOException

sealed interface ApiResult<out T> {

    data class Success<T>(
        val data: T,
    ) : ApiResult<T>

    sealed interface Error : ApiResult<Nothing> {

        data class Http(
            val code: Int,
            val message: String?,
            val errorBody: String?,
        ) : Error

        data class Network(
            val exception: IOException,
        ) : Error

        data class Api(
            val message: String,
        ) : Error

        data class Unknown(
            val exception: Throwable,
        ) : Error
    }
}

inline fun <T, R> ApiResult<T>.map(
    transform: (T) -> R,
): ApiResult<R> {
    return when (this) {
        is ApiResult.Success -> ApiResult.Success(transform(data))
        is ApiResult.Error -> this
    }
}