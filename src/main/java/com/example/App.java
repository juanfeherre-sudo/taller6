package com.example;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Calculadora SoLiD ===");

        while (running) {
            System.out.println("\nSeleccione una operación:");
            System.out.println("1. Suma (Binaria)");
            System.out.println("2. Resta (Binaria)");
            System.out.println("3. Multiplicación (Binaria)");
            System.out.println("4. División (Binaria)");
            System.out.println("5. Raíz Cuadrada (Unaria)");
            System.out.println("6. Logaritmo Natural (Unaria)");
            System.out.println("7. Salir");
            System.out.print("Opción: ");

            int opcion;
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
                continue;
            }

            if (opcion == 7) {
                running = false;
                System.out.println("Saliendo de la Calculadora SoLiD...");
                continue;
            }

            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Ingrese el primer número entero: ");
                int num1 = leerEntero(scanner);
                System.out.print("Ingrese el segundo número entero: ");
                int num2 = leerEntero(scanner);

                try {
                    switch (opcion) {
                        case 1: System.out.println("Resultado: " + sumar(num1, num2)); break;
                        case 2: System.out.println("Resultado: " + restar(num1, num2)); break;
                        case 3: System.out.println("Resultado: " + multiplicar(num1, num2)); break;
                        case 4: System.out.println("Resultado: " + dividir(num1, num2)); break;
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (opcion == 5 || opcion == 6) {
                System.out.print("Ingrese un número entero: ");
                int num = leerEntero(scanner);

                try {
                    switch (opcion) {
                        case 5: System.out.println("Resultado: " + raizCuadrada(num)); break;
                        case 6: System.out.println("Resultado: " + logaritmoNatural(num)); break;
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else {
                System.out.println("Opción no válida.");
            }
        }
        scanner.close();
    }

    private static int leerEntero(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Por favor ingrese un número entero: ");
            }
        }
    }

    // Operaciones
    public static int sumar(int a, int b) { return a + b; }
    public static int restar(int a, int b) { return a - b; }
    public static int multiplicar(int a, int b) { return a * b; }
    public static double dividir(int a, int b) {
        if (b == 0) throw new IllegalArgumentException("No se puede dividir por cero.");
        return (double) a / b;
    }
    public static double raizCuadrada(int a) {
        if (a < 0) throw new IllegalArgumentException("No se puede calcular la raíz cuadrada de un número negativo.");
        return Math.sqrt(a);
    }
    public static double logaritmoNatural(int a) {
        if (a <= 0) throw new IllegalArgumentException("El logaritmo natural solo está definido para números mayores que cero.");
        return Math.log(a);
    }
}
