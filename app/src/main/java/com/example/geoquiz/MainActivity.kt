package com.example.geoquiz

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvQuestion: TextView
    private lateinit var btnTrue: Button
    private lateinit var btnFalse: Button
    private lateinit var btnNext: Button

    private val questions = listOf(
        Question("Canberra is the capital of Australia.", true),
        Question("The Pacific Ocean is larger than the Atlantic Ocean.", true),
        Question("The Suez Canal connects the Red Sea and the Indian Ocean.", false),
        Question("The source of the Nile River is in Egypt.", false),
        Question("The Amazon River is the longest river in the Americas.", true),
        Question("Lake Baikal is the world's oldest and deepest freshwater lake.", true)
    )

    private var currentIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvQuestion = findViewById(R.id.tvQuestion)
        btnTrue = findViewById(R.id.btnTrue)
        btnFalse = findViewById(R.id.btnFalse)
        btnNext = findViewById(R.id.btnNext)

        updateQuestion()

        btnTrue.setOnClickListener {
            checkAnswer(true)
        }

        btnFalse.setOnClickListener {
            checkAnswer(false)
        }

        btnNext.setOnClickListener {
            currentIndex++
            if (currentIndex < questions.size) {
                updateQuestion()
                btnTrue.visibility = View.VISIBLE
                btnFalse.visibility = View.VISIBLE
            } else {
                // ✅ Если дошли до конца — показываем результат
                showResult()
            }
        }
    }

    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = questions[currentIndex].answer

        if (userAnswer == correctAnswer) {
            score++
            Toast.makeText(this, "✅ Правильно!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "❌ Неправильно!", Toast.LENGTH_SHORT).show()
        }

        btnTrue.visibility = View.GONE
        btnFalse.visibility = View.GONE

        // ✅ Если это последний вопрос — показываем результат
        if (currentIndex == questions.size - 1) {
            showResult()
        }
    }

    private fun updateQuestion() {
        tvQuestion.text = questions[currentIndex].text
    }

    private fun showResult() {
        val percentage = (score.toDouble() / questions.size * 100).toInt()

        val message = when {
            percentage >= 80 -> "Отлично! 🎉"
            percentage >= 60 -> "Хорошо! 👍"
            percentage >= 40 -> "Неплохо 🙂"
            else -> "Попробуй ещё раз 📚"
        }

        // Показываем результат вместо вопроса
        tvQuestion.text = """
            $message
            
            Правильных ответов: $score из ${questions.size}
            Результат: $percentage%
        """.trimIndent()

        // Скрываем все кнопки
        btnTrue.visibility = View.GONE
        btnFalse.visibility = View.GONE
        btnNext.visibility = View.GONE
    }
}

data class Question(
    val text: String,
    val answer: Boolean
)