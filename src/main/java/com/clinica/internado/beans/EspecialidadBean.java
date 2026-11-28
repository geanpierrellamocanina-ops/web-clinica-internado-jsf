package com.clinica.internado.beans;

import com.clinica.internado.modelo.Especialidad;
import com.clinica.internado.util.MensajesApp;
import com.clinica.internado.service.EspecialidadService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("especialidadBean")
@ViewScoped
public class EspecialidadBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private EspecialidadService especialidadService;

    private Especialidad especialidad;
    private List<Especialidad> especialidades;
    private boolean edicion;

    @PostConstruct
    public void init() {
        nuevo();
        cargar();
        
        String id = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("id");
        if (id != null) {
            bucarPorId(id);
        }
    }

    public void bucarPorId(String id) {
        try {
            especialidad = especialidadService.BuscarPorId(Integer.parseInt(id));

            if (especialidad == null) {
                throw new IllegalArgumentException("No se encontro especialidad con el ID: " + id);
            }
            edicion = true;
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
        }
    }

    public void cargar() {
        especialidades = especialidadService.listar();
    }

    public void nuevo() {
        especialidad = new Especialidad();
        edicion = false;
    }

    public void editar(Especialidad seleccionado) {
        especialidad = seleccionado;
    }

    public String guardar() {
        try {
            if (!especialidadService.guardar(especialidad)) {
                MensajesApp.error("No se pudo guardar la especialidad.");
                return null;
            }
            
            MensajesApp.successFlash("Los datos se guardaron correctamente.");
            return "/PagListaEspecialidad?faces-redirect=true";
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public void eliminar(int id) {
        try {
            if (!especialidadService.eliminar(id)) {
                MensajesApp.error("No se pudo eliminar la especialidad.");
                return;
            }
            
            MensajesApp.success("El registro se eliminó correctamente.");
            
            cargar();
            
            if (especialidad.getCodigoEspecialidad() == id) {
                nuevo();
            }
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
        }
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    public List<Especialidad> getEspecialidades() {
        return especialidades;
    }

    public boolean isEdicion() {
        return edicion;
    }
}
