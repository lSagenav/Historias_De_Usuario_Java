package com.talent.hub;

/**
 * Record Moderno (Java 17/21)
 * Es inmutable por defecto y mucho menos verboso que una clase tradicional.
 */
public record EmpresaRecord(String nombre, String nit, int anioFundacion) {
}