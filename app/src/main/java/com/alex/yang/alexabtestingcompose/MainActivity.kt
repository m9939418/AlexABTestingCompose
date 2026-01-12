package com.alex.yang.alexabtestingcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alex.yang.alexabtestingcompose.presentation.ABTestingScreen
import com.alex.yang.alexabtestingcompose.presentation.ABTestingViewModel
import com.alex.yang.alexabtestingcompose.ui.theme.AlexABTestingComposeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AlexABTestingComposeTheme {
                val viewModel = hiltViewModel<ABTestingViewModel>()
                val state by viewModel.uiState.collectAsStateWithLifecycle()

                ABTestingScreen(
                    state = state,
                    onSendClick = { viewModel.send(it) }
                )
            }
        }
    }
}