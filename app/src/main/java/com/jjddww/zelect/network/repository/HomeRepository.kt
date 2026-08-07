package com.jjddww.zelect.network.repository

import com.jjddww.zelect.network.Apis
import com.jjddww.zelect.network.component.HomeComponent
import com.jjddww.zelect.network.mapper.HomeSduiMapper

class HomeRepository(
    private val homeApi: Apis,
    private val homeSduiMapper: HomeSduiMapper,
) {

    suspend fun getHomeComponents(): List<HomeComponent> {
        val response = homeApi.getHomeSdui()

        if (!response.success) {
            throw IllegalStateException(
                "홈 데이터를 불러오지 못했습니다.",
            )
        }

        return homeSduiMapper.map(response.data)
    }
}