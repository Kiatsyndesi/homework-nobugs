package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /*
    Напишите программу, которая принимает два числа
    и выполняет их сложение, вычитание, умножение и деление.
    Используйте методы для выполнения каждой операции.
    */
    val calc: Calculator = Calculator()

    val a = 2.0
    val b = 4.0
    val c = 0.0

    println(calc.add(a, b))
    println(calc.multiply(a, b))
    println(calc.divide(a, b))
    println(calc.divide(a, c))
}

class Calculator {
    fun add(a: Double, b: Double): Double {
        return a + b
    }

    fun substractSecondFromFirst(a: Double, b: Double): Double {
        return a - b
    }

    fun multiply(a: Double, b: Double): Double {
        return a * b
    }

    fun divide(a: Double, b: Double): Double {
        var result: Double = 0.0

        if (b != 0.0) {
            result = a / b
        } else {
            println("ERROR, b cannot be zero")
        }
        return result
    }
}