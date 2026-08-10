package com.jjddww.zelect.network.mapper
import com.google.gson.Gson

import com.jjddww.zelect.network.component.HomeComponent
import com.jjddww.zelect.network.component.ProductListVariant
import com.jjddww.zelect.network.model.ExhibitionDataDto
import com.jjddww.zelect.network.model.HomeComponentDto
import com.jjddww.zelect.network.model.HomeSduiResponseDto
import com.jjddww.zelect.network.model.ProductListDataDto
import javax.inject.Inject

class HomeSduiMapper @Inject constructor(
    private val gson: Gson,
) {

    fun map(
        response: HomeSduiResponseDto,
    ): List<HomeComponent> {
        return response.components.mapNotNull { component ->
            mapComponent(component)
        }
    }

    private fun mapComponent(
        component: HomeComponentDto,
    ): HomeComponent? {
        return when (component.type) {
            "exhibitions" -> {
                val data = gson.fromJson(
                    component.data,
                    ExhibitionDataDto::class.java,
                )

                HomeComponent.Exhibition(
                    id = component.id,
                    title = data.title,
                    items = data.items,
                )
            }

            "products" -> {
                val data = gson.fromJson(
                    component.data,
                    ProductListDataDto::class.java,
                )

                HomeComponent.ProductList(
                    id = component.id,
                    variant = component.variant.toVariant(),
                    title = data.title,
                    products = data.products,
                )
            }

            else -> error("지원하지 않는 홈 컴포넌트 타입: ${component.type}")
        }
    }

    private fun String?.toVariant(): ProductListVariant {
        return when (this) {
            "personalized" -> {
                ProductListVariant.PERSONALIZED
            }

            "ranking" -> {
                ProductListVariant.RANKING
            }

            "new" -> {
                ProductListVariant.NEW
            }

            else -> {
                ProductListVariant.NEW
            }
        }
    }
}