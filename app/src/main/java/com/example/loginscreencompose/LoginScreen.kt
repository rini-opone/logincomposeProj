package com.example.loginscreencompose

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.loginscreencompose.ui.theme.LoginScreenComposeTheme
import kotlinx.coroutines.launch


@Composable
fun Login(navController: NavController) {
    val context = LocalContext.current
    var username by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 100.dp)
                .padding(innerPadding),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
        )
        {
            Spacer(modifier = Modifier.height(24.dp))
            Image(
                painter = painterResource(id = R.drawable.profilepic),
                contentDescription = "Login Image",
                modifier = Modifier
                    .width(250.dp)
                    .height(150.dp)

            )
            TextField(
                value = username,
                onValueChange = {
                    username = it
                },
                label = { Text("username") },
                modifier = Modifier
                    .padding(vertical = 4.dp)
            )
            TextField(
                modifier = Modifier
                    .padding(2.dp),
                value = password,
                onValueChange = { value ->
                    password = value
                },
                label = { Text("password") },
                visualTransformation = PasswordVisualTransformation(),
            )
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, start = 65.dp, end = 65.dp),
                onClick = {
                    if(username.isBlank() || password.isEmpty()) {

                        Toast.makeText(context, "All field are required", Toast.LENGTH_LONG).show()
                    } else {
                        navController.navigate(Routes.details + "/$username")
                    }

                }) {
                Text("Login")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LoginScreenComposeTheme {
        Login(navController = NavController(LocalContext.current))
    }
}
