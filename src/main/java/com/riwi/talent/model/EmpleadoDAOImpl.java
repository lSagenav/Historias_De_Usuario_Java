package com.riwi.talent.model;

import com.riwi.talent.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmpleadoDAOImpl implements EmpleadoDAO {

    @Override
    public boolean insertar(Empleado empleado) {
        String sql = """
                INSERT INTO empleados (
                    id_unico, nombre, edad, genero, antiguedad, id_empleado,
                    salario_base, bono_mensual, puntaje_test, es_activo, id_sede,
                    rol, lenguaje_principal, presupuesto_mensual, correo_corporativo
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            cargarParametrosComunes(ps, empleado);

            if (empleado instanceof Desarrollador des) {
                ps.setString(12, "DESARROLLADOR");
                ps.setString(13, des.getLenguajePrincipal());
                ps.setNull(14, java.sql.Types.DOUBLE);
            } else if (empleado instanceof Gerente ger) {
                ps.setString(12, "GERENTE");
                ps.setNull(13, java.sql.Types.VARCHAR);
                ps.setDouble(14, ger.getPresupuestoMensual());
            } else {
                ps.setString(12, "EMPLEADO");
                ps.setNull(13, java.sql.Types.VARCHAR);
                ps.setNull(14, java.sql.Types.DOUBLE);
            }
            ps.setString(15, empleado.getCorreoCorporativo());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Empleado> listar() {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM empleados ORDER BY id_empleado";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                empleados.add(mapearEmpleado(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
        return empleados;
    }

    @Override
    public Optional<Empleado> buscarPorId(String idUnico) {
        String sql = "SELECT * FROM empleados WHERE id_unico = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idUnico);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearEmpleado(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar empleado: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public boolean actualizar(Empleado empleado) {
        String sql = """
                UPDATE empleados SET
                    nombre = ?, edad = ?, genero = ?, antiguedad = ?, id_empleado = ?,
                    salario_base = ?, bono_mensual = ?, puntaje_test = ?, es_activo = ?,
                    id_sede = ?, rol = ?, lenguaje_principal = ?, presupuesto_mensual = ?,
                    correo_corporativo = ?
                WHERE id_unico = ?
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, empleado.getNombre());
            ps.setInt(2, empleado.getEdad());
            ps.setString(3, String.valueOf(empleado.getGenero()));
            ps.setByte(4, empleado.getAntiguedad());
            ps.setShort(5, empleado.getIdEmpleado());
            ps.setLong(6, empleado.getSalarioBase());
            ps.setFloat(7, empleado.getBonoMensual());
            ps.setDouble(8, empleado.getPuntajeTest());
            ps.setBoolean(9, empleado.isEsActivo());
            ps.setInt(10, empleado.getIdSede());

            if (empleado instanceof Desarrollador des) {
                ps.setString(11, "DESARROLLADOR");
                ps.setString(12, des.getLenguajePrincipal());
                ps.setNull(13, java.sql.Types.DOUBLE);
            } else if (empleado instanceof Gerente ger) {
                ps.setString(11, "GERENTE");
                ps.setNull(12, java.sql.Types.VARCHAR);
                ps.setDouble(13, ger.getPresupuestoMensual());
            } else {
                ps.setString(11, "EMPLEADO");
                ps.setNull(12, java.sql.Types.VARCHAR);
                ps.setNull(13, java.sql.Types.DOUBLE);
            }

            ps.setString(14, empleado.getCorreoCorporativo());
            ps.setString(15, empleado.getIdUnico());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(String idUnico) {
        String sql = "DELETE FROM empleados WHERE id_unico = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idUnico);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar empleado: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<DesempenoReport> listarReportesDesempeno() {
        List<DesempenoReport> reportes = new ArrayList<>();
        String sql = """
                SELECT id_empleado,
                       (puntaje_test + 100.0) / 2.0 AS promedio,
                       CASE
                           WHEN (puntaje_test + 100.0) / 2.0 >= 90 THEN 'Desempeño sobresaliente'
                           WHEN (puntaje_test + 100.0) / 2.0 >= 80 THEN 'Buen desempeño'
                           ELSE 'Debe mejorar'
                       END AS feedback
                FROM empleados
                ORDER BY promedio DESC
                """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                reportes.add(new DesempenoReport(
                        rs.getInt("id_empleado"),
                        rs.getDouble("promedio"),
                        rs.getString("feedback")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al generar reportes: " + e.getMessage());
        }
        return reportes;
    }

    private void cargarParametrosComunes(PreparedStatement ps, Empleado empleado) throws SQLException {
        ps.setString(1, empleado.getIdUnico());
        ps.setString(2, empleado.getNombre());
        ps.setInt(3, empleado.getEdad());
        ps.setString(4, String.valueOf(empleado.getGenero()));
        ps.setByte(5, empleado.getAntiguedad());
        ps.setShort(6, empleado.getIdEmpleado());
        ps.setLong(7, empleado.getSalarioBase());
        ps.setFloat(8, empleado.getBonoMensual());
        ps.setDouble(9, empleado.getPuntajeTest());
        ps.setBoolean(10, empleado.isEsActivo());
        ps.setInt(11, empleado.getIdSede());
    }

    private Empleado mapearEmpleado(ResultSet rs) throws SQLException {
        String rol = rs.getString("rol");

        Empleado empleado = switch (rol) {
            case "DESARROLLADOR" -> new Desarrollador(
                    rs.getByte("antiguedad"),
                    rs.getShort("id_empleado"),
                    rs.getInt("edad"),
                    rs.getLong("salario_base"),
                    rs.getFloat("bono_mensual"),
                    rs.getDouble("puntaje_test"),
                    rs.getString("genero").charAt(0),
                    rs.getBoolean("es_activo"),
                    rs.getString("nombre"),
                    rs.getString("id_unico"),
                    rs.getInt("id_sede"),
                    rs.getString("lenguaje_principal")
            );
            case "GERENTE" -> new Gerente(
                    rs.getByte("antiguedad"),
                    rs.getShort("id_empleado"),
                    rs.getInt("edad"),
                    rs.getLong("salario_base"),
                    rs.getFloat("bono_mensual"),
                    rs.getDouble("puntaje_test"),
                    rs.getString("genero").charAt(0),
                    rs.getBoolean("es_activo"),
                    rs.getString("nombre"),
                    rs.getString("id_unico"),
                    rs.getInt("id_sede"),
                    rs.getDouble("presupuesto_mensual")
            );
            default -> new Empleado(
                    rs.getByte("antiguedad"),
                    rs.getShort("id_empleado"),
                    rs.getInt("edad"),
                    rs.getLong("salario_base"),
                    rs.getFloat("bono_mensual"),
                    rs.getDouble("puntaje_test"),
                    rs.getString("genero").charAt(0),
                    rs.getBoolean("es_activo"),
                    rs.getString("nombre"),
                    rs.getString("id_unico"),
                    rs.getInt("id_sede")
            );
        };

        empleado.setCorreoCorporativo(rs.getString("correo_corporativo"));
        return empleado;
    }
}
