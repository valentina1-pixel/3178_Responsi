package com.example.a3178_responsi

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: NotesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi adapter untuk RecyclerView
        adapter = NotesAdapter(NotesData.notesList) { selectedNote ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("title", selectedNote.title)
            intent.putExtra("content", selectedNote.content)
            intent.putExtra("priority", selectedNote.priority)
            startActivity(intent)
        }

        val rv = findViewById<RecyclerView>(R.id.rvNotes)
        rv.adapter = adapter
        rv.layoutManager = LinearLayoutManager(this)

        // Menghubungkan Floating Action Button (FAB) untuk menambah catatan
        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            startActivity(Intent(this, AddNoteActivity::class.java))
        }

        // Menyiapkan BottomNavigationView dan listener untuk navigasi
        val bottomNavigationView: BottomNavigationView = findViewById(R.id.bottomNavigationView)
        bottomNavigationView.setOnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    // Menampilkan HomeFragment
                    replaceFragment(HomeFragment())
                    true
                }
                R.id.about -> {
                    // Menampilkan AboutFragment
                    replaceFragment(AboutFragment())
                    true
                }
                else -> false
            }
        }

        // Menampilkan HomeFragment pertama kali ketika aplikasi dimulai
        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
        }
    }

    // Fungsi untuk mengganti fragment
    private fun replaceFragment(fragment: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()
        transaction.replace(R.id.fragmentContainer, fragment)
        transaction.addToBackStack(null) // Menambahkan ke back stack jika diperlukan
        transaction.commit()
    }

    override fun onResume() {
        super.onResume()
        adapter.notifyDataSetChanged() // refresh data setelah kembali dari AddNoteActivity
    }
}
