package com.example.percentcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumber = findViewById<EditText>(R.id.etNumber)
        val etPercent = findViewById<EditText>(R.id.etPercent)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val number = etNumber.text.toString().toDoubleOrNull()
            val percent = etPercent.text.toString().toDoubleOrNull()

            if (number == null || percent == null) {
                tvResult.text = "Введіть коректні значення"
                return@setOnClickListener
            }

            val result = number * percent / 100.0
            tvResult.text = "Результат: $result"
        }
    }
}