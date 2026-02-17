#!/usr/bin/env kotlin

package org.example.firstHomework.baseoperations.remainderofdivision

/*
Задача 3: Операции с остатком от деления
Запросите у пользователя два числа и выведите результат их деления и остаток от деления.
 */
println("Введите первое число:")
val firstNumber = readln().toDouble()

println("Введите второе число:")
val secondNumber = readln().toDouble()

if (secondNumber != 0.0) {
    println("Результат деления: ${firstNumber / secondNumber}")
    println("Остаток от деления: ${firstNumber % secondNumber}")
} else {
    println("Деление на ноль невозможно")
}