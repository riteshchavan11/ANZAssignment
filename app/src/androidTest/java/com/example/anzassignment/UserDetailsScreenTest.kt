package com.example.anzassignment

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.anzassignment.domain.model.UserItem
import com.example.anzassignment.presentation.UiState
import com.example.anzassignment.presentation.UserDetailsContent
import com.example.anzassignment.presentation.UserListScreen
import com.example.anzassignment.presentation.UsersViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UserDetailsScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun showLoader_whenLoading(){
        val state = UiState(isLoading = true)
        composeTestRule.setContent {
            UserDetailsContent(state, innerPadding = PaddingValues(20.dp))
        }

        composeTestRule.onNodeWithTag("loader").assertExists()
    }

    @Test
    fun showError_whenErrorOccurs(){
        val state = UiState(isLoading = false, error = "Something went wrong while testing")
        composeTestRule.setContent {
            UserDetailsContent(state, innerPadding = PaddingValues(20.dp))
        }

        composeTestRule.onNodeWithTag("error").assertExists()
            .assertTextContains("Something went wrong while testing")
    }

    @Test
    fun showUserDetails_whenLoaded(){
        val user = UserItem(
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

        val state = UiState(userDetails = user)
        composeTestRule.setContent {
            UserDetailsContent(uiState = state,  innerPadding = PaddingValues(20.dp))
        }

        composeTestRule.onNodeWithText("Name : Ritesh")
            .assertExists()

        composeTestRule.onNodeWithText("User Email : test@test.com").assertExists()
    }


}