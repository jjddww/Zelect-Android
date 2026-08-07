package com.jjddww.zelect.network.component

import com.jjddww.zelect.network.model.ExhibitionItemDto
import com.jjddww.zelect.network.model.ProductItemDto

sealed interface HomeComponent {

    val id: String

    data class Exhibition(
        override val id: String,
        val title: String,
        val items: List<ExhibitionItemDto>,
    ) : HomeComponent

    data class ProductList(
        override val id: String,
        val variant: ProductListVariant,
        val title: String,
        val products: List<ProductItemDto>,
    ) : HomeComponent
}

enum class ProductListVariant {
    PERSONALIZED,
    RANKING,
    NEW,
}