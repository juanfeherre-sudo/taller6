package com.example.math;

public class Multiplicacion implements BinaryOperation {
    @Override
    public String getName() {
        return "Multiplicación";
    }

    @Override
    public boolean isValid(int a, int b) {
        return true;
    }

    @Override
    public String getValidationErrorMessage() {
        return "";
    }

    @Override
    public Number execute(int a, int b) {
        return a * b;
    }
}
