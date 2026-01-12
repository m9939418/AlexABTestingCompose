# Android A/B Testing with Firebase (Remote Config + Analytics)

## 專案簡介

本專案是一個 **Android A/B Testing 示範專案**，使用 **Firebase Remote Config** 控制功能開關，並以 **Firebase Analytics** 追蹤用戶行為，完整展示：

> **Android + Jetpack Compose + Clean Architecture（Presentation / Domain / Data）**  
> **以 Firebase Remote Config 實現特性開關（Feature Toggle）+ Analytics 數據收集**

---

## Demo

本專案模擬一個 AI 問答場景，測試「思考指示器」對用戶體驗的影響：

**實驗設計**
* **Control Group**: 不顯示「思考中...」指示器
* **Treatment Group**: 顯示「思考中...」指示器
* **測量指標**: AI 回應延遲時間（latency_ms）

| 功能                    | 說明                                           |
|------------------------|------------------------------------------------|
| Remote Config 控制      | `show_thinking_indicator` 動態開關             |
| Analytics 追蹤          | `ai_request_started` / `ai_response_shown`     |
| UI 即時更新             | ViewModel 監聽 Remote Config 變化              |
| 模擬 AI 延遲            | FakeAiService 模擬 1.2 秒回應時間               |

---

## 專案特色

* ✅ 完整 A/B Testing 流程（Remote Config Fetch + Analytics Event）
* ✅ Clean Architecture 分層清楚
* ✅ UI 不直接操作 Firebase SDK
* ✅ 使用 **Flow / StateFlow** 驅動 Compose UI
* ✅ 支援即時更新實驗配置（無需重啟 App）
* ✅ 模組化設計，易於擴展到其他實驗場景

---

## 使用技術

* Kotlin
* Jetpack Compose（Material 3）
* Hilt Dependency Injection
* Coroutine / Flow / StateFlow
* Firebase Remote Config
* Firebase Analytics

```kotlin
// --- Firebase ---
implementation(platform("com.google.firebase:firebase-bom:34.7.0"))
implementation("com.google.firebase:firebase-config")
implementation("com.google.firebase:firebase-analytics")

// --- Coroutines for Play Services ---
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.10.2")
```

---

## 專案架構

```text
com.alex.yang.alexabtestingcompose
│
├── data
│   ├── remote
│   │   └── FakeAiService.kt
│   │
│   ├── repository
│   │   └── ThinkingIndicatorRepositoryImpl.kt
│   │
│   ├── AnalyticsEventKeys.kt
│   ├── AnalyticsParamKeys.kt
│   └── RemoteConfigKeys.kt
│
├── di
│   ├── FirebaseModule.kt
│   └── ThinkingIndicatorModule.kt
│
├── domain
│   ├── repository
│   │   └── ThinkingIndicatorRepository.kt
│   │
│   └── usecase
│       ├── ObserveThinkingIndicatorUseCase.kt
│       ├── RefreshThinkingIndicatorUseCase.kt
│       └── SendAiPromptUseCase.kt
│
├── presentation
│   ├── ABTestingScreen.kt
│   └── ABTestingViewModel.kt
│
├── App.kt
└── MainActivity.kt
```

---

## 架構設計原則

* **UI（Compose）不直接操作 Firebase SDK**
* **ViewModel 只負責狀態與事件，不處理 Remote Config 細節**
* **Repository 封裝 Firebase 行為**
* **Flow 作為唯一資料流方向**
* **Domain Model 為 UI 的唯一資料來源**

---

## 核心流程說明

### 1️⃣ App 啟動

1. `MainActivity` 啟動
2. `ChatViewModel` 初始化
3. 透過 `RefreshThinkingIndicatorUseCase` 從 Firebase 獲取最新配置
4. 透過 `ObserveThinkingIndicatorUseCase` 監聽 `show_thinking_indicator` 狀態
5. UI 根據 Remote Config 決定是否顯示思考指示器

---

### 2️⃣ 用戶發送問題

