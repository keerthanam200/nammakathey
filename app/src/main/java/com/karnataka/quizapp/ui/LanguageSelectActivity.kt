package com.karnataka.quizapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.karnataka.quizapp.R

class LanguageSelectActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_language_select)

        val districtName = intent.getStringExtra("DISTRICT_NAME") ?: return

        val tvTitle = findViewById<TextView>(R.id.tvSelectLang)
        tvTitle.text = "Select Language for\n\"$districtName\""

        val btnEnglish = findViewById<Button>(R.id.btnEnglish)
        val btnKannada = findViewById<Button>(R.id.btnKannada)
        val btnHindi = findViewById<Button>(R.id.btnHindi)

        fun proceed(language: String) {
            val intent = Intent(this, PersonalityActivity::class.java)
            intent.putExtra("DISTRICT_NAME", districtName)
            intent.putExtra("LANGUAGE", language)
            startActivity(intent)
        }

        btnEnglish.setOnClickListener { proceed("English") }
        btnKannada.setOnClickListener { proceed("Kannada") }
        btnHindi.setOnClickListener { proceed("Hindi") }
    }
}