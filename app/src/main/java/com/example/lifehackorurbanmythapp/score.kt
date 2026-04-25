package com.example.lifehackorurbanmythapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.color.utilities.Score








class ScoreActivity : AppCompatActivity() {

    // Views
    lateinit var tvScore: TextView
    lateinit var tvFeedback: TextView
    lateinit var btnReview: Button
    lateinit var btnPlayAgain: Button

    lateinit var ivImage: ImageView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_score)

        // Link views
        tvScore = findViewById(R.id.tvScore)

        btnReview = findViewById(R.id.btnReview)
        btnPlayAgain = findViewById(R.id.btnPlayAgain)



        // Get data
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 10)
        val statements = intent.getStringArrayExtra("STATEMENTS") ?: emptyArray()
        val explanations = intent.getStringArrayExtra("EXPLANATIONS") ?: emptyArray()

        // Show score
        tvScore.text = "Your Score: $score / $total"

        // Feedback
        tvFeedback.text = when {
            score == total -> "Excellent!"
            score >= total * 0.7 -> "Great job!"
            score >= total * 0.5 -> "Not bad!"
            else -> "Try again!"
        }



        // Restart app
        btnPlayAgain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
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
}