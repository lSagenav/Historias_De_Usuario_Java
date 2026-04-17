package com.talent.hub.model;

public final class Gerente extends Empleado {

    private final double presupuestoMensual;

    public Gerente(byte antiguedad, short idEmpleado, int edad, long salarioBase,
                   float bonoMensual, double puntajeTest, char genero,
                   boolean esActivo, String nombre, String idUnico,
                   int idSede, String correoCorporativo, double presupuestoMensual) {
        super(antiguedad, idEmpleado, edad, salarioBase, bonoMensual, puntajeTest,
                genero, esActivo, nombre, idUnico, idSede, correoCorporativo);
        this.presupuestoMensual = presupuestoMensual;
    }

    public double getPresupuestoMensual() {
        return presupuestoMensual;
    }

    @Override
    public String describirRol() {
        return "Gerente - Presupuesto mensual: " + presupuestoMensual;
    }

    @Override
    public double calcularBonoAscenso() {
        double bonoBase = super.calcularBonoAscenso();
        return bonoBase + 500_000;
    }
}
