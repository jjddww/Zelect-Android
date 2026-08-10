package com.jjddww.zelect.network.repository

import com.jjddww.zelect.network.ApiCaller
import com.jjddww.zelect.network.ApiResult
import com.jjddww.zelect.network.Apis
import com.jjddww.zelect.network.component.HomeComponent
import com.jjddww.zelect.network.mapper.HomeSduiMapper
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepository @Inject constructor(
    private val homeApi: Apis,
    private val apiCaller: ApiCaller,
    private val homeSduiMapper: HomeSduiMapper,
) {

    suspend fun getHomeComponents(): ApiResult<List<HomeComponent>> {
        return when (
            val result = apiCaller {
                homeApi.getHomeSdui()
            }
        ) {
            is ApiResult.Success -> {
                val response = result.data

                if (response.success) {
                    ApiResult.Success(
                        homeSduiMapper.map(response.data),
                    )
                } else {
                    ApiResult.Error.Api(
                        message = "홈 데이터를 불러오지 못했습니다.",
                    )
                }
            }

            is ApiResult.Error -> result
        }
    }
}