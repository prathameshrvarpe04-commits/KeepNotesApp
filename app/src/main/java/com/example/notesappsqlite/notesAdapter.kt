package com.example.notesappsqlite

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class notesAdapter(private var notes : List<Note> , context: Context) :
    RecyclerView.Adapter<notesAdapter.NoteViewHolder>() {

        private val db : NotesDataBaseHelper = NotesDataBaseHelper(context)

    class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val titleTextView : TextView = itemView.findViewById(R.id.titleTextView)
        val contentTxtView : TextView = itemView.findViewById(R.id.contentTextView)
        val UpdateButton : ImageView = itemView.findViewById(R.id.UpdateBtn)
        val deleteButton : ImageView = itemView.findViewById(R.id.DeleteBtn)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.note_item,parent,false)
        return NoteViewHolder(view)
    }

    override fun getItemCount(): Int = notes.size

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
       val note = notes[position]
        holder.titleTextView.text = note.tittle
        holder.contentTxtView.text = note.content

        holder.UpdateButton.setOnClickListener{
            val intent = Intent(holder.itemView.context, UpdateActivity::class.java).apply {
                putExtra("note_id", note.id)
            }
            holder.itemView.context.startActivity(intent)
        }
        holder.deleteButton.setOnClickListener{
            db.deleteNode(note.id)
            refreshData(db.getAllNotes())
            Toast.makeText(holder.itemView.context, "Note Deleted", Toast.LENGTH_SHORT).show()
        }

    }

    fun refreshData(newNotes : List<Note>){
        notes  = newNotes
        notifyDataSetChanged()
    }

}