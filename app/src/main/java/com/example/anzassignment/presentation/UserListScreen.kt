package com.example.anzassignment.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.anzassignment.domain.model.UserItem

@Composable
fun UserListScreen(viewModel: UsersViewModel, onUserClick: (Int) -> Unit){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.getUsers()
    }

    Scaffold(modifier = Modifier.fillMaxSize(), containerColor = Color.Gray.copy(alpha = 0.4f)) { innerPadding ->

        UserListContent(
            uiState = uiState,
            innerPadding,
            onUserClick
        )


    }

}

@Composable
fun UserListContent(uiState: UiState, innerPadding: PaddingValues, onUserClick: (Int) -> Unit){
    when {
        uiState.isLoading -> {
            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize().testTag("loader"),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        uiState.error.isNotEmpty() -> {
            Box(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(uiState.error, modifier = Modifier.testTag("error"))
            }
        }

        uiState.userList.isNotEmpty() -> {
            LazyColumn(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize().testTag("user_list")
            ) {
                items(uiState.userList) { user ->
                    UserItemCard(
                        user = user,
                        onClick = {
                            print("User Id : ${user.id}")
                            onUserClick(user.id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun UserItemCard(user: UserItem, onClick:() -> Unit){
    Card(modifier = Modifier
        .padding(16.dp)
        .fillMaxWidth()
        .testTag("user_card_${user.id}")
        .clickable(
            onClick = { onClick() }
        ),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = Color.Gray,
            disabledContainerColor = Color.Gray.copy(alpha = 0.3f),
            disabledContentColor = Color.White.copy(alpha = 0.5f),
            contentColor = Color.White
        )) {
        Column(modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()) {
            Row()  {
                AsyncImage(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape),
                    model = user.photo,
                    contentDescription = "",
                )
                Spacer(Modifier.width(10.dp))
                Text(text = "Name : ${user.name}",modifier = Modifier.testTag("name_${user.id}"))
            }
            Spacer(Modifier.height(10.dp))
            Text(text = "User Name : ${user.username}",modifier = Modifier.testTag("username_${user.username}"))
        }
    }
}