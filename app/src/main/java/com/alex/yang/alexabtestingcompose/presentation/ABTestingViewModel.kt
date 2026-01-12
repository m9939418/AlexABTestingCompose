package com.alex.yang.alexabtestingcompose.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alex.yang.alexabtestingcompose.domain.usecase.ObserveThinkingIndicatorUseCase
import com.alex.yang.alexabtestingcompose.domain.usecase.RefreshThinkingIndicatorUseCase
import com.alex.yang.alexabtestingcompose.domain.usecase.SendAiPromptUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
@HiltViewModel
class ABTestingViewModel @Inject constructor(
    private val sendAiPromptUseCase: SendAiPromptUseCase,
    private val refreshThinkingIndicatorUseCase: RefreshThinkingIndicatorUseCase,
    private val observeThinkingIndicatorUseCase: ObserveThinkingIndicatorUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            refreshThinkingIndicatorUseCase()

            observeThinkingIndicatorUseCase().collect { flag ->
                _uiState.update { it.copy(showThinking = flag) }
            }
        }
    }

    fun send(prompt: String) {
        if (prompt.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isWaiting = true, answer = "") }

            val result = sendAiPromptUseCase(prompt)

            _uiState.update {
                it.copy(isWaiting = false, answer = result)
            }
        }
    }

    data class UiState(
        val isWaiting: Boolean = false,
        val showThinking: Boolean = false,
        val answer: String = ""
    )
}