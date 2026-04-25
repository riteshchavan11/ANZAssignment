package com.example.anzassignment.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anzassignment.domain.model.UserItem
import com.example.anzassignment.domain.repository.UserRepository
import com.example.anzassignment.domain.usecase.UseCaseGetUserDetails
import com.example.anzassignment.domain.usecase.UseCaseGetUsers
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update


@HiltViewModel
class UsersViewModel @Inject constructor(private val useCaseGetUsers: UseCaseGetUsers,
    private val useCaseGetUsersDetails : UseCaseGetUserDetails ) : ViewModel() {

//    private val useCaseGetUsers by lazy { UseCaseGetUsers() }
//    private val useCaseGetUsersDetails by lazy { UseCaseGetUserDetails }
    private var _uiState = MutableStateFlow<UiState>(UiState())
    var uiState = _uiState.asStateFlow()


    fun getUsers(){
        useCaseGetUsers().onStart {
            _uiState.update { it.copy(isLoading = true) }
        }.onEach { result ->
            if(result.isSuccess){
                _uiState.update { it.copy(isLoading = false,userList = result.getOrDefault(emptyList())) }

            }else{
                _uiState.update { it.copy(isLoading = false,error = result.exceptionOrNull()?.message.toString()) }
            }
        }.catch { error ->
            _uiState.update { it.copy(isLoading = false,error = error.message.toString()) }
        }.launchIn(viewModelScope)
    }

    fun getUserDetails(userId:Int){
        useCaseGetUsersDetails(userId).onStart {
            _uiState.update { it.copy(isLoading = true) }
        }.onEach { result->
            if(result.isSuccess){
                _uiState.update{ it.copy(isLoading = false, userDetails = result.getOrDefault(UserItem(
                    id = 0, address = "", company = "", photo = "", name = "", zip = "", state = "", phone = "", email = "", country = "", username = ""
                )))
                }
            }else{
                _uiState.update { it.copy(isLoading = false,error = result.exceptionOrNull()?.message.toString()) }
            }
        }.catch { error ->
            _uiState.update { it.copy(isLoading = false,error = error.message.toString()) }
        }.launchIn(viewModelScope)
    }
}

data class UiState(
    val isLoading : Boolean = false,
    val error : String = "",
    val userDetails : UserItem? = null,
    val userList : List<UserItem> = emptyList()
)