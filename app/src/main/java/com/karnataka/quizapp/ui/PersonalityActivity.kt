package com.karnataka.quizapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.karnataka.quizapp.data.DistrictData
import com.karnataka.quizapp.R

class PersonalityActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personality)

        val districtName = intent.getStringExtra("DISTRICT_NAME") ?: return
        val language = intent.getStringExtra("LANGUAGE") ?: "English"

        val personality = DistrictData.getPersonalityForDistrict(districtName)

        val tvDistrict = findViewById<TextView>(R.id.tvDistrictTitle)
        val tvName = findViewById<TextView>(R.id.tvPersonalityName)
        val tvStory = findViewById<TextView>(R.id.tvStory)
        val btnStartQuiz = findViewById<Button>(R.id.btnStartQuiz)

        tvDistrict.text = districtName

        personality?.let {
            tvName.text = when (language) {
                "Kannada" -> it.nameKannada
                "Hindi" -> it.nameHindi
                else -> it.name
            }

            tvStory.text = when (language) {
                "Kannada" -> it.storyKannada
                "Hindi" -> it.storyHindi
                else -> it.storyEnglish
            }
        }

        btnStartQuiz.setOnClickListener {
            val intent = Intent(this, StudentInfoActivity::class.java)
            intent.putExtra("DISTRICT_NAME", districtName)
            intent.putExtra("LANGUAGE", language)
            startActivity(intent)
        }
    }
}