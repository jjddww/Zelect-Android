package com.jjddww.zelect.network.model

import com.google.gson.JsonObject

data class HomeSduiApiResponse(
    val success: Boolean,
    val data: HomeSduiResponseDto,
    val message: String?
)

data class HomeSduiResponseDto(
    val schemaVersion: String,
    val screenId: String,
    val components: List<HomeComponentDto>
)

data class HomeComponentDto(
    val id: String,
    val type: String,
    val variant: String?,
    val data: JsonObject
)