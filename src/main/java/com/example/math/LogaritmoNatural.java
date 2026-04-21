package com.example.math;

public class LogaritmoNatural implements UnaryOperation {
    private String errorMessage = "";

    @Override
    public String getName() { return "Logaritmo Natural"; }

    @Override
    public boolean isValid(int a) {
        if (a <= 0) {
            errorMessage = "El logaritmo natural solo está definido para números mayores que cero.";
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
        return Math.log(a);
    }
}
