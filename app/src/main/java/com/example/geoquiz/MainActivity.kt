package com.example.geoquiz

import android.os.Bundle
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

        // Обработчик кнопки TRUE
        btnTrue.setOnClickListener {
            checkAnswer(true)
        }

        // Обработчик кнопки FALSE
        btnFalse.setOnClickListener {
            checkAnswer(false)
        }

        // Обработчик кнопки NEXT
        btnNext.setOnClickListener {
            currentIndex++
            if (currentIndex < questions.size) {
                updateQuestion()
                // Показываем кнопки ответов для нового вопроса
                btnTrue.visibility = android.view.View.VISIBLE
                btnFalse.visibility = android.view.View.VISIBLE
            } else {
                // Последний вопрос — скрываем кнопку Next
                btnNext.visibility = android.view.View.GONE
                btnNext.isEnabled = false
                showResult()
            }
        }
    }

    // Функция проверки ответа
    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = questions[currentIndex].answer

        if (userAnswer == correctAnswer) {
            score++
            Toast.makeText(this, "Правильно!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Неправильно!", Toast.LENGTH_SHORT).show()
        }

        // Скрываем кнопки True/False после ответа
        btnTrue.visibility = android.view.View.GONE
        btnFalse.visibility = android.view.View.GONE
    }

    // Функция обновления текста вопроса
    private fun updateQuestion() {
        tvQuestion.text = questions[currentIndex].text
    }

    // Функция показа результата
    private fun showResult() {
        Toast.makeText(
            this,
            "Тест завершён!\nПравильных ответов: $score из ${questions.size}",
            Toast.LENGTH_LONG
        ).show()
    }
}

data class Question(
    val text: String,
    val answer: Boolean
)