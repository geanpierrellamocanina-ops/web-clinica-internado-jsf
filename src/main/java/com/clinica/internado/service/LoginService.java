package com.clinica.internado.service;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LoginService {

    public boolean validarAcceso(String correo, String clave) {
        if ("admin@gmail.com".equals(correo) && "admin".equals(clave)) {
            return true;
        }
        return false;
    }
}
