package com.talent.hub;

public class Main {
    public static void main(String[] args) {
        // PRESENTACIÓN: Text Block (Task 2)
        System.out.println("""
            =========================================
               SISTEMA: CORPORATE TALENT HUB v1.0
               Estado: Desarrollo Arquitectura Core
            =========================================
            """);

        // INSTANCIAS (Task 4)
        Empleado emp = new Empleado(null); // String nulo a propósito
        EmpresaRecord empresa = new EmpresaRecord("Global Tech", "900-1", 2020);

        // LÓGICA ARITMÉTICA Y PRECEDENCIA (Task 3)
        double salario = calcularSalarioFinal(3000000, 100000);
        System.out.println("Salario calculado: " + salario);

        // BONO EXTRA (Módulo %)
        if (emp.idEmpleado % 2 == 0) {
            System.out.println("Aplica bono extra por ID par.");
        }

        // LABORATORIO DE NULOS (Task 4)
        try {
            System.out.println("Validando nombre: " + emp.nombreCompleto.toUpperCase());
        } catch (NullPointerException e) {
            System.out.println("\n--- DIAGNÓSTICO HELPFUL NPE (Java 17+) ---");
            System.out.println("Error: " + e.getMessage());

        }
    }

    public static double calcularSalarioFinal(double base, double bono) {
        // Precedencia: 1. Paréntesis 2. Multiplicación 3. Suma/Resta
        return (base + (bono * 1.10)) - (base * 0.05);
    }
}