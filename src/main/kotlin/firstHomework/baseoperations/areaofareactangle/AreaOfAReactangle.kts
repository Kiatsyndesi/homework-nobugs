#!/usr/bin/env kotlin

package org.example.firstHomework.baseoperations.areaofareactangle

/*
Задача 2: Площадь прямоугольника
Напишите программу, которая вычисляет площадь прямоугольника, используя введённые с консоли ширину и длину.
 */
println("Введите ширину: ")
val width = readln().toInt()

println("Введите высоту:")
val height = readln().toInt()

println("Площадь прямоугольника равна ${width * height}")