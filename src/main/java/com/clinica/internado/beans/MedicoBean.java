package com.clinica.internado.beans;

import com.clinica.internado.modelo.Especialidad;
import com.clinica.internado.modelo.Medico;
import com.clinica.internado.util.MensajesApp;
import com.clinica.internado.service.EspecialidadService;
import com.clinica.internado.service.MedicoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("medicoBean")
@ViewScoped
public class MedicoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private MedicoService medicoService;
    @Inject
    private EspecialidadService especialidadService;

    private Medico medico;
    private List<Medico> medicos;
    private List<Especialidad> especialidades;
    private boolean edicion;

    @PostConstruct
    public void init() {
        nuevo();
        cargarDatos();
        String id = FacesContext.getCurrentInstance().getExternalContext()
                .getRequestParameterMap().get("id");
        if (id != null) {
            try {
                medico = medicoService.BuscarPorId(Integer.parseInt(id));
                edicion = true;
            } catch (Exception e) {
                MensajesApp.error(e.getMessage());
            }
        }
    }

    public void cargarDatos() {
        medicos = medicoService.listar();
        especialidades = especialidadService.listar();
    }

    public void nuevo() {
        medico = new Medico();
        edicion = false;
    }

    public void editar(Medico seleccionado) {
        medico = seleccionado;
    }

    public String guardar() {
        try {
            if (!medicoService.guardar(medico)) {
                MensajesApp.error("No se pudo guardar el médico.");
                return null;
            }
            MensajesApp.successFlash("Los datos se guardaron correctamente.");
            return "/PagListaMedicos?faces-redirect=true";
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public void eliminar(int id) {
        try {
            if (!medicoService.eliminar(id)) {
                MensajesApp.error("No se pudo eliminar el médico.");
                return;
            }
            MensajesApp.success("El registro se eliminó correctamente.");
            cargarDatos();
            if (medico.getCodigoMedico() == id) {
                nuevo();
            }
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
        }
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public List<Medico> getMedicos() {
        return medicos;
    }

    public List<Especialidad> getEspecialidades() {
        return especialidades;
    }

    public boolean isEdicion() {
        return edicion;
    }
}
