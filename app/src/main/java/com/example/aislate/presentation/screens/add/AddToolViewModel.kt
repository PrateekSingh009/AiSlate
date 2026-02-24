package com.example.aislate.presentation.screens.add

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aislate.domain.usecase.AddToolUseCase
import com.example.aislate.domain.usecase.GetGroupsWithToolsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddToolViewModel @Inject constructor(
    private val addToolUseCase: AddToolUseCase,
    getGroupsUseCase: GetGroupsWithToolsUseCase
) : ViewModel() {

    val groups = getGroupsUseCase()
        .map { it.map { g -> g.group } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun addTool(
        name: String,
        website: String,
        groupId: Long?,
        newGroupName: String?,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            addToolUseCase(name, website, groupId, newGroupName)
                .onSuccess {
                    _error.value = null
                    onSuccess()
                }
                .onFailure { _error.value = it.message }
        }
    }
}