package com.example.mydiary

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.text.SimpleDateFormat
import java.util.*

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "Diary.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "entries"
        private const val COL_ID = "ID"
        private const val COL_TITLE = "TITLE"
        private const val COL_ENTRY = "ENTRY"
        private const val COL_TIMESTAMP = "TIMESTAMP"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_TITLE TEXT,
                $COL_ENTRY TEXT,
                $COL_TIMESTAMP TEXT
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertEntry(title: String, entry: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COL_TITLE, title)
            put(COL_ENTRY, entry)
            put(COL_TIMESTAMP, getCurrentTimestamp())
        }
        val result = db.insert(TABLE_NAME, null, values)
        return result != -1L
    }

    fun getAllEntries(): String {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME ORDER BY $COL_ID DESC", null)
        val buffer = StringBuilder()

        while (cursor.moveToNext()) {
            val id = cursor.getInt(0)
            val title = cursor.getString(1)
            val entry = cursor.getString(2)
            val timestamp = cursor.getString(3)

            buffer.append("[$timestamp] $title\n$entry\n\n")
        }
        cursor.close()
        return buffer.toString()
    }

    private fun getCurrentTimestamp(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
        return sdf.format(Date())
    }
}
