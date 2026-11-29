package com.garfiec.librechat.feature.settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.garfiec.librechat.core.data.datastore.AppPreferences
import com.garfiec.librechat.core.data.datastore.PreferenceStore
import com.garfiec.librechat.core.data.datastore.ThemeDataStore
import com.garfiec.librechat.core.model.preferences.ThemeMode
import com.garfiec.librechat.core.model.ui.UiStyle
import com.garfiec.librechat.core.ui.theme.glassCapability
import com.garfiec.librechat.core.ui.theme.platformDefaultUiStyle
import com.garfiec.librechat.core.ui.theme.supportsDynamicColor
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Backs the Appearance page and the General tab's summary row of it: theme, interface style,
 * the server's colours or Switchboard's, accent colour, wallpaper colours and AMOLED black. Reads
 * and writes [ThemeDataStore] and the AMOLED preference in [PreferenceStore].
 */
class AppearanceSettingsViewModel(
    private val themeDataStore: ThemeDataStore,
    private val preferenceStore: PreferenceStore,
) : ViewModel() {

    // Constant per device; queried once, as the theme does (on iOS it asks the OS version and
    // accessibility settings).
    private val dynamicColorSupported = supportsDynamicColor()
    private val glassCapability = glassCapability()

    val uiState: StateFlow<AppearanceSettingsUiState> = combine(
        themeDataStore.themeMode,
        themeDataStore.uiStyle,
        themeDataStore.accentColor,
        themeDataStore.useDynamicColor,
        combine(
            themeDataStore.serverTheme,
            preferenceStore.observe(AppPreferences.AmoledBlack),
            ::Pair,
        ),
    ) { themeMode, uiStyle, accent, dynamic, (serverTheme, amoledBlack) ->
        AppearanceSettingsUiState(
            themeMode = themeMode,
            uiStyle = uiStyle ?: platformDefaultUiStyle(),
            accentColor = accent,
            useDynamicColor = dynamic,
            dynamicColorSupported = dynamicColorSupported,
            glassCapability = glassCapability,
            serverTheme = serverTheme,
            amoledBlack = amoledBlack,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        AppearanceSettingsUiState(
            uiStyle = platformDefaultUiStyle(),
            dynamicColorSupported = dynamicColorSupported,
            glassCapability = glassCapability,
        ),
    )

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { themeDataStore.setThemeMode(mode) }
    }

    fun setAccentColor(argb: Int) {
        viewModelScope.launch { themeDataStore.setAccentColor(argb) }
    }

    /** The server's colours (true) or Switchboard's, for the server whose theme is shown; nothing when it sets none. */
    fun setUseServerTheme(enabled: Boolean) {
        val serverId = uiState.value.serverTheme?.serverId ?: return
        viewModelScope.launch { themeDataStore.setUseServerTheme(serverId, enabled) }
    }

    fun setUseDynamicColor(enabled: Boolean) {
        viewModelScope.launch { themeDataStore.setUseDynamicColor(enabled) }
    }

    /** Pure black surfaces in the dark theme; the app roots read this same preference to paint it. */
    fun setAmoledBlack(enabled: Boolean) {
        viewModelScope.launch { preferenceStore.set(AppPreferences.AmoledBlack, enabled) }
    }

    /**
     * Choosing the platform default clears the stored value instead of writing it, so the user keeps
     * following the OS idiom rather than being pinned to whatever that idiom was when they chose it.
     */
    fun setUiStyle(style: UiStyle) {
        viewModelScope.launch { themeDataStore.setUiStyle(style.takeIf { it != platformDefaultUiStyle() }) }
    }
}
