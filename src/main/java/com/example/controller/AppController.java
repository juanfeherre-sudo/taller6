package com.example.controller;

import com.example.math.*;
import com.example.ui.ConsoleMenu;
import com.example.ui.InputReader;
import java.util.LinkedHashMap;
import java.util.Map;

public class AppController {
    private final ConsoleMenu menu;
    private final InputReader input;
    private final Map<Integer, Operation> operations;

    public AppController() {
        this.menu = new ConsoleMenu();
        this.input = new InputReader(menu);
        this.operations = new LinkedHashMap<>();
        
        operations.put(1, new Suma());
        operations.put(2, new Resta());
        operations.put(3, new Multiplicacion());
        operations.put(4, new Division());
        operations.put(5, new RaizCuadrada());
        operations.put(6, new LogaritmoNatural());
    }

    public void run() {
        boolean running = true;
        menu.printWelcome();

        while (running) {
            menu.printMenu(operations);
            int opcion = input.readOption();

            if (opcion == -1) {
                menu.printMessage("Por favor, ingrese un número válido.");
                continue;
            }

            if (opcion == 0) {
                running = false;
                menu.printMessage("Saliendo de la Calculadora SoLiD...");
                continue;
            }

            Operation op = operations.get(opcion);
            
            if (op != null) {
                if (op instanceof BinaryOperation) {
                    BinaryOperation binOp = (BinaryOperation) op;
                    menu.promptForNumber("Ingrese el primer número entero: ");
                    int a = input.readOperand();
                    menu.promptForNumber("Ingrese el segundo número entero: ");
                    int b = input.readOperand();

                    if (binOp.isValid(a, b)) {
                        menu.printResult(binOp.execute(a, b));
                    } else {
                        menu.printError(binOp.getValidationErrorMessage());
                    }
                } else if (op instanceof UnaryOperation) {
                    UnaryOperation unOp = (UnaryOperation) op;
                    menu.promptForNumber("Ingrese el número entero: ");
                    int a = input.readOperand();

                    if (unOp.isValid(a)) {
                        menu.printResult(unOp.execute(a));
                    } else {
                        menu.printError(unOp.getValidationErrorMessage());
                    }
                }
            } else {
                menu.printMessage("Opción no válida.");
            }
        }
        input.close();
    }
}
