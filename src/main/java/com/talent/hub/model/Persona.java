package com.talent.hub.model;

/*
 * Java 8/11:
 * Una clase abstracta abierta permitía que cualquier clase pudiera extender Persona.
 *
 * Java 17/21:
 * Una sealed class protege el dominio porque restringe explícitamente quién puede heredar.
 * Esto hace el diseño más seguro y controlado, especialmente en APIs y modelos de negocio.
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
