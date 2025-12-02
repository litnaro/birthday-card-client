package com.example.birthday.feature.birthday.presentation.connection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.birthday.core.essentials.Container
import com.example.birthday.feature.birthday.domain.GetBirthdayInfoUseCase
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import com.example.birthday.feature.birthday.domain.entities.ConnectionConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ConnectionViewModel @Inject constructor(
    private val getBirthdayInfoUseCase: GetBirthdayInfoUseCase
) : ViewModel() {

    data class UiState(
        val isLoading: Boolean = false,
        val errorMessage: String? = null
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    private val _onSuccess = MutableSharedFlow<BirthdayInfo>()
    val onSuccess: SharedFlow<BirthdayInfo> = _onSuccess

    fun connect(config: ConnectionConfig) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            when (val result = getBirthdayInfoUseCase(config)) {
                is Container.Success -> {
                    _uiState.update { it.copy(isLoading = false) }
                    val info = result.value
                    if (info != null) {
                        _onSuccess.emit(info)
                    } else {
                        _uiState.update { it.copy(errorMessage = "No birthday data") }
                    }
                }

                is Container.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = result.exception.message
                        )
                    }
                }

                Container.Pending -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    fun onErrorShown() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}