#!/usr/bin/env kotlin

package org.example.firstHomework.baseoperations.tradeofvalues

/*
Задача 5: Обмен значениями переменных
Поменяйте значения двух переменных местами без использования третьей переменной.
Пример:
До обмена: a = 5, b = 10
После обмена: a = 10, b = 5
 */

println("Введите первое число для обмена: ")
var firstNumber = readln().toDouble()

println("Введите второе число для обмена: ")
var secondNumber = readln().toDouble()

println("До обмена: a = $firstNumber, b = $secondNumber")

val temp = firstNumber
firstNumber = secondNumber
secondNumber = temp

println("После обмена: a = $firstNumber, b = $secondNumber")
