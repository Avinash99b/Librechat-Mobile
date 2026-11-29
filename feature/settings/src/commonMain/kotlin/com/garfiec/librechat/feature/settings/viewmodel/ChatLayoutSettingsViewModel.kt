package com.garfiec.librechat.feature.settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.garfiec.librechat.core.data.datastore.SettingsDataStore
import com.garfiec.librechat.core.model.preferences.ChatFontSize
import com.garfiec.librechat.core.model.preferences.ChatHeaderAlignment
import com.garfiec.librechat.core.model.preferences.ChatHeaderContent
import com.garfiec.librechat.core.model.preferences.MessageBubbleMode
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Backs the Chat appearance page: message layout, bubbles, avatars, text size and the title bar. */
class ChatLayoutSettingsViewModel(
    private val settingsDataStore: SettingsDataStore,
) : ViewModel() {

    val uiState: StateFlow<ChatLayoutSettingsUiState> = combine(
        settingsDataStore.chatLayoutStyle,
        combine(settingsDataStore.showBubbles, settingsDataStore.bubbleMode, ::Pair),
        settingsDataStore.showAvatars,
        settingsDataStore.chatFontSize,
        combine(settingsDataStore.chatHeaderContent, settingsDataStore.chatHeaderAlignment, ::Pair),
    ) { layoutStyle, (showBubbles, bubbleMode), showAvatars, fontSize, (headerContent, headerAlignment) ->
        ChatLayoutSettingsUiState(
            layoutStyle = layoutStyle,
            showBubbles = showBubbles,
            bubbleMode = bubbleMode,
            showAvatars = showAvatars,
            fontSize = fontSize,
            headerContent = headerContent,
            headerAlignment = headerAlignment,
        )
    }.stateIn(viewModelScope, SharingStarted.Eagerly, ChatLayoutSettingsUiState())

    fun setLayoutStyle(style: String) {
        viewModelScope.launch { settingsDataStore.setChatLayoutStyle(style) }
    }

    fun setShowBubbles(show: Boolean) {
        viewModelScope.launch { settingsDataStore.setShowBubbles(show) }
    }

    fun setBubbleMode(mode: MessageBubbleMode) {
        viewModelScope.launch { settingsDataStore.setBubbleMode(mode) }
    }

    fun setShowAvatars(show: Boolean) {
        viewModelScope.launch { settingsDataStore.setShowAvatars(show) }
    }

    fun setFontSize(size: ChatFontSize) {
        viewModelScope.launch { settingsDataStore.setChatFontSize(size) }
    }

    fun setHeaderContent(content: ChatHeaderContent) {
        viewModelScope.launch { settingsDataStore.setChatHeaderContent(content) }
    }

    fun setHeaderAlignment(alignment: ChatHeaderAlignment) {
        viewModelScope.launch { settingsDataStore.setChatHeaderAlignment(alignment) }
    }
}
