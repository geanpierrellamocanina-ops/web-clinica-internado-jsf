package com.clinica.internado.beans;

import com.clinica.internado.modelo.Paciente;
import com.clinica.internado.util.MensajesApp;
import com.clinica.internado.service.PacienteService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("pacienteBean")
@ViewScoped
public class PacienteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private PacienteService pacienteService;

    private Paciente paciente;
    private List<Paciente> pacientes;
    private boolean edicion;

    @PostConstruct
    public void init() {
        nuevo();
        cargarPacientes();
        String id = FacesContext.getCurrentInstance().getExternalContext()
                .getRequestParameterMap().get("id");
        if (id != null) {
            try {
                paciente = pacienteService.BuscarPorId(Integer.parseInt(id));
                edicion = true;
            } catch (Exception e) {
                MensajesApp.error(e.getMessage());
            }
        }
    }

    public void cargarPacientes() {
        pacientes = pacienteService.listar();
    }

    public void nuevo() {
        paciente = new Paciente();
        edicion = false;
    }

    public void editar(Paciente seleccionado) {
        paciente = seleccionado;
    }

    public String guardar() {
        try {
            if (!pacienteService.guardar(paciente)) {
                MensajesApp.error("No se pudo guardar el paciente.");
                return null;
            }
            MensajesApp.successFlash("Los datos se guardaron correctamente.");
            return "/PagListaPacientes?faces-redirect=true";
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public void eliminar(int id) {
        try {
            if (!pacienteService.eliminar(id)) {
                MensajesApp.error("No se pudo eliminar el paciente.");
                return;
            }
            MensajesApp.success("El registro se eliminó correctamente.");
            cargarPacientes();
            if (paciente.getCodigoPaciente() == id) {
                nuevo();
            }
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
        }
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public List<String> getTiposDocumento() {
        return pacienteService.listarTiposDocumento();
    }

    public boolean isEdicion() {
        return edicion;
    }
}
