package com.turis.lab.ui.state

import androidx.lifecycle.ViewModel
import com.turis.lab.data.DefaultNotificationRepository
import com.turis.lab.domain.model.AppNotification
import com.turis.lab.domain.model.NotificationType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class NotificationsUiState(
    val all: List<AppNotification> = emptyList(),
    val selected: NotificationType? = null
) {
    val visible: List<AppNotification>
        get() = selected?.let { t -> all.filter { it.type == t } } ?: all
}

class NotificationsViewModel(
    private val repo: DefaultNotificationRepository = DefaultNotificationRepository()
) : ViewModel() {

    private val _ui = MutableStateFlow(NotificationsUiState())
    val ui: StateFlow<NotificationsUiState> = _ui

    init { _ui.update { it.copy(all = repo.load()) } }

    fun onFilterClick(type: NotificationType) {
        _ui.update { state ->
            state.copy(selected = if (state.selected == type) null else type)
        }
    }
}
