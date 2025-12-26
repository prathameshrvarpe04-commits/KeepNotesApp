package com.example.notesappsqlite

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesappsqlite.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var notesDataBaseHelper: NotesDataBaseHelper
    private lateinit var notesAdapter: notesAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        notesDataBaseHelper = NotesDataBaseHelper(this)
        notesAdapter = notesAdapter(notesDataBaseHelper.getAllNotes(),this)

        binding.notesRecycle.layoutManager = LinearLayoutManager(this)
        binding.notesRecycle.adapter = notesAdapter

        binding.addBtn.setOnClickListener{
            val intent = Intent(this , AddNotesActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        notesAdapter.refreshData(notesDataBaseHelper.getAllNotes())
    }
}