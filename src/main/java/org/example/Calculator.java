package org.example;

public class Calculator {

    // Метод сложения
    public int add(int a, int b) {
        return a + b;
    }

    // Метод вычитания
    public int subtract(int a, int b) {
        return a - b;
    }

    // Метод умножения
    public int multiply(int a, int b) {
        return a * b;
    }

    // Метод деления
    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Деление на ноль недопустимо!");
        }
        return a / b;
    }

    // Простой метод для тестирования
    public boolean isEven(int number) {
        return number % 2 == 0;
    }
}
