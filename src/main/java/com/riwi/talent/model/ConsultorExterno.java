package com.riwi.talent.model;

public final class ConsultorExterno extends Persona {

    private String empresaAsociada;

    public ConsultorExterno(String nombre, int edad, char genero, String empresaAsociada) {
        super(nombre, edad, genero);
        this.empresaAsociada = empresaAsociada;
    }

    public String getEmpresaAsociada() {
        return empresaAsociada;
    }

    @Override
    public String describirRol() {
        return "Consultor externo de: " + empresaAsociada;
    }
}
