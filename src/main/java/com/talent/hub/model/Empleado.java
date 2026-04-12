package com.talent.hub.model;

public class Empleado {
    private byte antiguedad;
    private short idEmpleado;
    private int edad;
    private long salarioBase;
    private float bonoMensual;
    private double puntajeTest;
    private char genero;
    private boolean esActivo;
    private String nombre;
    private String idUnico;
    private int idSede;
    private String correoCorporativo;

    public Empleado(byte antiguedad, short idEmpleado, int edad, long salarioBase,
                    float bonoMensual, double puntajeTest, char genero,
                    boolean esActivo, String nombre, String idUnico,
                    int idSede, String correoCorporativo) {
        this.antiguedad = antiguedad;
        this.idEmpleado = idEmpleado;
        this.edad = edad;
        this.salarioBase = salarioBase;
        this.bonoMensual = bonoMensual;
        this.puntajeTest = puntajeTest;
        this.genero = genero;
        this.esActivo = esActivo;
        this.nombre = nombre;
        this.idUnico = idUnico;
        this.idSede = idSede;
        this.correoCorporativo = correoCorporativo;
    }

    public double calcularSalarioFinal() {
        // Orden de evaluación en Java:
        // 1) Paréntesis internos
        // 2) Multiplicación
        // 3) Suma y resta
        return (salarioBase + (bonoMensual * 1.10)) - (salarioBase * 0.05);
    }

    public boolean tieneBonoExtraPorIdPar() {
        return idEmpleado % 2 == 0;
    }

    public boolean validarElegibilidad() {
        // Precedencia lógica: ! -> && -> ||
        return (puntajeTest > 85 && edad < 30) || (idSede == 1 && !esActivo);
    }

    public void actualizarBono(float incremento) {
        bonoMensual += incremento;
    }

    public String obtenerCategoriaSalarial() {
        // Switch Expression moderna (Java 17/21).
        // Más segura que el switch legacy porque evita el fall-through.
        return switch ((int) salarioBase) {
            case 0 -> "Salario no válido";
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

    public String diagnosticarCorreoNulo() {
        // En Java 14+, Helpful NullPointerExceptions indica qué referencia fue null.
        // En Java 8 el diagnóstico era mucho menos descriptivo.
        try {
            return correoCorporativo.toUpperCase();
        } catch (NullPointerException e) {
            return "Diagnóstico de nulos: " + e.getMessage();
        }
    }

    public byte getAntiguedad() {
        return antiguedad;
    }

    public short getIdEmpleado() {
        return idEmpleado;
    }

    public int getEdad() {
        return edad;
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

    public char getGenero() {
        return genero;
    }

    public boolean isEsActivo() {
        return esActivo;
    }

    public String getNombre() {
        return nombre;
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

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", idUnico='" + idUnico + '\'' +
                ", idEmpleado=" + idEmpleado +
                ", edad=" + edad +
                ", salarioBase=" + salarioBase +
                ", bonoMensual=" + bonoMensual +
                ", puntajeTest=" + puntajeTest +
                ", genero=" + genero +
                ", activo=" + esActivo +
                ", idSede=" + idSede +
                '}';
    }
}
