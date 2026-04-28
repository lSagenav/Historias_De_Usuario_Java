package com.riwi.talent.controller;

import com.riwi.talent.model.Desarrollador;
import com.riwi.talent.model.DesempenoReport;
import com.riwi.talent.model.Empleado;
import com.riwi.talent.model.EmpleadoDAO;
import com.riwi.talent.model.EmpleadoDAOImpl;
import com.riwi.talent.model.Gerente;
import com.riwi.talent.model.Persona;

import java.util.List;
import java.util.Optional;

public class EmpleadoController {

    private final EmpleadoDAO empleadoDAO;

    public EmpleadoController() {
        this.empleadoDAO = new EmpleadoDAOImpl();
    }

    public boolean guardarEmpleado(Empleado empleado) {
        return empleadoDAO.insertar(empleado);
    }

    public List<Empleado> listarEmpleados() {
        return empleadoDAO.listar();
    }

    public Optional<Empleado> buscarEmpleado(String idUnico) {
        return empleadoDAO.buscarPorId(idUnico);
    }

    public boolean actualizarEmpleado(Empleado empleado) {
        return empleadoDAO.actualizar(empleado);
    }

    public boolean eliminarEmpleado(String idUnico) {
        return empleadoDAO.eliminar(idUnico);
    }

    public List<DesempenoReport> obtenerReportesDesempeno() {
        return empleadoDAO.listarReportesDesempeno();
    }

    public String validarRolLegacy(Persona persona) {
        if (persona instanceof Desarrollador) {
            Desarrollador des = (Desarrollador) persona;
            return "Legacy -> Desarrollador con lenguaje: " + des.getLenguajePrincipal();
        } else if (persona instanceof Gerente) {
            Gerente ger = (Gerente) persona;
            return "Legacy -> Gerente con presupuesto: " + ger.getPresupuestoMensual();
        }
        return "Legacy -> Otro tipo de persona: " + persona.describirRol();
    }

    public String validarRolModerno(Persona persona) {
        if (persona instanceof Desarrollador des) {
            return "Moderno -> Desarrollador con lenguaje: " + des.getLenguajePrincipal();
        } else if (persona instanceof Gerente ger) {
            return "Moderno -> Gerente con presupuesto: " + ger.getPresupuestoMensual();
        }
        return "Moderno -> Otro tipo de persona: " + persona.describirRol();
    }

    public String generarReporteConsolidado() {
        List<Empleado> empleados = listarEmpleados();
        if (empleados.isEmpty()) {
            return "No hay empleados registrados en la base de datos.";
        }

        double promedioSalarios = empleados.stream()
                .mapToLong(Empleado::getSalarioBase)
                .average()
                .orElse(0);

        return """
                ============================================================
                        REPORTE CONSOLIDADO - CORPORATE TALENT HUB
                ============================================================
                Total empleados registrados: %d
                Promedio de salarios base: %.2f
                ============================================================
                """.formatted(empleados.size(), promedioSalarios);
    }
}
