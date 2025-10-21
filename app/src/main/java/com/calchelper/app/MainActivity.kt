package com.calchelper.app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var currentNumber = ""
    private var operator = ""
    private var operand1: Double? = null
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)

        // Number buttons
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                onNumberClick((it as Button).text.toString())
            }
        }

        // Operator buttons
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("÷") }
        findViewById<Button>(R.id.btnPercent).setOnClickListener { onPercentClick() }

        // Special buttons
        findViewById<Button>(R.id.btnDot).setOnClickListener { onDotClick() }
        findViewById<Button>(R.id.btnEquals).setOnClickListener { onEqualsClick() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { onClearClick() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { onDeleteClick() }
        findViewById<Button>(R.id.btnPlusMinus).setOnClickListener { onPlusMinusClick() }
    }

    private fun onNumberClick(number: String) {
        if (isNewOperation) {
            currentNumber = ""
            isNewOperation = false
        }

        currentNumber += number
        updateDisplay()
    }

    private fun onOperatorClick(op: String) {
        if (currentNumber.isNotEmpty()) {
            if (operand1 != null && operator.isNotEmpty() && !isNewOperation) {
                calculateResult()
            }
            operand1 = currentNumber.toDoubleOrNull()
            operator = op
            isNewOperation = true
        } else if (operand1 != null) {
            operator = op
        }
    }

    private fun onDotClick() {
        if (isNewOperation) {
            currentNumber = "0"
            isNewOperation = false
        }

        if (!currentNumber.contains(".")) {
            currentNumber += if (currentNumber.isEmpty()) "0." else "."
            updateDisplay()
        }
    }

    private fun onEqualsClick() {
        calculateResult()
        operator = ""
        operand1 = null
        isNewOperation = true
    }

    private fun onClearClick() {
        currentNumber = ""
        operator = ""
        operand1 = null
        isNewOperation = true
        tvDisplay.text = "0"
    }

    private fun onDeleteClick() {
        if (currentNumber.isNotEmpty() && !isNewOperation) {
            currentNumber = currentNumber.dropLast(1)
            updateDisplay()
        }
    }

    private fun onPlusMinusClick() {
        if (currentNumber.isNotEmpty() && currentNumber != "0") {
            currentNumber = if (currentNumber.startsWith("-")) {
                currentNumber.substring(1)
            } else {
                "-$currentNumber"
            }
            updateDisplay()
        }
    }

    private fun onPercentClick() {
        if (currentNumber.isNotEmpty()) {
            val value = currentNumber.toDoubleOrNull()
            if (value != null) {
                currentNumber = (value / 100).toString()
                updateDisplay()
            }
        }
    }

    private fun calculateResult() {
        val operand2 = currentNumber.toDoubleOrNull()

        if (operand1 != null && operand2 != null && operator.isNotEmpty()) {
            val result = when (operator) {
                "+" -> operand1!! + operand2
                "-" -> operand1!! - operand2
                "×" -> operand1!! * operand2
                "÷" -> {
                    if (operand2 != 0.0) {
                        operand1!! / operand2
                    } else {
                        tvDisplay.text = "Error"
                        currentNumber = ""
                        operand1 = null
                        operator = ""
                        return
                    }
                }
                else -> return
            }

            currentNumber = formatResult(result)
            tvDisplay.text = currentNumber
        }
    }

    private fun formatResult(result: Double): String {
        return if (result % 1.0 == 0.0) {
            result.toLong().toString()
        } else {
            // Remove trailing zeros
            result.toString().trimEnd('0').trimEnd('.')
        }
    }

    private fun updateDisplay() {
        tvDisplay.text = if (currentNumber.isEmpty()) "0" else currentNumber
    }
}
