package com.karnataka.quizapp.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.karnataka.quizapp.R
import com.karnataka.quizapp.data.AppDatabase
import com.karnataka.quizapp.data.StudentEntity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class LeaderboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_leaderboard)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerLeaderboard)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val db = AppDatabase.getDatabase(this)
        lifecycleScope.launch {
            db.studentDao().getAllStudents().collectLatest { students ->
                recyclerView.adapter = LeaderboardAdapter(students)
            }
        }
    }
}

class LeaderboardAdapter(private val students: List<StudentEntity>) :
    RecyclerView.Adapter<LeaderboardAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvRank: TextView = itemView.findViewById(R.id.tvRank)
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvScore: TextView = itemView.findViewById(R.id.tvScore)
        val tvDistrict: TextView = itemView.findViewById(R.id.tvDistrict)
        val tvBadge: TextView = itemView.findViewById(R.id.tvBadgeIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_leaderboard, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val s = students[position]
        holder.tvRank.text = "#${position + 1}"
        holder.tvName.text = "${s.name} (${s.regNumber})"
        holder.tvScore.text = "${s.score}/${s.totalQuestions}"
        holder.tvDistrict.text = s.districtName
        holder.tvBadge.text = if (s.hasBadge) "🏆" else "—"
    }

    override fun getItemCount() = students.size
}