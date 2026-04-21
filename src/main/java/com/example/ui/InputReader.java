package com.example.ui;

import java.util.Scanner;

public class InputReader {
    private final Scanner scanner;
    private final ConsoleMenu menu;

    public InputReader(ConsoleMenu menu) {
        this.scanner = new Scanner(System.in);
        this.menu = menu;
    }

    public int readOption() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Opción inválida
        }
    }

    public int readOperand() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                menu.promptForNumber("Entrada inválida. Por favor ingrese un número entero: ");
            }
        }
    }

    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
