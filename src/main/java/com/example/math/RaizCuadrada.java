package com.example.math;

public class RaizCuadrada implements UnaryOperation {
    private String errorMessage = "";

    @Override
    public String getName() { return "Raíz Cuadrada"; }

    @Override
    public boolean isValid(int a) {
        if (a < 0) {
            errorMessage = "No se puede calcular la raíz cuadrada de un número negativo.";
            return false;
        }
        return true;
    }

    @Override
    public String getValidationErrorMessage() {
        return errorMessage;
    }

    @Override
    public Number execute(int a) {
        return Math.sqrt(a);
    }
}
