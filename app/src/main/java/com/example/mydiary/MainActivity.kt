package com.example.mydiary

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import com.example.mydiary.R

class MainActivity : AppCompatActivity() {
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)

        val editTextTitle = findViewById<EditText>(R.id.editTextTitle)
        val editTextEntry = findViewById<EditText>(R.id.editTextEntry)
        val buttonSaveEntry = findViewById<Button>(R.id.buttonSaveEntry)
        val textViewEntries = findViewById<TextView>(R.id.textViewEntries)

        textViewEntries.text = dbHelper.getAllEntries()

        buttonSaveEntry.setOnClickListener {
            val title = editTextTitle.text.toString().trim()
            val entry = editTextEntry.text.toString().trim()

            if (title.isEmpty() || entry.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            } else {
                val success = dbHelper.insertEntry(title, entry)
                if (success) {
                    Toast.makeText(this, "Diary entry saved", Toast.LENGTH_SHORT).show()
                    editTextTitle.text.clear()
                    editTextEntry.text.clear()
                    textViewEntries.text = dbHelper.getAllEntries()
                } else {
                    Toast.makeText(this, "Failed to save entry", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
