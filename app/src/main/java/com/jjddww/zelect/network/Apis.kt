package com.jjddww.zelect.network

import com.jjddww.zelect.network.model.HomeSduiApiResponse
import retrofit2.http.GET

interface Apis {

    @GET("api/home/sdui")
    suspend fun getHomeSdui(): HomeSduiApiResponse
}