package com.clinica.internado.util;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

public final class MensajesApp {

    private static final String TITULO_EXITO = "¡Éxito!";
    private static final String TITULO_ERROR = "¡Error!";
    private static final String TITULO_INFO = "¡Información!";
    private static final String TITULO_ADVERTENCIA = "¡Advertencia!";

    private MensajesApp() {
    }

    public static void info(String mensaje) {
        agregar(FacesMessage.SEVERITY_INFO, TITULO_INFO, mensaje);
    }

    public static void infoFlash(String mensaje) {
        agregarFlash(FacesMessage.SEVERITY_INFO, TITULO_INFO, mensaje);
    }

    public static void success(String mensaje) {
        agregar(FacesMessage.SEVERITY_INFO, TITULO_EXITO, mensaje);
    }

    public static void successFlash(String mensaje) {
        agregarFlash(FacesMessage.SEVERITY_INFO, TITULO_EXITO, mensaje);
    }

    public static void warning(String mensaje) {
        agregar(FacesMessage.SEVERITY_WARN, TITULO_ADVERTENCIA, mensaje);
    }

    public static void warningFlash(String mensaje) {
        agregarFlash(FacesMessage.SEVERITY_WARN, TITULO_ADVERTENCIA, mensaje);
    }

    public static void error(String mensaje) {
        agregar(FacesMessage.SEVERITY_ERROR, TITULO_ERROR, mensaje);
    }

    public static void errorFlash(String mensaje) {
        agregarFlash(FacesMessage.SEVERITY_ERROR, TITULO_ERROR, mensaje);
    }

    private static void agregar(FacesMessage.Severity severidad, String titulo, String mensaje) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severidad, titulo, mensaje));
    }

    private static void agregarFlash(FacesMessage.Severity severidad, String titulo, String mensaje) {
        agregar(severidad, titulo, mensaje);
        FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);
    }
}
