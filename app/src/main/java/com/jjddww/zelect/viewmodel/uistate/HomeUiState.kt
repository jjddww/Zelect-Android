package com.jjddww.zelect.viewmodel.uistate

import com.jjddww.zelect.network.component.HomeComponent

sealed interface HomeUiState {

    data object Loading : HomeUiState

    data class Success(
        val components: List<HomeComponent>,
    ) : HomeUiState

    data class Error(
        val message: String,
    ) : HomeUiState
}