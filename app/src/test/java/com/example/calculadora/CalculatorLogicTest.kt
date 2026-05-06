package com.example.calculadora

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test

class CalculatorLogicTest {

    private lateinit var calculator: CalculatorLogic

    @Before
    fun setUp() {
        calculator = CalculatorLogic()
    }

    // ========== Tests IVA ==========

    @Test
    fun applyIVA_withPositiveAmount_returnsCorrectTotal() {
        // 100 * 1.21 = 121.0
        val result = calculator.applyIVA(100.0)
        assertEquals(121.0, result, 0.001)
    }

    @Test
    fun calculateIVA_withPositiveAmount_returnsCorrectIVA() {
        // 100 * 0.21 = 21.0
        val result = calculator.calculateIVA(100.0)
        assertEquals(21.0, result, 0.001)
    }

    @Test
    fun applyIVA_withZero_returnsZero() {
        val result = calculator.applyIVA(0.0)
        assertEquals(0.0, result, 0.001)
    }

    @Test(expected = IllegalArgumentException::class)
    fun applyIVA_withNegativeAmount_throwsException() {
        calculator.applyIVA(-50.0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun calculateIVA_withNegativeAmount_throwsException() {
        calculator.calculateIVA(-10.0)
    }

    // ========== Tests operacions basiques ==========

    @Test
    fun add_twoPositiveNumbers_returnsSum() {
        assertEquals(8.0, calculator.add(3.0, 5.0), 0.001)
    }

    @Test
    fun subtract_twoNumbers_returnsDifference() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), 0.001)
    }

    @Test
    fun multiply_twoNumbers_returnsProduct() {
        assertEquals(15.0, calculator.multiply(3.0, 5.0), 0.001)
    }

    @Test
    fun divide_twoNumbers_returnsQuotient() {
        assertEquals(2.5, calculator.divide(5.0, 2.0), 0.001)
    }

    @Test(expected = ArithmeticException::class)
    fun divide_byZero_throwsException() {
        calculator.divide(5.0, 0.0)
    }
}