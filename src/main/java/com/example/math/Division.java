package com.example.math;

public class Division implements BinaryOperation {
    private String errorMessage = "";

    @Override
    public String getName() { return "División"; }

    @Override
    public boolean isValid(int a, int b) {
        if (b == 0) {
            errorMessage = "No se puede dividir por cero.";
            return false;
        }
        return true;
    }

    @Override
    public String getValidationErrorMessage() {
        return errorMessage;
    }

    @Override
    public Number execute(int a, int b) {
        return (double) a / b;
    }
}
