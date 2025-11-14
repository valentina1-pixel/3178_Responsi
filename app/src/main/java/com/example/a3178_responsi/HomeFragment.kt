package com.example.a3178_responsi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    private lateinit var adapter: NotesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // Menyiapkan RecyclerView dan adapter
        val rvNotes = view.findViewById<RecyclerView>(R.id.rvNotes)
        rvNotes.layoutManager = LinearLayoutManager(context)

        // Inisialisasi adapter
        adapter = NotesAdapter(NotesData.notesList) { selectedNote ->
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra("title", selectedNote.title)
                putExtra("content", selectedNote.content)
                putExtra("priority", selectedNote.priority)
            }
            startActivity(intent)
        }
        rvNotes.adapter = adapter

        // Menangani klik pada FAB untuk menambah catatan
        val fabAdd = view.findViewById<FloatingActionButton>(R.id.fabAdd)
        fabAdd.setOnClickListener {
            val intent = Intent(context, AddNoteActivity::class.java)
            startActivity(intent)
        }

        return view
    }

    // Fungsi untuk menyegarkan data RecyclerView setelah kembali dari AddNoteActivity
    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged() // Refresh data RecyclerView
    }
}
