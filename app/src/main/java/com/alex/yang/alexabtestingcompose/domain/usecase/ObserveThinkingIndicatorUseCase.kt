package com.alex.yang.alexabtestingcompose.domain.usecase

import com.alex.yang.alexabtestingcompose.domain.repository.ThinkingIndicatorRepository
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
class ObserveThinkingIndicatorUseCase @Inject constructor(
    private val repository: ThinkingIndicatorRepository
) {
    operator fun invoke(): StateFlow<Boolean> = repository.showThinkingIndicator
}