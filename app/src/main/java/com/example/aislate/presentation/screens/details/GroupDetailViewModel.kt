package com.example.aislate.presentation.screens.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aislate.domain.model.AITool
import com.example.aislate.domain.usecase.GetGroupByIdUseCase
import com.example.aislate.domain.usecase.GetToolsInGroupUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class GroupDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    getToolsUseCase: GetToolsInGroupUseCase,
    getGroupUseCase: GetGroupByIdUseCase
) : ViewModel() {

    private val groupId: Long = checkNotNull(savedStateHandle["groupId"])

    val tools: StateFlow<List<AITool>> = getToolsUseCase(groupId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val groupTitle: StateFlow<String> = getGroupUseCase(groupId)
        .map { it?.title ?: "Tools" }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "Tools")
}