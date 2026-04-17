package com.talent.hub.docs;

public class NotasArquitectura {

    /*
     * TASK 1 - Arquitectura y evolución del ecosistema
     *
     * Java 8 (Legacy) vs Java 17/21 (LTS Actual)
     * - Java 8 fue una base muy importante, pero exigía más código repetitivo.
     * - Java 17/21 añade records, text blocks, switch expressions, var y mejores diagnósticos.
     * - Esto permite escribir código más breve, legible y mantenible.
     *
     * JVM y Garbage Collector
     * - Los objetos como Empleado y EmpresaRecord se crean en el Heap.
     * - Las variables locales guardan referencias hacia esos objetos.
     * - Cuando un objeto deja de tener referencias activas, el Garbage Collector puede liberarlo.
     * - Esto optimiza memoria sin que el programador deba liberar memoria manualmente.
     *
     * TASK 2 - Modelado de datos: class vs record
     * - La clase Empleado es más verbosa porque requiere atributos, constructor, getters y toString.
     * - El record EmpresaRecord es más breve y expresa mejor un dato inmutable.
     * - La inmutabilidad del record ayuda a evitar cambios accidentales en datos base del sistema.
     *
     * TASK 3 - Jerarquía de operadores
     * - En expresiones aritméticas Java respeta: paréntesis, multiplicación/división, suma/resta.
     * - En expresiones lógicas la precedencia es: ! luego && y por último ||.
     *
     * TASK 4 - Diagnóstico moderno
     * - En Java 8 un NullPointerException solía ser menos claro.
     * - Desde Java 14+, Helpful NullPointerExceptions identifica con mayor detalle la referencia nula.
     * - Esto facilita encontrar errores más rápido.
     *
     * Semana 2 - Control de flujo y evolución
     * - Se usa switch clásico para el menú, comparándolo con switch expression moderna.
     * - Se usa Scanner con try-catch para InputMismatchException.
     * - Se usa var en variables locales para mostrar la inferencia de tipos de Java 11+.
     * - Se usa matriz double[][] y casting explícito de double a int, evidenciando pérdida de precisión.
     *
     * Semana 3 - Gestión dinámica de talento
     * - ArrayList permite almacenamiento dinámico de empleados.
     * - HashMap permite acceso rápido por clave única.
     * - List.of y Map.of crean configuraciones inmutables y más seguras.
     * - Java 21 añade getFirst(), getLast() y reversed() en sequenced collections,
     *   mejorando legibilidad y reduciendo errores de índice.
     *
     * Semana 4 - POO avanzada
     * - En Java 8/11 la herencia abierta permitía extensiones no controladas.
     * - En Java 17/21, sealed class restringe quién puede extender una jerarquía.
     * - Esto protege mejor el dominio y hace más segura la API.
     * - Los records permiten modelar datos inmutables con mucha menos verbosidad.
     * - El pattern matching evita casting manual repetitivo frente al estilo legacy.
     * - Las interfaces con default method permiten evolucionar contratos sin romper implementaciones previas.
     */
}
