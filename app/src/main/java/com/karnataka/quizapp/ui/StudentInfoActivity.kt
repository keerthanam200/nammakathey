package com.karnataka.quizapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.karnataka.quizapp.R

class StudentInfoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_info)

        val districtName = intent.getStringExtra("DISTRICT_NAME") ?: return
        val language = intent.getStringExtra("LANGUAGE") ?: "English"

        val etName = findViewById<EditText>(R.id.etStudentName)
        val etRegNo = findViewById<EditText>(R.id.etRegNumber)
        val btnProceed = findViewById<Button>(R.id.btnProceedToQuiz)

        btnProceed.setOnClickListener {
            val name = etName.text.toString().trim()
            val regNo = etRegNo.text.toString().trim()

            if (name.isEmpty()) {
                etName.error = "Please enter your name"
                return@setOnClickListener
            }
            if (regNo.isEmpty()) {
                etRegNo.error = "Please enter registration number"
                return@setOnClickListener
            }

            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("DISTRICT_NAME", districtName)
            intent.putExtra("LANGUAGE", language)
            intent.putExtra("STUDENT_NAME", name)
            intent.putExtra("REG_NUMBER", regNo)
            startActivity(intent)
        }
    }
}