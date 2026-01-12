package com.alex.yang.alexabtestingcompose.domain.repository

import kotlinx.coroutines.flow.StateFlow

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
interface ThinkingIndicatorRepository {
    val showThinkingIndicator: StateFlow<Boolean>
    suspend fun refresh()

    fun requestStarted()
    fun responseShown(latencyMs: Long)
}