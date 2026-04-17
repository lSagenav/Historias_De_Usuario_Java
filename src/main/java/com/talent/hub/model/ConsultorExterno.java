package com.talent.hub.model;

public final class ConsultorExterno extends Persona {

    private final String empresaAsociada;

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

    @Override
    public String toString() {
        return "ConsultorExterno{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", genero=" + genero +
                ", empresaAsociada='" + empresaAsociada + '\'' +
                '}';
    }
}
