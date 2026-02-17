#!/usr/bin/env kotlin

package org.example.firstHomework.baseoperations.addandsubstract

/*
Задача 1: Сложение и вычитание чисел
Напишите программу, которая принимает два числа с консоли, складывает их и выводит разность.
Пример ввода:

10
5
Пример вывода:

Сумма: 15
Разность: 5

 */

val a = readln().toInt()
val b = readln().toInt()

println("Сумма: ${a + b}")
println("Разность: ${a - b}")