package com.riwi.talent.model;

public final class Desarrollador extends Empleado {

    private String lenguajePrincipal;

    public Desarrollador(byte antiguedad, short idEmpleado, int edad, long salarioBase,
                         float bonoMensual, double puntajeTest, char genero,
                         boolean esActivo, String nombre, String idUnico, int idSede,
                         String lenguajePrincipal) {
        super(antiguedad, idEmpleado, edad, salarioBase, bonoMensual, puntajeTest,
                genero, esActivo, nombre, idUnico, idSede);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    public void setLenguajePrincipal(String lenguajePrincipal) {
        this.lenguajePrincipal = lenguajePrincipal;
    }

    @Override
    public String describirRol() {
        return "Desarrollador - Lenguaje principal: " + lenguajePrincipal;
    }

    @Override
    public double calcularBonoAscenso() {
        return super.calcularBonoAscenso() + 200_000;
    }
}
