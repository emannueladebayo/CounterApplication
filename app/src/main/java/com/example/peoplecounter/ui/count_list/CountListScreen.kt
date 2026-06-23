package com.example.peoplecounter.ui.count_list

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.peoplecounter.util.Routes
import com.example.peoplecounter.util.UiEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountListScreen(
    onNavigate: (UiEvent.Navigate) -> Unit,
    viewModel: CountListViewModel = hiltViewModel()
) {
    val counts = viewModel.counts.collectAsState()

    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collect { event ->
            when(event) {
                is UiEvent.Navigate -> onNavigate(event)
                else -> Unit
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Counter App") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.onEvent(CountListEvent.OnAddCountClick)
            }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Add Count")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(counts.value) { count ->
                CountItem(
                    count = count,
                    onEvent = viewModel::onEvent,
                    onEditClick = {
                        onNavigate(UiEvent.Navigate(Routes.ADD_EDIT_COUNT + "?countId=${count.id}"))
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )
            }
        }
    }
}