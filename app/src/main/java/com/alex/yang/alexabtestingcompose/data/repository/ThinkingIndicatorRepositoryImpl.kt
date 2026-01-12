package com.alex.yang.alexabtestingcompose.data.repository

import com.alex.yang.alexabtestingcompose.data.AnalyticsEventKeys
import com.alex.yang.alexabtestingcompose.data.AnalyticsParamKeys
import com.alex.yang.alexabtestingcompose.data.RemoteConfigKeys
import com.alex.yang.alexabtestingcompose.domain.repository.ThinkingIndicatorRepository
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Created by AlexYang on 2026/1/11.
 *
 *
 */
class ThinkingIndicatorRepositoryImpl @Inject constructor(
    private val remoteConfig: FirebaseRemoteConfig,
    private val analytics: FirebaseAnalytics
) : ThinkingIndicatorRepository {
    private val _showThinking =
        MutableStateFlow(remoteConfig.getBoolean(RemoteConfigKeys.SHOW_THINKING_INDICATOR))

    override val showThinkingIndicator: StateFlow<Boolean>
        get() = _showThinking.asStateFlow()

    override suspend fun refresh() {
        remoteConfig.fetchAndActivate().await()
        _showThinking.value = remoteConfig.getBoolean(RemoteConfigKeys.SHOW_THINKING_INDICATOR)
    }

    override fun requestStarted() {
        analytics.logEvent(AnalyticsEventKeys.AI_REQUEST_STARTED, null)
    }

    override fun responseShown(latencyMs: Long) {
        analytics.logEvent(AnalyticsEventKeys.AI_RESPONSE_SHOWN) {
            param(AnalyticsParamKeys.AI_RESPONSE_SHOWN, latencyMs)
        }
    }
}