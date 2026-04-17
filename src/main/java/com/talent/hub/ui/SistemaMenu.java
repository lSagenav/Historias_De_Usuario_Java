package com.talent.hub.ui;

import com.talent.hub.config.ConfigData;
import com.talent.hub.model.Desarrollador;
import com.talent.hub.model.Empleado;
import com.talent.hub.model.EmpresaRecord;
import com.talent.hub.model.Gerente;
import com.talent.hub.service.EmpleadoService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final EmpleadoService empleadoService = new EmpleadoService();
    private final EmpresaRecord empresa = new EmpresaRecord(
            "Corporate Talent Hub", "900123456-7", 2024
    );

    public void iniciar() {
        empleadoService.cargarDatosIniciales();
        mostrarEncabezado();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            // Switch legacy (Java 8): case : break;
            // Riesgo: fall-through si se olvida el break.
            // En Java moderno, switch expression es más segura y breve.
            switch (opcion) {
                case 1:
                    agregarEmpleado();
                    break;
                case 2:
                    listarEmpleados();
                    break;
                case 3:
                    buscarEmpleado();
                    break;
                case 4:
                    eliminarEmpleado();
                    break;
                case 5:
                    mostrarColeccionesJava21();
                    break;
                case 6:
                    filtrarPorPuntaje();
                    break;
                case 7:
                    mostrarReporteFinal();
                    break;
                case 8:
                    mostrarMatrizDesempeno();
                    break;
                case 9:
                    laboratorioNulosYReferencias();
                    break;
                case 10:
                    mostrarReportesInmutables();
                    break;
                case 11:
                    validarRolesLegacyVsModerno();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void mostrarEncabezado() {
        String encabezado = """
                ============================================================
                           CORPORATE TALENT HUB
                ============================================================
                Empresa: %s
                NIT: %s
                Año de fundación: %d
                Tecnologías base: %s
                Sedes: %s
                ============================================================
                """.formatted(
                empresa.nombre(),
                empresa.nit(),
                empresa.anioFundacion(),
                ConfigData.TECNOLOGIAS,
                ConfigData.SEDES
        );

        System.out.println(encabezado);
    }

    private void mostrarMenu() {
        System.out.println("""
                1. Agregar empleado
                2. Listar empleados
                3. Buscar empleado por ID único
                4. Eliminar empleado por ID único
                5. Mostrar primero, último y reversa (Java 21)
                6. Filtrar empleados por puntaje mínimo
                7. Mostrar reporte final
                8. Mostrar matriz de desempeño
                9. Laboratorio de nulos y referencias
                10. Mostrar reportes inmutables de desempeño
                11. Validar roles legacy vs moderno
                0. Salir
                """);
    }

    private void agregarEmpleado() {
        try {
            System.out.println("=== Registro de empleado ===");
            System.out.println("Tipo de perfil: 1. Desarrollador | 2. Gerente | 3. Empleado general");
            int tipoPerfil = leerEnteroRango("Seleccione tipo de perfil: ", 1, 3);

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

            int idSede = leerEnteroRangoConBuffer("ID sede (1 a 3): ", 1, 3);

            System.out.print("Correo corporativo (puede dejarse vacío): ");
            var correo = scanner.nextLine();
            if (correo.isBlank()) {
                correo = null;
            }

            Empleado empleado;
            if (tipoPerfil == 1) {
                System.out.print("Lenguaje principal: ");
                var lenguajePrincipal = scanner.nextLine();
                empleado = new Desarrollador(
                        antiguedad, idEmpleado, edad, salarioBase, bonoMensual,
                        puntajeTest, genero, esActivo, nombre, idUnico, idSede,
                        correo, lenguajePrincipal
                );
            } else if (tipoPerfil == 2) {
                System.out.print("Presupuesto mensual (double): ");
                double presupuesto = scanner.nextDouble();
                scanner.nextLine();
                empleado = new Gerente(
                        antiguedad, idEmpleado, edad, salarioBase, bonoMensual,
                        puntajeTest, genero, esActivo, nombre, idUnico, idSede,
                        correo, presupuesto
                );
            } else {
                empleado = new Empleado(
                        antiguedad, idEmpleado, edad, salarioBase, bonoMensual,
                        puntajeTest, genero, esActivo, nombre, idUnico, idSede, correo
                );
            }

            empleado.actualizarBono(10_000.0f);
            empleadoService.agregarEmpleado(empleado);
            System.out.println("Empleado agregado correctamente.");

        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Debes ingresar el tipo de dato correcto.");
            scanner.nextLine();
        }
    }

    private void listarEmpleados() {
        var lista = empleadoService.listarEmpleados();
        if (lista.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        for (var emp : lista) {
            System.out.println(emp.toDisplayString());
            System.out.println("Categoría salarial: " + emp.obtenerCategoriaSalarial());
            System.out.println("Salario final: " + emp.calcularSalarioFinal());
            System.out.println("Bono extra por ID par: " + (emp.tieneBonoExtraPorIdPar() ? "Sí" : "No"));
            System.out.println("Elegible: " + (emp.validarElegibilidad() ? "Sí" : "No"));
            System.out.println("Promoción: " + (emp.getPuntajeTest() >= 85 ? "Promociona" : "No promociona"));
            System.out.println("Bono ascenso: " + emp.calcularBonoAscenso());
            System.out.println("------------------------------------------------");
        }
    }

    private void buscarEmpleado() {
        System.out.print("Ingrese el ID único: ");
        var id = scanner.nextLine();

        var empleado = empleadoService.buscarPorId(id);
        if (empleado != null) {
            System.out.println("Empleado encontrado:");
            System.out.println(empleado.toDisplayString());
        } else {
            System.out.println("No existe un empleado con ese ID.");
        }
    }

    private void eliminarEmpleado() {
        System.out.print("Ingrese el ID único a eliminar: ");
        var id = scanner.nextLine();

        boolean eliminado = empleadoService.eliminarPorId(id);
        System.out.println(eliminado ? "Empleado eliminado." : "No se encontró el empleado.");
    }

    private void mostrarColeccionesJava21() {
        System.out.println(empleadoService.obtenerResumenColeccionesJava21());
    }

    private void filtrarPorPuntaje() {
        try {
            System.out.print("Puntaje mínimo requerido: ");
            var puntajeMinimo = scanner.nextDouble();
            scanner.nextLine();

            int eliminados = empleadoService.eliminarPorPuntajeMinimo(puntajeMinimo);
            System.out.println("Empleados eliminados por bajo puntaje: " + eliminados);
        } catch (InputMismatchException e) {
            System.out.println("Debes ingresar un valor numérico válido.");
            scanner.nextLine();
        }
    }

    private void mostrarReporteFinal() {
        System.out.println("=== REPORTE FINAL ===");
        System.out.println("Total empleados: " + empleadoService.totalEmpleados());
        System.out.println("Promedio salarios: " + empleadoService.calcularPromedioSalarios());
    }

    private void mostrarMatrizDesempeno() {
        System.out.println(empleadoService.generarReporteDesempenoSemana2());
    }

    private void laboratorioNulosYReferencias() {
        var empleado1 = empleadoService.buscarPorId("EMP-001");
        var empleado2 = empleadoService.buscarPorId("EMP-001");
        var empleado3 = empleadoService.buscarPorId("EMP-003");

        if (empleado1 == null || empleado3 == null) {
            System.out.println("No se pudo ejecutar el laboratorio porque faltan datos de prueba.");
            return;
        }

        System.out.println("=== LABORATORIO DE NULOS Y REFERENCIAS ===");
        System.out.println("Comparación con == entre empleado1 y empleado2: " + (empleado1 == empleado2));
        System.out.println("El resultado depende de si ambas variables apuntan a la misma referencia en Heap.");

        System.out.println("\nDiagnóstico de Helpful NullPointerException:");
        System.out.println(empleado3.diagnosticarCorreoNulo());
    }

    private void mostrarReportesInmutables() {
        var lista = empleadoService.listarEmpleados();
        if (lista.isEmpty()) {
            System.out.println("No hay empleados para reportar.");
            return;
        }

        System.out.println("=== REPORTES INMUTABLES DE DESEMPEÑO ===");
        for (var emp : lista) {
            var report = empleadoService.generarReporteDesempeno(emp);
            System.out.println(report);
        }
    }

    private void validarRolesLegacyVsModerno() {
        var lista = empleadoService.listarEmpleados();
        if (lista.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }

        System.out.println("=== VALIDACIÓN DE ROLES: LEGACY VS MODERNO ===");
        for (var persona : lista) {
            System.out.println(empleadoService.validarRolLegacy(persona));
            System.out.println(empleadoService.validarRolModerno(persona));
            System.out.println("--------------------------------------------");
        }

        var consultor = empleadoService.crearConsultorDemo();
        System.out.println(empleadoService.validarRolLegacy(consultor));
        System.out.println(empleadoService.validarRolModerno(consultor));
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

    private int leerEnteroRangoConBuffer(String mensaje, int min, int max) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = scanner.nextInt();
                scanner.nextLine();
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Valor fuera de rango. Debe estar entre " + min + " y " + max + ".");
            } catch (InputMismatchException e) {
                System.out.println("Debes ingresar un número entero válido.");
                scanner.nextLine();
            }
        }
    }
}
