package com.alex.yang.alexabtestingcompose.domain.usecase

import com.alex.yang.alexabtestingcompose.data.remote.FakeAiService
import com.alex.yang.alexabtestingcompose.domain.repository.ThinkingIndicatorRepository
import javax.inject.Inject

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
class SendAiPromptUseCase @Inject constructor(
    private val service: FakeAiService,
    private val repository: ThinkingIndicatorRepository
) {
    suspend operator fun invoke(prompt: String): String {
        repository.requestStarted()

        val start = System.currentTimeMillis()
        val result = service.ask(prompt)
        val latency = System.currentTimeMillis() - start

        repository.responseShown(latency)

        return result
    }
}