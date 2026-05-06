package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextNum1: EditText
    private lateinit var editTextNum2: EditText
    private lateinit var tvResult: TextView
    private val calculator = CalculatorLogic()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextNum1 = findViewById(R.id.editTextNum1)
        editTextNum2 = findViewById(R.id.editTextNum2)
        tvResult = findViewById(R.id.tvResult)

        findViewById<Button>(R.id.btnAdd).setOnClickListener { calculate("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { calculate("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { calculate("*") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { calculate("/") }
        findViewById<Button>(R.id.btnIVA).setOnClickListener { calculateIVA() }
    }

    private fun calculate(operation: String) {
        val num1 = editTextNum1.text.toString().toDoubleOrNull()
        val num2 = editTextNum2.text.toString().toDoubleOrNull()

        if (num1 == null || num2 == null) {
            Toast.makeText(this, "Introdueix dos números vàlids", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val result = when (operation) {
                "+" -> calculator.add(num1, num2)
                "-" -> calculator.subtract(num1, num2)
                "*" -> calculator.multiply(num1, num2)
                "/" -> calculator.divide(num1, num2)
                else -> 0.0
            }
            tvResult.text = "Resultat: %.2f".format(result)
        } catch (e: ArithmeticException) {
            tvResult.text = "Error: ${e.message}"
        }
    }

    private fun calculateIVA() {
        val num1 = editTextNum1.text.toString().toDoubleOrNull()

        if (num1 == null) {
            Toast.makeText(this, "Introdueix un número al primer camp", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val iva = calculator.calculateIVA(num1)
            val total = calculator.applyIVA(num1)
            tvResult.text = "Base: %.2f\nIVA (21%%): %.2f\nTotal: %.2f".format(num1, iva, total)
        } catch (e: IllegalArgumentException) {
            tvResult.text = "Error: ${e.message}"
        }
    }
}