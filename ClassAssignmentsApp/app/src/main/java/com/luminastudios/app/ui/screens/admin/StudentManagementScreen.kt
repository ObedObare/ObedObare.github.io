package com.luminastudios.app.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.luminastudios.app.data.local.StudentDatabaseHelper
import com.luminastudios.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentManagementScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val dbHelper = remember { StudentDatabaseHelper(context) }
    var students by remember { mutableStateOf(listOf<Student>()) }
    var showAddDialog by remember { mutableStateOf(false) }

    fun refreshStudents() {
        val cursor = dbHelper.getAllStudents()
        val list = mutableListOf<Student>()
        if (cursor.moveToFirst()) {
            do {
                list.add(Student(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getInt(3),
                    cursor.getString(4)
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        students = list
    }

    LaunchedEffect(Unit) {
        refreshStudents()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Student Management", color = WarmCream) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = WarmCream)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DeepCharcoal)
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }, containerColor = GoldAmber) {
                Icon(Icons.Default.Add, "Add Student", tint = DeepCharcoal)
            }
        },
        containerColor = DeepCharcoal
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            if (students.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No students registered yet.", color = MutedText)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(students) { student ->
                        Card(colors = CardDefaults.cardColors(containerColor = CardSurface)) {
                            Column(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
                                Text(student.name, style = MaterialTheme.typography.titleMedium, color = WarmCream)
                                Text("${student.course} - Year ${student.year}", color = MutedText)
                                Text("Phone: ${student.phone}", color = MutedText)
                            }
                        }
                    }
                }
            }
        }

        if (showAddDialog) {
            AddStudentDialog(
                onDismiss = { showAddDialog = false },
                onAdd = { name, course, year, phone ->
                    dbHelper.addStudent(name, course, year.toInt(), phone)
                    refreshStudents()
                    showAddDialog = false
                }
            )
        }
    }
}

@Composable
fun AddStudentDialog(onDismiss: () -> Unit, onAdd: (String, String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Register New Student") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                TextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
                TextField(value = course, onValueChange = { course = it }, label = { Text("Course") })
                TextField(value = year, onValueChange = { year = it }, label = { Text("Year") })
                TextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") })
            }
        },
        confirmButton = {
            Button(onClick = { onAdd(name, course, year, phone) }) { Text("Add") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

data class Student(val id: Int, val name: String, val course: String, val year: Int, val phone: String)
