package com.talent.hub;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    // METODO PRINCIPAL: Punto de entrada del sistema
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("""
                \n=========================================
                   MENU CORPORATE TALENT HUB (Week 2)
                =========================================
                1. Registrar desempeño (Matrices & Casting)
                2. Calcular Categoría Salarial (Modern Switch)
                3. Salir
                Seleccione una opción:""");

            try {
                // Tipado inferido (Task 2)
                var entrada = teclado.next();
                opcion = Integer.parseInt(entrada);

                // TASK 1: Sintaxis Legacy (Java 8)
                switch (opcion) {
                    case 1:
                        procesarDesempeno(); // Llamada al método de la Task 3
                        break;
                    case 2:
                        System.out.print("Ingrese nivel de empleado (1-3): ");
                        var nivel = teclado.nextInt();
                        // Llamada al método moderno
                        System.out.println("Resultado: " + obtenerCategoriaSalarial(nivel));
                        break;
                    case 3:
                        System.out.println("Cerrando sesión en Corporate Talent Hub...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error: Entrada no válida. Use números enteros.");
                opcion = 0; // Reiniciar para no salir del bucle
            }

        } while (opcion != 3);
    }

    /**
     * TASK 1: Sintaxis Moderna (Java 17/21)
     * Switch Expression: Más breve y sin riesgo de fall-through.
     */
    public static String obtenerCategoriaSalarial(int nivel) {
        return switch (nivel) {
            case 1 -> "Junior Coder";
            case 2 -> "Senior Developer";
            case 3 -> "Tech Lead";
            default -> "Trainee / External";
        };
    }

    /**
     * TASK 3: Matrices y Casting
     * Maneja datos multidimensionales y conversión de tipos.
     */
    public static void procesarDesempeno() {
        Scanner sc = new Scanner(System.in);
        // Matriz: 3 Empleados x 3 Notas (Task 3)
        double[][] notas = new double[3][3];



        for (int i = 0; i < notas.length; i++) {
            System.out.println("\nEvaluando Empleado #" + (i + 1));
            double suma = 0;

            for (int j = 0; j < notas[i].length; j++) {
                try {
                    System.out.print("  Nota Trimestre " + (j + 1) + ": ");
                    var valor = sc.nextDouble();
                    notas[i][j] = valor;
                    suma += valor;
                } catch (InputMismatchException e) {
                    System.out.println("  Dato inválido. Se asigna 0.0");
                    sc.next();
                }
            }

            double promedio = suma / 3;
            // TASK 3: Casting explícito (Pérdida de precisión)
            int puntajeInt = (int) promedio;

            // TASK 4: Operador Ternario
            String resultado = (promedio >= 3.0) ? "APROBADO" : "REPROBADO";

            System.out.println("  > Promedio: " + promedio);
            System.out.println("  > Puntaje (Casting): " + puntajeInt);
            System.out.println("  > Veredicto: " + resultado);
        }
    }
}