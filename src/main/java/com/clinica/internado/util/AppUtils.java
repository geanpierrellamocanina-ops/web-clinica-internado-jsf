package com.clinica.internado.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public final class AppUtils {

    private AppUtils() {
    }

    public static LocalDateTime validarFechaHora(String fecha, String hora, String mensaje) {
        try {
            return LocalDateTime.of(LocalDate.parse(fecha), LocalTime.parse(hora));
        } catch (DateTimeParseException | NullPointerException ex) {
            throw new IllegalArgumentException(mensaje);
        }
    }
}
