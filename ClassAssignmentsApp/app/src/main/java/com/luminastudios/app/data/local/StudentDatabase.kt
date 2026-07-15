package com.luminastudios.app.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues
import android.database.Cursor

class StudentDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        private const val DATABASE_NAME = "student_management.db"
        private const val DATABASE_VERSION = 1
        
        const val TABLE_STUDENTS = "students"
        const val COLUMN_ID = "id"
        const val COLUMN_NAME = "name"
        const val COLUMN_COURSE = "course"
        const val COLUMN_YEAR = "year"
        const val COLUMN_PHONE = "phone"
        
        const val TABLE_ATTENDANCE = "attendance"
        const val COLUMN_ATT_ID = "att_id"
        const val COLUMN_STUDENT_ID = "student_id"
        const val COLUMN_DATE = "date"
        const val COLUMN_STATUS = "status"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createStudentsTable = ("CREATE TABLE $TABLE_STUDENTS (" +
                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_NAME TEXT, " +
                "$COLUMN_COURSE TEXT, " +
                "$COLUMN_YEAR INTEGER, " +
                "$COLUMN_PHONE TEXT)")
        db.execSQL(createStudentsTable)
        
        val createAttendanceTable = ("CREATE TABLE $TABLE_ATTENDANCE (" +
                "$COLUMN_ATT_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_STUDENT_ID INTEGER, " +
                "$COLUMN_DATE TEXT, " +
                "$COLUMN_STATUS TEXT, " +
                "FOREIGN KEY($COLUMN_STUDENT_ID) REFERENCES $TABLE_STUDENTS($COLUMN_ID))")
        db.execSQL(createAttendanceTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_STUDENTS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ATTENDANCE")
        onCreate(db)
    }

    // CRUD for Students
    fun addStudent(name: String, course: String, year: Int, phone: String): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_NAME, name)
            put(COLUMN_COURSE, course)
            put(COLUMN_YEAR, year)
            put(COLUMN_PHONE, phone)
        }
        return db.insert(TABLE_STUDENTS, null, values)
    }

    fun getAllStudents(): Cursor {
        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM $TABLE_STUDENTS", null)
    }

    // CRUD for Attendance
    fun markAttendance(studentId: Int, date: String, status: String): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_STUDENT_ID, studentId)
            put(COLUMN_DATE, date)
            put(COLUMN_STATUS, status)
        }
        return db.insert(TABLE_ATTENDANCE, null, values)
    }
}
