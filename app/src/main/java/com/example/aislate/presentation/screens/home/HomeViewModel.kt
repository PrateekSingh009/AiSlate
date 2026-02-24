package com.example.aislate.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aislate.domain.model.GroupWithTools
import com.example.aislate.domain.usecase.GetGroupsWithToolsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    getGroupsUseCase: GetGroupsWithToolsUseCase
) : ViewModel() {

    val groups: StateFlow<List<GroupWithTools>> = getGroupsUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())
}