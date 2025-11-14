package com.example.a3178_responsi

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner

class AddNoteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_nota)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val spPriority = findViewById<Spinner>(R.id.spPriority)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val note = Note(
                etTitle.text.toString(),
                etContent.text.toString(),
                spPriority.selectedItem.toString()
            )

            NotesData.notesList.add(note)
            finish() // kembali ke MainActivity
        }
    }
}
