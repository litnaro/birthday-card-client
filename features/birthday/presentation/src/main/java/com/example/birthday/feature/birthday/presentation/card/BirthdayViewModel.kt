package com.example.birthday.feature.birthday.presentation.card

import android.net.Uri
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.birthday.feature.birthday.domain.CalculateAgeUseCase
import com.example.birthday.feature.birthday.domain.entities.Age
import com.example.birthday.feature.birthday.domain.entities.BirthdayInfo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class BirthdayViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    calculateAgeUseCase: CalculateAgeUseCase,
) : ViewModel() {

    data class UiState(
        val info: BirthdayInfo? = null,
        val age: Age? = null,
        val isLoading: Boolean = false,
        val error: Throwable? = null,
        val photoUri: String? = null,
    )

    private val args = BirthdayNavArgs.from(savedStateHandle)

    private val _uiState = MutableStateFlow(
        UiState(
            info = BirthdayInfo(
                name = args.name,
                dobMillis = args.dobMillis,
                theme = args.theme,
            ),
            age = calculateAgeUseCase(args.dobMillis),
        )
    )
    val uiState: StateFlow<UiState> = _uiState

    fun onPhotoSelected(uri: Uri) {
        _uiState.update { state ->
            state.copy(photoUri = uri.toString())
        }
    }
}