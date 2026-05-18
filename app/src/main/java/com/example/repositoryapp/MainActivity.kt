package com.example.repositoryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class User(
    val name: String
)

class UserRepository {

    fun getUser(): User {
        return User("Emiliia")
    }
}

class UserViewModel(
    private val repository: UserRepository
) {

    fun loadUser(): String {
        return repository.getUser().name
    }
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            MaterialTheme {

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {

                    UserScreen()
                }
            }
        }
    }
}

@Composable
fun UserScreen() {

    val repository = UserRepository()

    val viewModel = UserViewModel(repository)

    var userName by remember {
        mutableStateOf("No user loaded")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = userName,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                userName = viewModel.loadUser()
            }
        ) {

            Text("Load User")
        }
    }
}