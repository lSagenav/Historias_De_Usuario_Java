package com.talent.hub;

/**
 * TASK 1: Análisis de Arquitectura y Evolución
 * * - Java 8 (Legacy): Enfoque en clases tradicionales, mucha verbosidad y Boilerplate.
 * - Java 17/21 (LTS): Enfoque en inmutabilidad (Records), legibilidad (Text Blocks)
 * y un sistema de tipos más robusto.
 * * Gestión de Memoria:
 * La JVM moderna usa el Garbage Collector G1 para optimizar la memoria Heap,
 * dividiéndola en regiones y limpiando primero las más llenas de objetos sin referencia,
 * lo que reduce las pausas en aplicaciones grandes
 * *
 * * TASK 1: El switch moderno (->) de Java 17 elimina el riesgo de "fall-through"
 *  * presente en Java 8, donde olvidar un 'break' causaba errores lógicos.
 *  * * TASK 4: Java 17/21 mejora el diagnóstico de errores. Mientras que Java 8
 *  * era vago, las versiones modernas especifican qué variable causó el error
 *  * (como se vio en el laboratorio de nulos de la semana pasada).
 */
public class NotasArquitectura {
}