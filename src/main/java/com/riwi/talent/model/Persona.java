package com.riwi.talent.model;

/*
 * Legacy Java 8/11:
 * Una clase abstracta abierta permite que cualquier clase extienda la jerarquía.
 *
 * Java 17/21:
 * Una sealed class restringe explícitamente qué clases pueden heredar.
 * Esto protege el dominio y hace más segura la API del sistema.
 */
public sealed abstract class Persona permits Empleado, ConsultorExterno {

    protected String nombre;
    protected int edad;
    protected char genero;

    protected Persona(String nombre, int edad, char genero) {
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public char getGenero() {
        return genero;
    }

    public abstract String describirRol();
}
