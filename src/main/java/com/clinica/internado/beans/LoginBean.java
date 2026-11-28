package com.clinica.internado.beans;

import com.clinica.internado.service.LoginService;
import com.clinica.internado.util.ConstantesApp;
import com.clinica.internado.util.MensajesApp;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;

@Named("loginBean")
@SessionScoped
public class LoginBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private LoginService loginService;

    private String correo = "";
    private String clave = "";
    private boolean autenticado;

    public String ingresar() {
        try {
            if (!loginService.validarAcceso(correo, clave)) {
                autenticado = false;
                FacesContext.getCurrentInstance().getExternalContext().getSessionMap()
                        .remove(ConstantesApp.SESION_AUTENTICADA);
                MensajesApp.error("Correo y la contraseña incorrecto.");
                return null;
            }
            
            autenticado = true;
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap()
                    .put(ConstantesApp.SESION_AUTENTICADA, Boolean.TRUE);
            clave = null;
            return "/inicio?faces-redirect=true";
        } catch (Exception e) {
            autenticado = false;
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap()
                    .remove(ConstantesApp.SESION_AUTENTICADA);
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public String cerrarSesion() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/login?faces-redirect=true";
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public boolean isAutenticado() {
        return autenticado;
    }
}
