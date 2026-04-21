package com.example.ui;

import com.example.math.BinaryOperation;
import com.example.math.Operation;
import java.util.Map;

public class ConsoleMenu {
    public void printWelcome() {
        System.out.println("=== Calculadora SoLiD ===");
    }

    public void printMenu(Map<Integer, Operation> operations) {
        System.out.println("\nSeleccione una operación:");
        for (Map.Entry<Integer, Operation> entry : operations.entrySet()) {
            Operation op = entry.getValue();
            // ISP: Determinamos el tipo basado en la interfaz que implementa
            String type = op instanceof BinaryOperation ? "Binaria" : "Unaria";
            System.out.println(entry.getKey() + ". " + op.getName() + " (" + type + ")");
        }
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    public void printResult(Number result) {
        System.out.println("Resultado: " + result);
    }

    public void printError(String message) {
        System.out.println("Error: " + message);
    }

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void promptForNumber(String label) {
        System.out.print(label);
    }
}
