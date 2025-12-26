package com.example.notesappsqlite

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.notesappsqlite.databinding.ActivityAddNotesBinding
import com.example.notesappsqlite.databinding.ActivityMainBinding

class AddNotesActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddNotesBinding
    private lateinit var db: NotesDataBaseHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityAddNotesBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        db = NotesDataBaseHelper(this)

     binding.saveButton.setOnClickListener {
         val tittle = binding.TittleText.text.toString()
         val content = binding.ContentText.text.toString()
         val note = Note(0, tittle, content)
         db.insertNote(note)
         finish()
         Toast.makeText(this,"Note Saved", Toast.LENGTH_SHORT).show()
     }
    }
}