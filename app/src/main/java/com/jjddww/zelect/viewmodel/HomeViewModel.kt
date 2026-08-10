package com.jjddww.zelect.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jjddww.zelect.network.ApiResult
import com.jjddww.zelect.network.repository.HomeRepository
import com.jjddww.zelect.viewmodel.uistate.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val homeRepository: HomeRepository,
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<HomeUiState>(HomeUiState.Loading)

    val uiState: StateFlow<HomeUiState> =
        _uiState.asStateFlow()

    init {
        loadHome()
    }

    fun loadHome() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading

            _uiState.value = when (
                val result = homeRepository.getHomeComponents()
            ) {
                is ApiResult.Success -> {
                    HomeUiState.Success(result.data)
                }

                is ApiResult.Error.Http -> {
                    HomeUiState.Error(
                        "서버 오류가 발생했습니다. (${result.code})",
                    )
                }

                is ApiResult.Error.Network -> {
                    HomeUiState.Error(
                        "네트워크 연결을 확인해주세요.",
                    )
                }

                is ApiResult.Error.Api -> {
                    HomeUiState.Error(result.message)
                }

                is ApiResult.Error.Unknown -> {
                    HomeUiState.Error(
                        result.exception.message
                            ?: "알 수 없는 오류가 발생했습니다.",
                    )
                }
            }
        }
    }
}