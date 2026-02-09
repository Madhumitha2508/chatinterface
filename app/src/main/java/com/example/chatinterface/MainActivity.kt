package com.example.chatinterface

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.chatinterface.repository.AuthRepository
import com.example.chatinterface.ui.auth.LoginScreen
import com.example.chatinterface.ui.auth.SignupScreen
import com.example.chatinterface.ui.chat.ChatListScreen
import com.example.chatinterface.ui.chat.ChatScreen
import com.example.chatinterface.ui.theme.ChatInterfaceTheme
import com.example.chatinterface.viewModel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChatInterfaceTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    ChatAppNavigation()
                }
            }
        }
    }
}

@Composable
fun ChatAppNavigation() {
    val navController = rememberNavController()
    val authRepository = remember { AuthRepository() }
    val startDestination = if (authRepository.isLoggedIn()) "chatList" else "signup"

    NavHost(navController = navController, startDestination = startDestination) {
        composable("signup") {
            val authViewModel: AuthViewModel = viewModel()
            SignupScreen(
                viewModel = authViewModel,
                onAuthSuccess = {
                    navController.navigate("chatList") {
                        popUpTo("signup") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate("login") {
                        popUpTo("signup") { inclusive = true }
                    }
                }
            )
        }
        
        composable("login") {
            val authViewModel: AuthViewModel = viewModel()
            LoginScreen(
                viewModel = authViewModel,
                onAuthSuccess = {
                    navController.navigate("chatList") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToSignup = {
                     navController.navigate("signup") {
                         popUpTo("login") { inclusive = true }
                     }
                }
            )
        }
        
        composable("chatList") {
            ChatListScreen(
                onChatClick = { chatId, chatName ->
                    navController.navigate("chatScreen/$chatId/$chatName")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("chatList") { inclusive = true }
                    }
                }
            )
        }
        
        composable("chatScreen/{chatId}/{chatName}") { backStackEntry ->
            val chatId = backStackEntry.arguments?.getString("chatId")
            val chatName = backStackEntry.arguments?.getString("chatName")
            ChatScreen(
                chatId = chatId,
                chatNameParam = chatName,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
