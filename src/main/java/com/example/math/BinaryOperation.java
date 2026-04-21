package com.example.math;

public interface BinaryOperation extends Operation {
    boolean isValid(int a, int b);
    Number execute(int a, int b);
}
