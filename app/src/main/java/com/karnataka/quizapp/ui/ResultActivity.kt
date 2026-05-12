package com.karnataka.quizapp.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.karnataka.quizapp.R
import com.karnataka.quizapp.data.AppDatabase
import com.karnataka.quizapp.data.StudentEntity
import kotlinx.coroutines.launch

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 10)
        val districtName = intent.getStringExtra("DISTRICT_NAME") ?: ""
        val language = intent.getStringExtra("LANGUAGE") ?: "English"
        val studentName = intent.getStringExtra("STUDENT_NAME") ?: ""
        val regNumber = intent.getStringExtra("REG_NUMBER") ?: ""
        val hasBadge = score > 5

        val tvStudentName = findViewById<TextView>(R.id.tvStudentName)
        val tvScore = findViewById<TextView>(R.id.tvScore)
        val tvBadge = findViewById<TextView>(R.id.tvBadge)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        val btnHome = findViewById<Button>(R.id.btnHome)
        val btnLeaderboard = findViewById<Button>(R.id.btnLeaderboard)

        tvStudentName.text = "🎓 $studentName ($regNumber)"
        tvScore.text = "$score / $total"
        tvBadge.text = if (hasBadge) "🏆 Badge Earned!" else "Keep Practicing!"
        tvMessage.text = when {
            score == total -> "Perfect Score! Outstanding! 🌟"
            score > 7 -> "Excellent! Great knowledge! 🎉"
            score > 5 -> "Good Job! You earned a badge! 🏅"
            score > 3 -> "Nice try! Read more and try again. 📚"
            else -> "Keep learning! You can do better. 💪"
        }

        // Save to database
        val db = AppDatabase.getDatabase(this)
        lifecycleScope.launch {
            db.studentDao().insertStudent(
                StudentEntity(
                    name = studentName,
                    regNumber = regNumber,
                    districtName = districtName,
                    score = score,
                    totalQuestions = total,
                    hasBadge = hasBadge,
                    language = language
                )
            )
        }

        btnHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            })
        }

        btnLeaderboard.setOnClickListener {
            startActivity(Intent(this, LeaderboardActivity::class.java))
        }
    }
}