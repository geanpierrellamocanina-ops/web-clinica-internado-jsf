package com.clinica.internado.util;

import java.util.List;

public final class ConstantesApp {

    public static final String SESION_AUTENTICADA = "usuarioAutenticado";
    public static final String ESTADO_CONSULTA_PENDIENTE = "No Atendido";
    public static final String ESTADO_CONSULTA_ATENDIDA = "Atendido";
    public static final String ESTADO_INTERNAMIENTO_ACTIVO = "Entrada";
    public static final String ESTADO_INTERNAMIENTO_CERRADO = "Salida";
    public static final String ESTADO_CAMA_DISPONIBLE = "Disponible";
    public static final String ESTADO_CAMA_OCUPADA = "Ocupado";
    public static final List<String> TIPOS_DOCUMENTO = List.of(
            "DNI", "Carnet de Extranjeria", "Pasaporte");

    private ConstantesApp() {
    }
}
