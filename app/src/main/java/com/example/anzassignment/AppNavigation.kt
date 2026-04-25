package com.example.anzassignment

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.anzassignment.presentation.UserDetailsScreen
import com.example.anzassignment.presentation.UserListScreen
import com.example.anzassignment.presentation.UsersViewModel

@Composable
fun AppNavigation(viewModel: UsersViewModel){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list"){
        composable("list"){

            UserListScreen(viewModel) {userId ->
                navController.navigate("details/$userId")
            }

        }

        composable("details/{userId}"){ data ->
            val userId = data.arguments?.getString("userId")?.toInt() ?: 0
            UserDetailsScreen(userId = userId,viewModel)
        }
    }

}