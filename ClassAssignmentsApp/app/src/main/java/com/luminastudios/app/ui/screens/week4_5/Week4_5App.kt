package com.luminastudios.app.ui.screens.week4_5

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luminastudios.app.data.local.StudentDatabaseHelper

/**
 * Week 4-5 Assignment: Forms, Validation, and SQLite
 * Requirements:
 * - Data Entry Form
 * - Input Validation
 * - SQLite Storage (CRUD)
 * - Display Data in List
 */
@Composable
fun Week4_5App() {
    val context = LocalContext.current
    val dbHelper = remember { StudentDatabaseHelper(context) }
    var students by remember { mutableStateOf(listOf<StudentData>()) }
    
    fun refreshStudents() {
        val cursor = dbHelper.getAllStudents()
        val list = mutableListOf<StudentData>()
        if (cursor.moveToFirst()) {
            do {
                list.add(StudentData(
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

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Student Registration Form", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        
        StudentForm(onStudentAdded = { refreshStudents() }, dbHelper = dbHelper)
        
        Spacer(Modifier.height(32.dp))
        HorizontalDivider()
        Spacer(Modifier.height(16.dp))
        
        Text("Registered Students", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(students) { student ->
                StudentListItem(student)
            }
        }
    }
}

@Composable
fun StudentForm(onStudentAdded: () -> Unit, dbHelper: StudentDatabaseHelper) {
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = course, onValueChange = { course = it }, label = { Text("Course") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Year of Study") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") }, modifier = Modifier.fillMaxWidth())
        
        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
        }
        
        Button(
            onClick = {
                if (name.isBlank() || course.isBlank() || year.isBlank() || phone.isBlank()) {
                    error = "All fields are required"
                } else if (year.toIntOrNull() == null) {
                    error = "Year must be a number"
                } else {
                    dbHelper.addStudent(name, course, year.toInt(), phone)
                    onStudentAdded()
                    name = ""; course = ""; year = ""; phone = ""; error = ""
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("Register Student")
        }
    }
}

@Composable
fun StudentListItem(student: StudentData) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(student.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("Course: ${student.course} | Year: ${student.year}", fontSize = 14.sp)
            Text("Phone: ${student.phone}", fontSize = 14.sp, color = MaterialTheme.colorScheme.secondary)
        }
    }
}

data class StudentData(val id: Int, val name: String, val course: String, val year: Int, val phone: String)
