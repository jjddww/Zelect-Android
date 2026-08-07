package com.jjddww.zelect.network.model

data class ExhibitionDataDto(
    val title: String,
    val items: List<ExhibitionItemDto>,
)

data class ExhibitionItemDto(
    val id: Long,
    val title: String,
    val bannerImageUrl: String,
    val startAt: String,
    val endAt: String,
    val action: ActionDto,
)

data class ProductListDataDto(
    val title: String,
    val products: List<ProductItemDto>,
)

data class ProductItemDto(
    val id: Long,
    val name: String,
    val thumbnail: String,
    val price: Int,
    val discountRate: Int?,
    val rank: Int?,
    val action: ActionDto,
)

data class ActionDto(
    val type: String,
    val payload: Map<String, Any>,
)