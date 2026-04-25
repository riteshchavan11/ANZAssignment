package com.example.anzassignment.presentation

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

@Composable
fun UserDetailsScreen(userId:Int, viewModel: UsersViewModel){

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(userId) {
        viewModel.getUserDetails(userId)
    }

    Scaffold(modifier = Modifier.fillMaxSize(), containerColor = Color.Gray.copy(alpha = 0.4f)) { innerPadding ->
        UserDetailsContent(uiState,innerPadding)
    }



}

@Composable
fun UserDetailsContent(uiState: UiState, innerPadding: PaddingValues){
    when{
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

        uiState.userDetails != null ->{
            val user = uiState.userDetails
            Box(modifier = Modifier
                .padding(innerPadding)
                .fillMaxWidth()){
                Card(modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                    colors = androidx.compose.material3.CardDefaults.cardColors(
                        containerColor = Color.Gray,
                        disabledContainerColor = Color.Gray.copy(alpha = 0.3f),
                        disabledContentColor = Color.White.copy(alpha = 0.5f),
                        contentColor = Color.White
                    )) {


                    Column(modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()) {
                        Text(text = "Id : ${user.id}", modifier = Modifier.testTag("id"))
                        Spacer(Modifier.height(10.dp))
                        Row()  {
                            AsyncImage(
                                modifier = Modifier.size(40.dp).clip(CircleShape).testTag("photo"),
                                model = user.photo,
                                contentDescription = "",
                            )
                            Spacer(Modifier.width(10.dp))
                            Text(text = "Name : ${user.name}", modifier = Modifier.testTag("name"))
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(text = "User Name : ${user.username}", modifier = Modifier.testTag("username"))
                        Spacer(Modifier.height(10.dp))
                        Text(text = "User Email : ${user.email}", modifier = Modifier.testTag("email"))
                        Spacer(Modifier.height(10.dp))
                        Text(text = "User Phone : ${user.phone}", modifier = Modifier.testTag("phone"))
                        Spacer(Modifier.height(10.dp))
                        Text(text = "User Company : ${user.company}", modifier = Modifier.testTag("company"))
                        Spacer(Modifier.height(10.dp))
                        Text(text = "User Address : ${user.address}", modifier = Modifier.testTag("address"))
                        Spacer(Modifier.height(10.dp))
                        Text(text = "User State : ${user.state}", modifier = Modifier.testTag("state"))
                        Spacer(Modifier.height(10.dp))
                        Text(text = "User Country : ${user.country}", modifier = Modifier.testTag("country"))
                        Spacer(Modifier.height(10.dp))
                        Text(text = "User Zip : ${user.zip}", modifier = Modifier.testTag("zip"))
                    }
                }
            }

        }
    }
}