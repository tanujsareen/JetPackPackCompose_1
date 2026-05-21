package com.example.helloworldwithjetpack.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.helloworldwithjetpack.viewmodel.HomeViewModel

@Composable
fun HomePage(modifier: Modifier = Modifier, viewModel: HomeViewModel) {

    val userData = viewModel.userData.observeAsState()
    val isLoading = viewModel.isLoading.observeAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(onClick = { viewModel.getUserData() }) { Text(text = "Fetch User Data") }

        if (isLoading.value == true) {
            CircularProgressIndicator()
        } else {
            userData.value?.let { data ->
                Text(text = "Name: ${data.name}")
                Text(text = "Email: ${data.email}")
                Text(text = "Age: ${data.age}")
            }
        }

    }
}