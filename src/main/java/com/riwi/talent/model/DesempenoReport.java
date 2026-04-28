package com.riwi.talent.model;

/*
 * En Java 8, un POJO requería constructor, getters y toString manuales.
 * En Java 17+, un record reduce verbosidad y mantiene inmutabilidad por diseño.
 * Combinado con JDBC moderno, facilita mapear consultas de solo lectura.
 */
public record DesempenoReport(int idEmpleado, double promedio, String feedback) {
}
