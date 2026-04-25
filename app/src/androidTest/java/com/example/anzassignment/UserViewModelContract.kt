package com.example.anzassignment

import com.example.anzassignment.presentation.UiState
import kotlinx.coroutines.flow.StateFlow

interface UserViewModelContract {
    val state : StateFlow<UiState>
}