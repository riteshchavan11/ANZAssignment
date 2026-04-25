package com.example.anzassignment

import com.example.anzassignment.domain.model.UserItem
import com.example.anzassignment.presentation.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FakeUserViewModel : UserViewModelContract {

    private val _state = MutableStateFlow(
        UiState(
            userList = listOf(
                UserItem(
                    id = 1,
                    name = "Ritesh",
                    username = "ritesh123",
                    email = "test@test.com",
                    phone = "1234567890",
                    address = "Pune",
                    state = "MH",
                    country = "India",
                    zip = "411001",
                    company = "ABC",
                    photo = ""
                )
            )
        )
    )

    override val state: StateFlow<UiState> = _state
}