1. 使用者在 UI 輸入問題並點擊「送出」
2. ViewModel 呼叫 `SendAiPromptUseCase`
3. UseCase 執行：
    * 發送 `ai_request_started` 事件到 Analytics
    * 呼叫 `FakeAiService.ask()` 模擬 AI 處理
    * 計算延遲時間（latency）
    * 發送 `ai_response_shown` 事件（帶 latency_ms 參數）
4. ViewModel 更新 UI 狀態（顯示回答）

---

### 3️⃣ Remote Config 即時更新

1. Repository 在初始化時呼叫 `fetchAndActivate()`
2. 使用 `MutableStateFlow` 保存 `show_thinking_indicator` 狀態
3. ViewModel 透過 `ObserveThinkingIndicatorUseCase` 監聽變化
4. UI 即時響應配置變更（無需重啟）

---

## Firebase 配置說明

### 1. Firebase Console 設定

#### Remote Config
在 Firebase Console > Remote Config 中新增參數：

| Parameter Key              | Default Value | Description          |
|----------------------------|---------------|----------------------|
| `show_thinking_indicator`  | `false`       | 是否顯示思考指示器    |

#### Analytics Events
專案會自動記錄以下事件：

| Event Name              | Parameters       | Description          |
|-------------------------|------------------|----------------------|
| `ai_request_started`    | -                | AI 請求開始          |
| `ai_response_shown`     | `latency_ms`     | AI 回應完成（含延遲） |

---

### 2. 本地測試配置

在 `res/xml/remote_config_defaults.xml` 設定預設值：

```xml
<?xml version="1.0" encoding="utf-8"?>
<defaultsMap>
    <entry>
        <key>show_thinking_indicator</key>
        <value>false</value>
    </entry>
</defaultsMap>
```

---

### 3. Firebase 初始化

確保在 `app/google-services.json` 配置正確的 Firebase 專案。

---

## A/B Testing 實驗設計建議

### 實驗假設
**假設**: 顯示「思考中...」指示器可以降低用戶焦慮感，提升滿意度

### 測量指標
* **Primary Metric**: 用戶留存率、功能使用頻率
* **Secondary Metric**: AI 回應延遲分佈（latency_ms）
* **Guardrail Metric**: 崩潰率、錯誤率

### 分析方式
1. 在 Firebase Analytics 中建立 Audience（基於 `show_thinking_indicator` 參數）
2. 比較兩組用戶的行為差異
3. 使用統計檢定（t-test）判斷顯著性

---

## 程式碼關鍵設計

### Repository Pattern
```kotlin
class ThinkingIndicatorRepositoryImpl @Inject constructor(
    private val remoteConfig: FirebaseRemoteConfig,
    private val analytics: FirebaseAnalytics
) : ThinkingIndicatorRepository {
    private val _showThinking = MutableStateFlow(
        remoteConfig.getBoolean(RemoteConfigKeys.SHOW_THINKING_INDICATOR)
    )

    override val showThinkingIndicator: StateFlow<Boolean>
        get() = _showThinking.asStateFlow()

    override suspend fun refresh() {
        remoteConfig.fetchAndActivate().await()
        _showThinking.value = remoteConfig.getBoolean(RemoteConfigKeys.SHOW_THINKING_INDICATOR)
    }
}
```

### UseCase Pattern
```kotlin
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
```

---

## 未來擴充方向

* 🔹 整合真實的 AI API（如 OpenAI、Gemini）
* 🔹 支援多個實驗同時進行（Multi-variate Testing）
* 🔹 自動化實驗分析報告（Looker / BigQuery）
* 🔹 實驗結果可視化 Dashboard
* 🔹 Server-side A/B Testing（搭配後端實驗平台）
* 🔹 User Segmentation（依用戶屬性分組）

---

## Author

**Alex Yang**  
Senior Android Engineer  
GitHub: https://github.com/m9939418

---

## ⭐ 如果這個專案對你有幫助，歡迎給個 Star