package com.riwi.talent.model;

import com.riwi.talent.interfaces.Promocionable;

public non-sealed class Empleado extends Persona implements Promocionable {

    private byte antiguedad;
    private short idEmpleado;
    private long salarioBase;
    private float bonoMensual;
    private double puntajeTest;
    private boolean esActivo;
    private String idUnico;
    private int idSede;
    private String correoCorporativo;

    public Empleado(byte antiguedad, short idEmpleado, int edad, long salarioBase,
                    float bonoMensual, double puntajeTest, char genero,
                    boolean esActivo, String nombre, String idUnico, int idSede) {
        super(nombre, edad, genero);
        this.antiguedad = antiguedad;
        this.idEmpleado = idEmpleado;
        this.salarioBase = salarioBase;
        this.bonoMensual = bonoMensual;
        this.puntajeTest = puntajeTest;
        this.esActivo = esActivo;
        this.idUnico = idUnico;
        this.idSede = idSede;
        this.correoCorporativo = nombre.toLowerCase().replace(" ", ".") + "@talenthub.com";
    }

    public double calcularSalarioFinal() {
        // Precedencia: Paréntesis -> Multiplicación -> Suma/Resta
        return (salarioBase + (bonoMensual * 1.10)) - (salarioBase * 0.05);
    }

    public boolean validarElegibilidad() {
        // Precedencia lógica: ! -> && -> ||
        return (puntajeTest > 85 && edad < 30) || (idSede == 1 && !esActivo);
    }

    public boolean tieneBonoExtraPorIdPar() {
        return idEmpleado % 2 == 0;
    }

    public void actualizarBono(float incremento) {
        bonoMensual += incremento;
    }

    public String obtenerCategoriaSalarial() {
        return switch ((int) salarioBase) {
            case 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 -> "Salario no válido";
            default -> {
                if (salarioBase < 2_000_000L) {
                    yield "Junior";
                } else if (salarioBase < 5_000_000L) {
                    yield "Semi Senior";
                } else {
                    yield "Senior";
                }
            }
        };
    }

    @Override
    public double calcularBonoAscenso() {
        double bono = puntajeTest >= 90 ? salarioBase * 0.15 : salarioBase * 0.08;
        registrarLogPromocion(nombre);
        return bono;
    }

    @Override
    public String describirRol() {
        return "Empleado general";
    }

    public String toDisplayString() {
        return """
                Nombre: %s
                ID único: %s
                ID empleado: %d
                Edad: %d
                Salario base: %d
                Bono mensual: %.2f
                Puntaje test: %.2f
                Género: %c
                Activo: %b
                ID sede: %d
                Rol: %s
                """.formatted(
                nombre, idUnico, idEmpleado, edad, salarioBase,
                bonoMensual, puntajeTest, genero, esActivo, idSede, describirRol()
        );
    }

    public byte getAntiguedad() {
        return antiguedad;
    }

    public short getIdEmpleado() {
        return idEmpleado;
    }

    public long getSalarioBase() {
        return salarioBase;
    }

    public float getBonoMensual() {
        return bonoMensual;
    }

    public double getPuntajeTest() {
        return puntajeTest;
    }

    public boolean isEsActivo() {
        return esActivo;
    }

    public String getIdUnico() {
        return idUnico;
    }

    public int getIdSede() {
        return idSede;
    }

    public String getCorreoCorporativo() {
        return correoCorporativo;
    }

    public void setCorreoCorporativo(String correoCorporativo) {
        this.correoCorporativo = correoCorporativo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setGenero(char genero) {
        this.genero = genero;
    }

    public void setAntiguedad(byte antiguedad) {
        this.antiguedad = antiguedad;
    }

    public void setIdEmpleado(short idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public void setSalarioBase(long salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setBonoMensual(float bonoMensual) {
        this.bonoMensual = bonoMensual;
    }

    public void setPuntajeTest(double puntajeTest) {
        this.puntajeTest = puntajeTest;
    }

    public void setEsActivo(boolean esActivo) {
        this.esActivo = esActivo;
    }

    public void setIdUnico(String idUnico) {
        this.idUnico = idUnico;
    }

    public void setIdSede(int idSede) {
        this.idSede = idSede;
    }
}
