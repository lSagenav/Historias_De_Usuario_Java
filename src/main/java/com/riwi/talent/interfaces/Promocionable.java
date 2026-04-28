package com.riwi.talent.interfaces;

public interface Promocionable {

    double calcularBonoAscenso();

    default void registrarLogPromocion(String nombreEmpleado) {
        System.out.println("[LOG] Se calculó bono de ascenso para: " + nombreEmpleado);
    }
}
