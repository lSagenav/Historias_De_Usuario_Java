package com.riwi.talent.model;

import java.util.List;
import java.util.Optional;

public interface EmpleadoDAO {

    boolean insertar(Empleado empleado);

    List<Empleado> listar();

    Optional<Empleado> buscarPorId(String idUnico);

    boolean actualizar(Empleado empleado);

    boolean eliminar(String idUnico);

    List<DesempenoReport> listarReportesDesempeno();
}
