package com.example.calculator

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val buttonPlus = findViewById<Button>(R.id.buttPlus)
        val buttonMinus = findViewById<Button>(R.id.buttMinus)
        val buttonDivide = findViewById<Button>(R.id.buttDivide)
        val buttonMultiple = findViewById<Button>(R.id.buttMuliple)
        val buttonPow = findViewById<Button>(R.id.buttPow)
        val buttonRadical = findViewById<Button>(R.id.buttRadical)
        val textResult = findViewById<TextView>(R.id.txt)
        val numberAText = findViewById<EditText>(R.id.numberA)
        val numberBText = findViewById<EditText>(R.id.numberB)

        buttonPlus.setOnClickListener {
            textResult.text = "${numberAText.text.toString()} + ${numberBText.text.toString()} = ${numberAText.text.toString().toDouble() + numberBText.text.toString().toDouble()}"
        }

        buttonMinus.setOnClickListener {
            textResult.text = "${numberAText.text.toString()} - ${numberBText.text.toString()} = ${numberAText.text.toString().toDouble() - numberBText.text.toString().toDouble()}"
        }

        buttonDivide.setOnClickListener {
            textResult.text = "${numberAText.text.toString()} / ${numberBText.text.toString()} = ${numberAText.text.toString().toDouble() / numberBText.text.toString().toDouble()}"
        }

        buttonMultiple.setOnClickListener {
            textResult.text = "${numberAText.text.toString()} * ${numberBText.text.toString()} = ${numberAText.text.toString().toDouble() * numberBText.text.toString().toDouble()}"
        }

        buttonPow.setOnClickListener {
            textResult.text = "${numberAText.text.toString()} * ${numberBText.text.toString()} = ${numberAText.text.toString().toDouble().pow(numberBText.text.toString().toDouble())}"
        }

        buttonRadical.setOnClickListener {
            textResult.text = "${numberAText.text.toString()} * ${numberBText.text.toString()} = ${numberAText.text.toString().toDouble().pow(1 / numberBText.text.toString().toDouble())}"
        }

    }

}