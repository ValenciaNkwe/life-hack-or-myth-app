package com.example.lifehackorurbanmythapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuestionActivity : AppCompatActivity() {

    // Question data
    private val questions = arrayOf(
        Triple("Placing a wooden spoon over a boiling pot stops it from boiling over.", true, "Correct – prevents overflow."),
        Triple("You only use 10% of your brain.", false, "False – most of the brain is used."),
        Triple("20-20-20 rule reduces eye strain.", true, "Correct – helps eyes relax."),
        Triple("Phone in rice fixes water damage.", false, "False – not effective."),
        Triple("Honey never expires.", true, "Correct – lasts indefinitely."),
        Triple("Reading in dim light damages eyesight.", false, "False – only temporary strain."),
        Triple("Stretching cold muscles prevents injury.", false, "False – warm up first."),
        Triple("Freezing a battery extends life.", false, "False – damages battery."),
        Triple("Charger plugged in wastes electricity.", true, "Correct – small power used."),
        Triple("Carrots improve night vision.", false, "False – only supports normal vision.")
    )

    // Variables
    var index = 0
    var score = 0
    var answered = false

    // Views
    lateinit var tvQuestion: TextView
    lateinit var tvFeedback: TextView
    lateinit var tvProgress: TextView
    lateinit var btnHack: Button
    lateinit var btnMyth: Button
    lateinit var btnNext: Button




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_question)

        // Link views
        tvQuestion = findViewById(R.id.tvQuestion)
        tvFeedback = findViewById(R.id.tvFeedback)
        tvProgress = findViewById(R.id.tvProgress)
        btnHack = findViewById(R.id.btnHack)
        btnMyth = findViewById(R.id.btnMyth)
        btnNext = findViewById(R.id.btnNext)




        displayQuestion()

        btnHack.setOnClickListener { checkAnswer(true) }
        btnMyth.setOnClickListener { checkAnswer(false) }

        btnNext.setOnClickListener {
            if (!answered) {
                Toast.makeText(this, "Answer first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (index < questions.size - 1) {
                index++
                displayQuestion()
            } else {
                goToScore()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }

    // Show question
    private fun displayQuestion() {
        answered = false
        tvQuestion.text = questions[index].first
        tvProgress.text = "Question ${index + 1} of ${questions.size}"
        tvFeedback.text = ""
        tvFeedback.setBackgroundColor(Color.TRANSPARENT)
    }

    // Check answer
    private fun checkAnswer(userAnswer: Boolean) {
        if (answered) return
        answered = true

        if (userAnswer == questions[index].second) {
            score++
            tvFeedback.text = "Correct!\n${questions[index].third}"
            tvFeedback.setBackgroundColor(Color.parseColor("#C8E6C9"))
        } else {
            tvFeedback.text = "Wrong!\n${questions[index].third}"
            tvFeedback.setBackgroundColor(Color.parseColor("#FFCDD2"))
        }
    }

    // Go to score screen
    private fun goToScore() {
        val intent = Intent(this, ScoreActivity::class.java)

        intent.putExtra("SCORE", score)
        intent.putExtra("TOTAL", questions.size)
        intent.putExtra("STATEMENTS", questions.map { it.first }.toTypedArray())
        intent.putExtra("EXPLANATIONS", questions.map { it.third }.toTypedArray())

        startActivity(intent)
        finish()
    }
}