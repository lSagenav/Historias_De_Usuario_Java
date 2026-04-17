package com.talent.hub.model;

public final class Desarrollador extends Empleado {

    private final String lenguajePrincipal;

    public Desarrollador(byte antiguedad, short idEmpleado, int edad, long salarioBase,
                         float bonoMensual, double puntajeTest, char genero,
                         boolean esActivo, String nombre, String idUnico,
                         int idSede, String correoCorporativo, String lenguajePrincipal) {
        super(antiguedad, idEmpleado, edad, salarioBase, bonoMensual, puntajeTest,
                genero, esActivo, nombre, idUnico, idSede, correoCorporativo);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    @Override
    public String describirRol() {
        return "Desarrollador - Lenguaje principal: " + lenguajePrincipal;
    }

    @Override
    public double calcularBonoAscenso() {
        double bonoBase = super.calcularBonoAscenso();
        return bonoBase + 200_000;
    }
}
