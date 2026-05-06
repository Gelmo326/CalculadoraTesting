package com.example.calculadora

class CalculatorLogic {

    fun add(a: Double, b: Double): Double = a + b

    fun subtract(a: Double, b: Double): Double = a - b

    fun multiply(a: Double, b: Double): Double = a * b

    fun divide(a: Double, b: Double): Double {
        if (b == 0.0) throw ArithmeticException("No es pot dividir per zero")
        return a / b
    }

    /**
     * Calcula l'IVA (21%) d'un import.
     * @param amount l'import base
     * @return l'import total amb IVA inclòs
     * @throws IllegalArgumentException si l'import és negatiu
     */
    fun applyIVA(amount: Double): Double {
        if (amount < 0) throw IllegalArgumentException("L'import no pot ser negatiu")
        return amount * 1.21
    }

    fun calculateIVA(amount: Double): Double {
        if (amount < 0) throw IllegalArgumentException("L'import no pot ser negatiu")
        return amount * 0.21
    }
}