package com.riwi.talent.model;

public final class Gerente extends Empleado {

    private double presupuestoMensual;

    public Gerente(byte antiguedad, short idEmpleado, int edad, long salarioBase,
                   float bonoMensual, double puntajeTest, char genero,
                   boolean esActivo, String nombre, String idUnico, int idSede,
                   double presupuestoMensual) {
        super(antiguedad, idEmpleado, edad, salarioBase, bonoMensual, puntajeTest,
                genero, esActivo, nombre, idUnico, idSede);
        this.presupuestoMensual = presupuestoMensual;
    }

    public double getPresupuestoMensual() {
        return presupuestoMensual;
    }

    public void setPresupuestoMensual(double presupuestoMensual) {
        this.presupuestoMensual = presupuestoMensual;
    }

    @Override
    public String describirRol() {
        return "Gerente - Presupuesto mensual: " + presupuestoMensual;
    }

    @Override
    public double calcularBonoAscenso() {
        return super.calcularBonoAscenso() + 500_000;
    }
}
