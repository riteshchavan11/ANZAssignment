package com.example.anzassignment

import com.example.anzassignment.domain.usecase.UseCaseGetUserDetails
import com.example.anzassignment.domain.usecase.UseCaseGetUsers
import com.example.anzassignment.presentation.UsersViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UserViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var repository : FakeRepository
    private lateinit var usersViewModel: UsersViewModel

    @Before
    fun setup(){
        repository = FakeRepository()
        usersViewModel = UsersViewModel(
            UseCaseGetUsers(repository),
            UseCaseGetUserDetails(repository)
        )

    }

    @Test
    fun getUsers_success() = runTest {
        usersViewModel.getUsers()
        advanceUntilIdle()
        runCurrent()
        val state = usersViewModel.uiState.value
        assert(state.userList.isNotEmpty())

    }

    @Test
    fun getUsers_error() = runTest {
        repository.shouldReturnError = true
        usersViewModel.getUsers()
        advanceUntilIdle()

        val state = usersViewModel.uiState.value
        assert(state.error.isNotEmpty())

    }

    @Test
    fun getUserDetails_success() = runTest {
        usersViewModel.getUserDetails(1)
        advanceUntilIdle()

        val state = usersViewModel.uiState.value
        assert(state.userDetails?.id == 1)

    }

}