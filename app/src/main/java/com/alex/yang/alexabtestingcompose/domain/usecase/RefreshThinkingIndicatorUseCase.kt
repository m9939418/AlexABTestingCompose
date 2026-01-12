package com.alex.yang.alexabtestingcompose.domain.usecase

import com.alex.yang.alexabtestingcompose.domain.repository.ThinkingIndicatorRepository
import javax.inject.Inject

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
class RefreshThinkingIndicatorUseCase @Inject constructor(
    private val repository: ThinkingIndicatorRepository
) {
    suspend operator fun invoke() {
        repository.refresh()
    }
}