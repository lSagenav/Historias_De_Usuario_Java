package com.talent.hub.service;

import com.talent.hub.model.Empleado;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class EmpleadoService {

    private final ArrayList<Empleado> empleados = new ArrayList<>();
    private final HashMap<String, Empleado> empleadosPorId = new HashMap<>();

    public void cargarDatosIniciales() {
        agregarEmpleado(new Empleado((byte) 2, (short) 1001, 24, 2_500_000L,
                250_000.0f, 88.5, 'F', true,
                "Laura Gómez", "EMP-001", 1, "laura@corp.com"));

        agregarEmpleado(new Empleado((byte) 1, (short) 1002, 29, 3_200_000L,
                300_000.0f, 91.0, 'M', true,
                "Carlos Pérez", "EMP-002", 2, "carlos@corp.com"));

        agregarEmpleado(new Empleado((byte) 3, (short) 1003, 31, 4_100_000L,
                280_000.0f, 79.4, 'F', false,
                "Ana Martínez", "EMP-003", 3, null));
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
        empleadosPorId.put(empleado.getIdUnico(), empleado);
    }

    public List<Empleado> listarEmpleados() {
        return empleados;
    }

    public Empleado buscarPorId(String idUnico) {
        return empleadosPorId.get(idUnico);
    }

    public boolean eliminarPorId(String idUnico) {
        Empleado eliminado = empleadosPorId.remove(idUnico);
        if (eliminado != null) {
            empleados.remove(eliminado);
            return true;
        }
        return false;
    }

    public int eliminarPorPuntajeMinimo(double puntajeMinimo) {
        int cantidadAntes = empleados.size();

        empleados.removeIf(emp -> emp.getPuntajeTest() < puntajeMinimo);

        reconstruirIndice();
        return cantidadAntes - empleados.size();
    }

    public double calcularPromedioSalarios() {
        if (empleados.isEmpty()) {
            return 0;
        }

        double suma = 0;
        for (var emp : empleados) {
            suma += emp.getSalarioBase();
        }
        return suma / empleados.size();
    }

    public int totalEmpleados() {
        return empleados.size();
    }

    public String obtenerResumenColeccionesJava21() {
        if (empleados.isEmpty()) {
            return "No hay empleados registrados.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Primer empleado: ").append(empleados.getFirst()).append(System.lineSeparator());
        sb.append("Último empleado: ").append(empleados.getLast()).append(System.lineSeparator());
        sb.append(System.lineSeparator()).append("Lista en orden inverso:").append(System.lineSeparator());

        for (var emp : empleados.reversed()) {
            sb.append(emp).append(System.lineSeparator());
        }

        /*
         * Legacy Java 8/11:
         * lista.get(0)
         * lista.get(lista.size() - 1)
         *
         * Java 21 mejora legibilidad y reduce errores de índice.
         */
        return sb.toString();
    }

    public double[][] generarMatrizDesempeno() {
        int cantidad = empleados.size();
        double[][] matriz = new double[cantidad][3];

        for (int i = 0; i < cantidad; i++) {
            double base = empleados.get(i).getPuntajeTest();
            matriz[i][0] = base - 4.0;
            matriz[i][1] = base;
            matriz[i][2] = base + 2.5;
        }

        return matriz;
    }

    public String generarReporteDesempeno() {
        if (empleados.isEmpty()) {
            return "No hay empleados registrados para generar matriz de desempeño.";
        }

        double[][] matriz = generarMatrizDesempeno();
        StringBuilder sb = new StringBuilder("=== MATRIZ DE DESEMPEÑO ===\n");

        for (int i = 0; i < matriz.length; i++) {
            double suma = 0;
            sb.append(empleados.get(i).getNombre()).append(" -> ");

            for (int j = 0; j < matriz[i].length; j++) {
                sb.append(matriz[i][j]);
                if (j < matriz[i].length - 1) {
                    sb.append(" | ");
                }
                suma += matriz[i][j];
            }

            double promedio = suma / matriz[i].length;
            int puntajeSimplificado = (int) promedio;
            String promocion = promedio >= 85 ? "Promociona" : "No promociona";

            sb.append(" -> Promedio: ").append(promedio)
                    .append(" -> Puntaje simplificado: ").append(puntajeSimplificado)
                    .append(" -> Estado: ").append(promocion)
                    .append("\n");
        }

        return sb.toString();
    }

    private void reconstruirIndice() {
        empleadosPorId.clear();
        for (var emp : empleados) {
            empleadosPorId.put(emp.getIdUnico(), emp);
        }
    }
}
