package com.talent.hub.model;

/*
 * Legacy:
 * Un POJO tradicional requeriría constructor, getters y toString manualmente.
 *
 * Moderno:
 * El record reduce verbosidad y garantiza inmutabilidad para reportes.
 */
public record DesempenoReport(int idEmpleado, double promedio, String feedback) {
}
