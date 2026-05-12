package com.karnataka.quizapp.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.TextView
import com.karnataka.quizapp.R
import com.karnataka.quizapp.adapter.DistrictAdapter
import com.karnataka.quizapp.data.DistrictData

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewDistricts)
        val tvLeaderboard = findViewById<TextView>(R.id.tvLeaderboard)

        recyclerView.layoutManager = LinearLayoutManager(this)
        val adapter = DistrictAdapter(DistrictData.districts) { district ->
            val intent = Intent(this, LanguageSelectActivity::class.java)
            intent.putExtra("DISTRICT_NAME", district.name)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        tvLeaderboard.setOnClickListener {
            startActivity(Intent(this, LeaderboardActivity::class.java))
        }
    }
}