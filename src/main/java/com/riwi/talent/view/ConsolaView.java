package com.riwi.talent.view;

import com.riwi.talent.controller.EmpleadoController;
import com.riwi.talent.model.Desarrollador;
import com.riwi.talent.model.Empleado;
import com.riwi.talent.model.EmpresaRecord;
import com.riwi.talent.model.Gerente;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsolaView {

    private final Scanner scanner = new Scanner(System.in);
    private final EmpleadoController controller = new EmpleadoController();
    private final EmpresaRecord empresa = new EmpresaRecord("Corporate Talent Hub", "900123456-7", 2024);

    public void iniciar() {
        mostrarEncabezado();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> registrarDesarrollador();
                case 2 -> registrarGerente();
                case 3 -> listarEmpleados();
                case 4 -> buscarEmpleado();
                case 5 -> actualizarEmpleado();
                case 6 -> eliminarEmpleado();
                case 7 -> mostrarReportesDesempeno();
                case 8 -> mostrarReporteConsolidado();
                case 9 -> validarRoles();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void mostrarEncabezado() {
        String encabezado = """
                ============================================================
                        CORPORATE TALENT HUB - MVC + JDBC
                ============================================================
                Empresa: %s
                NIT: %s
                Año de fundación: %d
                Arquitectura actual: Modelo - Vista - Controlador
                Persistencia: MySQL con JDBC moderno
                ============================================================
                """.formatted(empresa.nombre(), empresa.nit(), empresa.anioFundacion());

        System.out.println(encabezado);
    }

    private void mostrarMenu() {
        System.out.println("""
                1. Registrar desarrollador
                2. Registrar gerente
                3. Listar empleados
                4. Buscar empleado por ID único
                5. Actualizar empleado
                6. Eliminar empleado
                7. Mostrar reportes de desempeño
                8. Mostrar reporte consolidado
                9. Validar roles legacy vs moderno
                0. Salir
                """);
    }

    private void registrarDesarrollador() {
        try {
            System.out.println("=== Registro de Desarrollador ===");
            var base = capturarDatosBase();
            System.out.print("Lenguaje principal: ");
            var lenguaje = scanner.nextLine();

            var empleado = new Desarrollador(
                    base.antiguedad(), base.idEmpleado(), base.edad(), base.salarioBase(),
                    base.bonoMensual(), base.puntajeTest(), base.genero(), base.esActivo(),
                    base.nombre(), base.idUnico(), base.idSede(), lenguaje
            );

            boolean guardado = controller.guardarEmpleado(empleado);
            System.out.println(guardado ? "Desarrollador guardado en BD." : "No se pudo guardar el desarrollador.");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Verifica tipos de dato.");
            scanner.nextLine();
        }
    }

    private void registrarGerente() {
        try {
            System.out.println("=== Registro de Gerente ===");
            var base = capturarDatosBase();
            System.out.print("Presupuesto mensual: ");
            double presupuesto = scanner.nextDouble();
            scanner.nextLine();

            var empleado = new Gerente(
                    base.antiguedad(), base.idEmpleado(), base.edad(), base.salarioBase(),
                    base.bonoMensual(), base.puntajeTest(), base.genero(), base.esActivo(),
                    base.nombre(), base.idUnico(), base.idSede(), presupuesto
            );

            boolean guardado = controller.guardarEmpleado(empleado);
            System.out.println(guardado ? "Gerente guardado en BD." : "No se pudo guardar el gerente.");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Verifica tipos de dato.");
            scanner.nextLine();
        }
    }

    private void listarEmpleados() {
        var empleados = controller.listarEmpleados();
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        for (var emp : empleados) {
            System.out.println(emp.toDisplayString());
            System.out.println("Categoría salarial: " + emp.obtenerCategoriaSalarial());
            System.out.println("Salario final: " + emp.calcularSalarioFinal());
            System.out.println("Elegible: " + (emp.validarElegibilidad() ? "Sí" : "No"));
            System.out.println("Promoción: " + (emp.getPuntajeTest() >= 85 ? "Promociona" : "No promociona"));
            System.out.println("Bono ascenso: " + emp.calcularBonoAscenso());
            System.out.println("ID par con bono extra: " + (emp.tieneBonoExtraPorIdPar() ? "Sí" : "No"));
            System.out.println("------------------------------------------------");
        }
    }

    private void buscarEmpleado() {
        System.out.print("Ingrese el ID único: ");
        var id = scanner.nextLine();
        var empleado = controller.buscarEmpleado(id);

        if (empleado.isPresent()) {
            System.out.println("Empleado encontrado:");
            System.out.println(empleado.get().toDisplayString());
        } else {
            System.out.println("No existe un empleado con ese ID.");
        }
    }

    private void actualizarEmpleado() {
        System.out.print("Ingrese el ID único del empleado a actualizar: ");
        var id = scanner.nextLine();
        var encontrado = controller.buscarEmpleado(id);

        if (encontrado.isEmpty()) {
            System.out.println("No existe un empleado con ese ID.");
            return;
        }

        var actual = encontrado.get();
        System.out.println("Actualizando a: " + actual.getNombre());

        try {
            System.out.print("Nuevo salario base: ");
            long nuevoSalario = scanner.nextLong();
            System.out.print("Nuevo bono mensual: ");
            float nuevoBono = scanner.nextFloat();
            System.out.print("Nuevo puntaje test: ");
            double nuevoPuntaje = scanner.nextDouble();
            System.out.print("¿Activo? (true/false): ");
            boolean activo = scanner.nextBoolean();
            scanner.nextLine();

            actual.setSalarioBase(nuevoSalario);
            actual.setBonoMensual(nuevoBono);
            actual.setPuntajeTest(nuevoPuntaje);
            actual.setEsActivo(activo);

            boolean actualizado = controller.actualizarEmpleado(actual);
            System.out.println(actualizado ? "Empleado actualizado correctamente." : "No se pudo actualizar el empleado.");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida.");
            scanner.nextLine();
        }
    }

    private void eliminarEmpleado() {
        System.out.print("Ingrese el ID único a eliminar: ");
        var id = scanner.nextLine();
        boolean eliminado = controller.eliminarEmpleado(id);
        System.out.println(eliminado ? "Empleado eliminado." : "No se encontró el empleado.");
    }

    private void mostrarReportesDesempeno() {
        var reportes = controller.obtenerReportesDesempeno();
        if (reportes.isEmpty()) {
            System.out.println("No hay datos para reportar.");
            return;
        }
        reportes.forEach(System.out::println);
    }

    private void mostrarReporteConsolidado() {
        System.out.println(controller.generarReporteConsolidado());
    }

    private void validarRoles() {
        var empleados = controller.listarEmpleados();
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        for (var persona : empleados) {
            System.out.println(controller.validarRolLegacy(persona));
            System.out.println(controller.validarRolModerno(persona));
            System.out.println("--------------------------------------------");
        }
    }

    private DatosBase capturarDatosBase() {
        System.out.print("Nombre: ");
        var nombre = scanner.nextLine();

        System.out.print("ID único: ");
        var idUnico = scanner.nextLine();

        byte antiguedad = (byte) leerEnteroRango("Antigüedad (0 a 50): ", 0, 50);
        short idEmpleado = (short) leerEnteroRango("ID empleado (1 a 32000): ", 1, 32000);
        int edad = leerEnteroRango("Edad (18 a 70): ", 18, 70);

        System.out.print("Salario base (long): ");
        long salarioBase = scanner.nextLong();

        System.out.print("Bono mensual (float): ");
        float bonoMensual = scanner.nextFloat();

        System.out.print("Puntaje test (double): ");
        double puntajeTest = scanner.nextDouble();

        System.out.print("Género (char): ");
        char genero = scanner.next().charAt(0);

        System.out.print("¿Está activo? (true/false): ");
        boolean esActivo = scanner.nextBoolean();

        int idSede = leerEnteroRango("ID sede (1 a 3): ", 1, 3);
        scanner.nextLine();

        return new DatosBase(antiguedad, idEmpleado, edad, salarioBase, bonoMensual,
                puntajeTest, genero, esActivo, nombre, idUnico, idSede);
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Debes ingresar un número entero válido.");
                scanner.nextLine();
            }
        }
    }

    private int leerEnteroRango(String mensaje, int min, int max) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= min && valor <= max) {
                return valor;
            }
            System.out.println("Valor fuera de rango. Debe estar entre " + min + " y " + max + ".");
        }
    }

    private record DatosBase(byte antiguedad, short idEmpleado, int edad, long salarioBase,
                             float bonoMensual, double puntajeTest, char genero,
                             boolean esActivo, String nombre, String idUnico, int idSede) {
    }
}
