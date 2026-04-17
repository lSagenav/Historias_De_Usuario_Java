package com.talent.hub.interfaces;

public interface Promocionable {

    double calcularBonoAscenso();

    default void registrarLogPromocion(String nombreEmpleado) {
        System.out.println("[LOG] Se calculó bono de ascenso para: " + nombreEmpleado);
    }
}
