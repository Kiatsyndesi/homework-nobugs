#!/usr/bin/env kotlin

package org.example.firstHomework.baseoperations.celsiustofahrenheit

/*
Задача 4: Перевод градусов Цельсия в Фаренгейты
Реализуйте программу, которая преобразует температуру из Цельсия в Фаренгейты:
Формула: F = C * 9/5 + 32.
 */
println("Введите температуру в Цельсиях:")
val celsius = readln().toDouble()

println("Аналогичная температура в Фаренгейтах: ${celsius * 9/5 + 32}")