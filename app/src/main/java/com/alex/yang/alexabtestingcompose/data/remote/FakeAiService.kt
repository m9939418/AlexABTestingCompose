package com.alex.yang.alexabtestingcompose.data.remote

import kotlinx.coroutines.delay
import javax.inject.Inject

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
class FakeAiService @Inject constructor() {
    suspend fun ask(prompt: String): String {
        delay(1200)
        return "這是 AI 回覆：$prompt"
    }
}