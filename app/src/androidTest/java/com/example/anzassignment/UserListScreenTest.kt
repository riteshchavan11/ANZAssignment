package com.example.anzassignment

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.anzassignment.domain.model.UserItem
import com.example.anzassignment.presentation.UiState
import com.example.anzassignment.presentation.UserDetailsContent
import com.example.anzassignment.presentation.UserListContent
import com.example.anzassignment.presentation.UserListScreen
import com.example.anzassignment.presentation.UsersViewModel
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UserListScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun showLoader_whenLoading(){
        val state = UiState(isLoading = true)
        composeTestRule.setContent {
            UserListContent(state, innerPadding = PaddingValues(20.dp), onUserClick = {})
        }

        composeTestRule.onNodeWithTag("loader").assertExists()

    }

    @Test
    fun showLoader_whenError(){
        val state = UiState(error = "Something went wrong while testing", isLoading = false)
        composeTestRule.setContent {
            UserListContent(state, innerPadding = PaddingValues(20.dp), onUserClick = {})
        }

        composeTestRule.onNodeWithTag("error").assertExists()
            .assertTextContains("wrong", substring = true)

    }


    @Test
    fun showUserList_whenDataLoaded(){
        val state = UiState(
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
                ),
                UserItem(
                    id = 2,
                    name = "Sample",
                    username = "sample123",
                    email = "testSample@test.com",
                    phone = "8888888880",
                    address = "Pune",
                    state = "MH",
                    country = "India",
                    zip = "412201",
                    company = "XYZ",
                    photo = ""
                )
            )
        )


       composeTestRule.setContent {
           UserListContent(
               uiState = state,
               innerPadding = PaddingValues(20.dp),
               onUserClick = {}
           )
       }

        composeTestRule.onNodeWithText("Name : Ritesh").assertExists()

        composeTestRule.onNodeWithText("User Name : ritesh123").assertExists()



    }


    @Test
    fun test_user_card_clicked(){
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

        var clickedUserId : Int? = null

        val state = UiState(userList = listOf(user))
        composeTestRule.setContent {
            UserListContent(uiState = state, innerPadding = PaddingValues(20.dp), onUserClick = {
                clickedUserId = it
            })
        }

        composeTestRule.onNodeWithTag("user_card_1").performClick()
        assert(clickedUserId == 1)

    }
}