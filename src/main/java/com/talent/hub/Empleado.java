package com.talent.hub;

public class Empleado {
    // Declaración de los 8 tipos primitivos (Task 2)
    byte edad = 30;
    short codigoOficina = 1024;
    int idEmpleado = 5566;
    long salarioBase = 4500000L;    // Sufijo L para Long
    float bonoVariable = 250.75f;    // Sufijo f para Float
    double deducciones = 120.50;
    char seccion = 'B';
    boolean esActivo = true;

    // Tipo String (Objeto) para el laboratorio de nulos
    public String nombreCompleto;

    public Empleado(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
}