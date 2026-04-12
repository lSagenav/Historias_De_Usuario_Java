package com.talent.hub.config;

import java.util.List;
import java.util.Map;

public final class ConfigData {

    // Java 9/11: Factory methods.
    // Son más seguras para datos de configuración porque no permiten modificaciones accidentales.
    // A diferencia de ArrayList, estas colecciones son inmutables y no permiten add().
    public static final List<String> TECNOLOGIAS = List.of(
            "Java", "Spring", "SQL", "Git", "Docker"
    );

    public static final Map<Integer, String> SEDES = Map.of(
            1, "Bogotá",
            2, "Medellín",
            3, "Cali"
    );

    private ConfigData() {
    }
}
