package com.example.calculadora

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.CoreMatchers.containsString
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun addTwoNumbers_displaysCorrectResult() {
        // 1. Escriure un número en el primer EditText
        onView(withId(R.id.editTextNum1))
            .perform(typeText("10"), closeSoftKeyboard())

        // 2. Escriure un número en el segon EditText
        onView(withId(R.id.editTextNum2))
            .perform(typeText("5"), closeSoftKeyboard())

        // 3. Fer clic en el botó de sumar
        onView(withId(R.id.btnAdd))
            .perform(click())

        // 4. Comprovar que el TextView del resultat mostra el valor esperat
        onView(withId(R.id.tvResult))
            .check(matches(withText(containsString("15"))))
    }

    @Test
    fun subtractTwoNumbers_displaysCorrectResult() {
        onView(withId(R.id.editTextNum1))
            .perform(typeText("10"), closeSoftKeyboard())
        onView(withId(R.id.editTextNum2))
            .perform(typeText("3"), closeSoftKeyboard())

        onView(withId(R.id.btnSubtract))
            .perform(click())

        onView(withId(R.id.tvResult))
            .check(matches(withText(containsString("7"))))
    }

    @Test
    fun multiplyTwoNumbers_displaysCorrectResult() {
        onView(withId(R.id.editTextNum1))
            .perform(typeText("4"), closeSoftKeyboard())
        onView(withId(R.id.editTextNum2))
            .perform(typeText("5"), closeSoftKeyboard())

        onView(withId(R.id.btnMultiply))
            .perform(click())

        onView(withId(R.id.tvResult))
            .check(matches(withText(containsString("20"))))
    }

    @Test
    fun divideTwoNumbers_displaysCorrectResult() {
        onView(withId(R.id.editTextNum1))
            .perform(typeText("10"), closeSoftKeyboard())
        onView(withId(R.id.editTextNum2))
            .perform(typeText("4"), closeSoftKeyboard())

        onView(withId(R.id.btnDivide))
            .perform(click())

        onView(withId(R.id.tvResult))
            .check(matches(withText(containsString("2"))))
    }

    @Test
    fun divideByZero_displaysError() {
        onView(withId(R.id.editTextNum1))
            .perform(typeText("10"), closeSoftKeyboard())
        onView(withId(R.id.editTextNum2))
            .perform(typeText("0"), closeSoftKeyboard())

        onView(withId(R.id.btnDivide))
            .perform(click())

        onView(withId(R.id.tvResult))
            .check(matches(withText(containsString("Error"))))
    }

    @Test
    fun calculateIVA_displaysBaseIVAAndTotal() {
        // 1. Escriure un número en el EditText
        onView(withId(R.id.editTextNum1))
            .perform(typeText("100"), closeSoftKeyboard())

        // 2. Fer clic en el botó d'IVA
        onView(withId(R.id.btnIVA))
            .perform(click())

        // 3. Comprovar que mostra el total amb IVA (121)
        onView(withId(R.id.tvResult))
            .check(matches(withText(containsString("121"))))
    }
}