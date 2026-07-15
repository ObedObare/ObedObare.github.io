package com.luminastudios.app.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues
import android.database.Cursor

class LuminaDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    companion object {
        private const val DATABASE_NAME = "lumina_studios.db"
        private const val DATABASE_VERSION = 1
        
        // Photography Bookings Table (Task 3: Persistent Storage)
        const val TABLE_BOOKINGS = "bookings"
        const val COLUMN_ID = "id"
        const val COLUMN_CLIENT_NAME = "client_name"
        const val COLUMN_SERVICE_TYPE = "service_type" // Photography or Videography
        const val COLUMN_LOCATION = "location"
        const val COLUMN_DATE = "date"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createBookingsTable = ("CREATE TABLE $TABLE_BOOKINGS (" +
                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_CLIENT_NAME TEXT, " +
                "$COLUMN_SERVICE_TYPE TEXT, " +
                "$COLUMN_LOCATION TEXT, " +
                "$COLUMN_DATE TEXT)")
        db.execSQL(createBookingsTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_BOOKINGS")
        onCreate(db)
    }

    // CRUD Operations for Lumina Studios
    fun addBooking(client: String, service: String, location: String, date: String): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_CLIENT_NAME, client)
            put(COLUMN_SERVICE_TYPE, service)
            put(COLUMN_LOCATION, location)
            put(COLUMN_DATE, date)
        }
        return db.insert(TABLE_BOOKINGS, null, values)
    }

    fun getAllBookings(): Cursor {
        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM $TABLE_BOOKINGS", null)
    }
}
