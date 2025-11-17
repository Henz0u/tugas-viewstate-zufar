package com.example.tugaslogin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun LoginScreen(viewModel: LoginViewModel, navController: NavHostController) {
    val state = viewModel.loginState

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .width(300.dp)
                .height(300.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Login", modifier = Modifier.padding(bottom = 10.dp), fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                OutlinedTextField(value = state.username, onValueChange = { viewModel.updateUsername(it) }, label = { Text("Username") }, singleLine = true,)
                //OutlinedTextField(value = state.password, onValueChange = { viewModel.updatePassword(it) }, label = { Text("Password") })
                Button(onClick = {viewModel.login()
                    navController.navigate("dashboard")},
                    elevation = ButtonDefaults.buttonElevation(4.dp), modifier = Modifier.padding(top = 10.dp).width(280.dp), shape = RoundedCornerShape(4.dp)) { Text("Login") }
            }
        }
    }

}
