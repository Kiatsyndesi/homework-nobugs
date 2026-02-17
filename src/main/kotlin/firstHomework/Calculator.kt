package org.example.firstHomework


/*
    Напишите программу, которая принимает два числа
    и выполняет их сложение, вычитание, умножение и деление.
    Используйте методы для выполнения каждой операции.
 */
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