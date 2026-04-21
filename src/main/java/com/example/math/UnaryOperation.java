package com.example.math;

public interface UnaryOperation extends Operation {
    boolean isValid(int a);
    Number execute(int a);
}
