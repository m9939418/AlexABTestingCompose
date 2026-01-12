package com.alex.yang.alexabtestingcompose.presentation

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.alex.yang.alexabtestingcompose.ui.theme.AlexABTestingComposeTheme

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
@Composable
fun ABTestingScreen(
    state: ABTestingViewModel.UiState,
    onSendClick: (String) -> Unit = {}
) {
    val textState = rememberTextFieldState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        Text(text = "Experiment name： thinking_indicator_onoff")

        Text(text = "Variants show_thinking_indicator: ${state.showThinking}")

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(text = "輸入問題") },
            state = textState
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = !state.isWaiting,
            onClick = { onSendClick(textState.text.toString()) }
        ) {
            Text(text = "送出")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (state.isWaiting && state.showThinking) {
            Text(
                text = "思考中…",
                modifier = Modifier.padding(8.dp)
            )
        }

        if (state.answer.isNotBlank()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = state.answer)
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    name = "Light Mode"
)
@Preview(
    showBackground = true,
    showSystemUi = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Dark Mode"
)
@Composable
fun ABTestingScreenPreview() {
    AlexABTestingComposeTheme {
        ABTestingScreen(
            state = ABTestingViewModel.UiState(
                isWaiting = true,
                showThinking = true,
                answer = "這是一個 AI 回答的範例。"
            )
        )
    }
}
