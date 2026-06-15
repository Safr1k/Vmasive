package com.example.vmasive

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.vmasive.R
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    private lateinit var etNumber: EditText
    private lateinit var btnFind: Button
    private lateinit var tvResult: TextView
    private var numbers = IntArray(1000)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNumber = findViewById(R.id.et_number)
        btnFind = findViewById(R.id.btn_find)
        tvResult = findViewById(R.id.tv_result)

        for (i in 0 until 1000) {
            numbers[i] = Random.nextInt(1, 10001)
        }

        numbers.sort()

        btnFind.setOnClickListener {
            val text = etNumber.text.toString()

            if (text.isEmpty()) {
                Toast.makeText(this, "Введите число", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val number = text.toIntOrNull()
            if (number == null || number < 1 || number > 10000) {
                Toast.makeText(this, "Число от 1 до 10000", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val nearest = findNearest(number)
            tvResult.text = "Ближайшее число: $nearest"
        }
    }

    private fun findNearest(target: Int): Int {
        var nearest = numbers[0]
        var minDiff = kotlin.math.abs(numbers[0] - target)

        for (num in numbers) {
            val diff = kotlin.math.abs(num - target)

            if (diff < minDiff) {
                minDiff = diff
                nearest = num
            }

            if (diff == 0) {
                break
            }
        }

        return nearest
    }
}