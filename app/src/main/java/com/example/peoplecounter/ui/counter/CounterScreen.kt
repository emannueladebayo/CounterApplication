package com.example.peoplecounter.ui.counter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.peoplecounter.util.UiEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(
    onNavigate: (UiEvent.Navigate) -> Unit,
    viewModel: CounterViewModel = hiltViewModel()
) {
    val count by viewModel.count.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    var showSaveDialog by remember { mutableStateOf(false) }
    var collectionName by remember { mutableStateOf("") }

    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is UiEvent.Navigate -> onNavigate(event)
                is UiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(message = event.message)
                }
                else -> Unit
            }
        }
    }

    if (showSaveDialog) {
        AlertDialog(
            onDismissRequest = { showSaveDialog = false },
            title = { Text("Save Count") },
            text = {
                TextField(
                    value = collectionName,
                    onValueChange = { collectionName = it },
                    placeholder = { Text("Enter collection name") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.onEvent(CounterEvent.SaveCount(collectionName))
                        showSaveDialog = false
                        collectionName = ""
                    }
                ) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSaveDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("My Counter App") },
                actions = {
                    IconButton(onClick = { viewModel.onEvent(CounterEvent.OnHistoryClick) }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.List, contentDescription = "History")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = count.toString(),
                fontSize = 120.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(64.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { viewModel.onEvent(CounterEvent.Clear) },
                    modifier = Modifier
                        .height(56.dp)
                        .width(90.dp)
                ) {
                    Text(
                        text = "Clear",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    onClick = { viewModel.onEvent(CounterEvent.Decrement) },
                    modifier = Modifier.size(72.dp)
                ) {
                    Text("—", fontSize = 38.sp, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { viewModel.onEvent(CounterEvent.Increment) },
                    modifier = Modifier.size(72.dp)
                ) {
                    Text("+", fontSize = 42.sp, fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = { showSaveDialog = true },
                    modifier = Modifier
                        .height(56.dp)
                        .width(90.dp)
                ) {
                    Text("Save", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}