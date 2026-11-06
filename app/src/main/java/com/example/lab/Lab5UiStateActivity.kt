package com.example.lab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

data class Course(val id: Int, val title: String, val author: String)

sealed interface CourseUiState {
    data object Loading : CourseUiState
    data class Success(val list: List<Course>) : CourseUiState
    data class Error(val message: String) : CourseUiState
}

class Lab5UiStateActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CourseUiStateScreen(onBack = { finish() })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CourseUiStateScreen(onBack: () -> Unit = {}) {
    var uiState by remember { mutableStateOf<CourseUiState>(CourseUiState.Loading) }
    var reloadKey by remember { mutableStateOf(0) }

    LaunchedEffect(reloadKey) {
        uiState = CourseUiState.Loading
        delay(1200)
        uiState = if (reloadKey % 2 == 0) {
            CourseUiState.Success(
                listOf(
                    Course(1, "Android Kotlin cơ bản", "GV Dũng"),
                    Course(2, "Jetpack Compose", "GV Dũng"),
                    Course(3, "Material Design 3", "GV Dũng"),
                )
            )
        } else {
            CourseUiState.Error("Không tải được dữ liệu. Thử lại!")
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("UI State — Khóa học") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Quay lại"
                        )
                    }
                }
            )
        },
    ) { paddingValues ->
        when (val state = uiState) {
            is CourseUiState.Loading -> LoadingContent(paddingValues)
            is CourseUiState.Success -> SuccessContent(paddingValues, state.list) { reloadKey++ }
            is CourseUiState.Error -> ErrorContent(paddingValues, state.message) { reloadKey++ }
        }
    }
}

@Composable
private fun LoadingContent(padding: PaddingValues) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator()
            Text("Đang tải...", Modifier.padding(top = 12.dp))
        }
    }
}

@Composable
private fun SuccessContent(
    padding: PaddingValues,
    courses: List<Course>,
    onReload: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(courses, key = { it.id }) { course ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(course.title, style = MaterialTheme.typography.titleMedium)
                        Text(course.author, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
        Button(
            onClick = onReload,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Tải lại (để xem Error)")
        }
    }
}

@Composable
private fun ErrorContent(
    padding: PaddingValues,
    message: String,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(message, style = MaterialTheme.typography.titleMedium)
            Button(onClick = onRetry, modifier = Modifier.padding(top = 16.dp)) {
                Text("Thử lại")
            }
        }
    }
}