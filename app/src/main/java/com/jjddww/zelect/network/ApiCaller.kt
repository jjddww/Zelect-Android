package com.jjddww.zelect.network

import kotlinx.coroutines.CancellationException
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiCaller @Inject constructor() {

    suspend operator fun <T> invoke(
        apiCall: suspend () -> T,
    ): ApiResult<T> {
        return try {
            ApiResult.Success(apiCall())
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: HttpException) {
            ApiResult.Error.Http(
                code = exception.code(),
                message = exception.message(),
                errorBody = exception.response()
                    ?.errorBody()
                    ?.string(),
            )
        } catch (exception: IOException) {
            ApiResult.Error.Network(exception)
        } catch (exception: Throwable) {
            ApiResult.Error.Unknown(exception)
        }
    }
}