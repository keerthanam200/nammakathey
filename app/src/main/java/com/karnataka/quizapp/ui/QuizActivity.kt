package com.karnataka.quizapp.ui

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.karnataka.quizapp.R
import com.karnataka.quizapp.data.QuizData
import com.karnataka.quizapp.data.QuizQuestion

class QuizActivity : AppCompatActivity() {

    private var currentQuestionIndex = 0
    private var score = 0
    private lateinit var questions: List<QuizQuestion>
    private var selectedAnswerIndex = -1
    private var timer: CountDownTimer? = null
    private var language = "English"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val districtName = intent.getStringExtra("DISTRICT_NAME") ?: return
        language = intent.getStringExtra("LANGUAGE") ?: "English"
        val studentName = intent.getStringExtra("STUDENT_NAME") ?: ""
        val regNumber = intent.getStringExtra("REG_NUMBER") ?: ""

        questions = QuizData.getQuestionsForDistrict(districtName, language)
        showQuestion()

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            if (selectedAnswerIndex == -1) return@setOnClickListener
            if (selectedAnswerIndex == questions[currentQuestionIndex].correctAnswerIndex) {
                score++
            }
            currentQuestionIndex++
            if (currentQuestionIndex < questions.size) {
                showQuestion()
            } else {
                timer?.cancel()
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("SCORE", score)
                intent.putExtra("TOTAL", questions.size)
                intent.putExtra("DISTRICT_NAME", districtName)
                intent.putExtra("LANGUAGE", language)
                intent.putExtra("STUDENT_NAME", studentName)
                intent.putExtra("REG_NUMBER", regNumber)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun showQuestion() {
        selectedAnswerIndex = -1
        val q = questions[currentQuestionIndex]

        val tvQuestion = findViewById<TextView>(R.id.tvQuestion)
        val tvProgress = findViewById<TextView>(R.id.tvProgress)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val btnNext = findViewById<Button>(R.id.btnNext)
        btnNext.isEnabled = false

        val questionText = when (language) {
            "Kannada" -> q.questionKn
            "Hindi" -> q.questionHi
            else -> q.questionEn
        }
        val options = when (language) {
            "Kannada" -> q.optionsKn
            "Hindi" -> q.optionsHi
            else -> q.options
        }

        tvQuestion.text = questionText
        tvProgress.text = "Q ${currentQuestionIndex + 1} / ${questions.size}"
        progressBar.max = questions.size
        progressBar.progress = currentQuestionIndex + 1

        val optionButtons = listOf<Button>(
            findViewById(R.id.btnOption1),
            findViewById(R.id.btnOption2),
            findViewById(R.id.btnOption3),
            findViewById(R.id.btnOption4)
        )

        optionButtons.forEachIndexed { index, button ->
            button.text = options[index]
            button.setBackgroundColor(Color.parseColor("#E3F2FD"))
            button.setTextColor(Color.parseColor("#1A237E"))
            button.setOnClickListener {
                selectedAnswerIndex = index
                optionButtons.forEachIndexed { i, btn ->
                    btn.setBackgroundColor(
                        if (i == index) Color.parseColor("#1565C0")
                        else Color.parseColor("#E3F2FD")
                    )
                    btn.setTextColor(
                        if (i == index) Color.WHITE else Color.parseColor("#1A237E")
                    )
                }
                btnNext.isEnabled = true
            }
        }

        startTimer()
    }

    private fun startTimer() {
        timer?.cancel()
        val tvTimer = findViewById<TextView>(R.id.tvTimer)
        timer = object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val secs = millisUntilFinished / 1000
                tvTimer.text = "⏱ ${secs}s"
                tvTimer.setTextColor(if (secs <= 10) Color.RED else Color.parseColor("#1A237E"))
            }

            override fun onFinish() {
                tvTimer.text = "⏱ 0s"
                currentQuestionIndex++
                if (currentQuestionIndex < questions.size) showQuestion()
                else {
                    val intent = Intent(this@QuizActivity, ResultActivity::class.java)
                    intent.putExtra("SCORE", score)
                    intent.putExtra("TOTAL", questions.size)
                    intent.putExtra("DISTRICT_NAME", intent.getStringExtra("DISTRICT_NAME"))
                    intent.putExtra("LANGUAGE", language)
                    intent.putExtra("STUDENT_NAME", this@QuizActivity.intent.getStringExtra("STUDENT_NAME"))
                    intent.putExtra("REG_NUMBER", this@QuizActivity.intent.getStringExtra("REG_NUMBER"))
                    startActivity(intent)
                    finish()
                }
            }
        }.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}