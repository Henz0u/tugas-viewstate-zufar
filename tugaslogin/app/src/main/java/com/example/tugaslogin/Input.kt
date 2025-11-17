package com.example.tugaslogin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun InputScreen(viewModel: LoginViewModel, navController: NavHostController) {
    val state = viewModel.itemState
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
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
                Text("Add Data", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                OutlinedTextField(
                    value = state.name,
                    onValueChange = { viewModel.updateItemName(it) },
                    label = { Text("Name") },
                    singleLine = true,
                )
                OutlinedTextField(
                    value = state.quantity,
                    onValueChange = { viewModel.updateItemQuantity(it) },
                    label = { Text("Quantity") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                )
                Button(
                    onClick = {
                        val quantity = state.quantity.toIntOrNull() ?: 0
                        if (state.name.isNotEmpty() && quantity > 0) {
                            viewModel.addItem(state.name, quantity)
                            navController.popBackStack()
                        }
                    },
                    elevation = ButtonDefaults.buttonElevation(4.dp),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(4.dp),
                    enabled = state.name.isNotEmpty() && state.quantity.toIntOrNull() != null
                ) {
                    Text("Add")
                }
            }
        }
    }
}