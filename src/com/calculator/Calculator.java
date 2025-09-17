package com.calculator;

public class Calculator {
    public double add(double a, double b) {
        return a + b;
    }
    public double sub(double a, double b) {
        return a - b;
    }
    public double mul(double a, double b) {
        return a * b;
    }
    public double div(double a , double b){
        if(b == 0){
            System.out.println("Division by zero is invalid ");
            return 0;
        }
        return a / b;

        }

    }

