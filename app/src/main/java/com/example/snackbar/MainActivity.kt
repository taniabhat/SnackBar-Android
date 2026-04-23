package com.example.snackbar

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginwithSnackbarExpintent()
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginwithSnackbarExpintent() {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.login_title)) })
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { paddingValues ->
        Column(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .padding(16.dp),
            verticalArrangement = Arrangement.Center) {
            OutlinedTextField(value = username,
                onValueChange = {username=it},
                label = {Text(stringResource(R.string.username))},
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(value = password,
                onValueChange = {password = it},
                label = {Text(stringResource(R.string.password))},
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick ={
                if (username.isEmpty() || password.isEmpty()){
                    scope.launch {
                        snackbarHostState.showSnackbar("Please fill all fields")
                    }
                }else{
                    val intent = Intent(context, HomeActivity::class.java)
                    intent.putExtra("username", username)
                    intent.putExtra("password",password)
                    context.startActivity(intent)
                }
            }, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.login_button))
            }
        }
    }
}