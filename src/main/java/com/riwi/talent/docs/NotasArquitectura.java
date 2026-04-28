package com.riwi.talent.docs;

public class NotasArquitectura {

    /*
     * Semana 1:
     * - Java 8 vs Java 17/21: records, text blocks, mejores diagnósticos y menor verbosidad.
     * - La JVM crea objetos en Heap y el Garbage Collector libera aquellos sin referencias activas.
     * - Helpful NullPointerExceptions (Java 14+) muestran qué referencia fue null.
     *
     * Semana 2:
     * - Switch legacy con break vs switch expressions con ->.
     * - var (Java 11+) simplifica declaraciones locales.
     * - Manejo de InputMismatchException para evitar ruptura del flujo.
     *
     * Semana 3:
     * - ArrayList y HashMap permitieron almacenamiento dinámico.
     * - List.of y Map.of agregaron seguridad por inmutabilidad.
     * - Java 21 introdujo Sequenced Collections como getFirst(), getLast() y reversed().
     *
     * Semana 4:
     * - Sealed classes restringen la herencia y hacen el modelo más seguro.
     * - Pattern Matching elimina casting manual repetitivo.
     * - Records son ideales para reportes inmutables.
     * - Interfaces con default methods permiten evolucionar contratos sin romper implementaciones existentes.
     *
     * Semana 5:
     * - El patrón MVC separa vista, controlador y modelo de datos.
     * - JDBC moderno con try-with-resources cierra recursos automáticamente.
     * - PreparedStatement evita inyección SQL y mejora seguridad.
     * - Records + JDBC reducen el código repetitivo frente a POJOs tradicionales de Java 8.
     */
}
