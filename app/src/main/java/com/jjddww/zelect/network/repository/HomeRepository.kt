package com.jjddww.zelect.network.repository

import com.jjddww.zelect.network.ApiCaller
import com.jjddww.zelect.network.ApiResult
import com.jjddww.zelect.network.Apis
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepository @Inject constructor(
    private val homeApi: Apis,
    private val apiCaller: ApiCaller,
) {
}