package com.clinica.internado.beans;

import com.clinica.internado.modelo.Consulta;
import com.clinica.internado.modelo.Internamiento;
import com.clinica.internado.modelo.Paciente;
import com.clinica.internado.modelo.Receta;
import com.clinica.internado.service.HistorialService;
import com.clinica.internado.util.MensajesApp;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

@Named("historialBean")
@ViewScoped
public class HistorialBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private HistorialService historialService;

    private List<Paciente> pacientes;
    private List<Consulta> consultas = Collections.emptyList();
    private List<Internamiento> internamientos = Collections.emptyList();
    private List<Receta> recetas = Collections.emptyList();
    private Paciente pacienteSeleccionado;
    private Consulta consultaSeleccionada;
    private Internamiento internamientoSeleccionado;

    @PostConstruct
    public void init() {
        pacientes = historialService.listarPacientes();
    }

    public void verHistorial(int codigoPaciente) {
        try {
            pacienteSeleccionado = historialService.buscarPaciente(codigoPaciente);
            consultas = historialService.listarConsultas(codigoPaciente);
            internamientos = historialService.listarInternamientos(codigoPaciente);
            consultaSeleccionada = null;
            internamientoSeleccionado = null;
            recetas = Collections.emptyList();
        } catch (Exception e) {
            pacienteSeleccionado = null;
            consultaSeleccionada = null;
            internamientoSeleccionado = null;
            consultas = Collections.emptyList();
            internamientos = Collections.emptyList();
            recetas = Collections.emptyList();
            MensajesApp.error(e.getMessage());
        }
    }

    public void verDetalleConsulta(int codigoConsulta) {
        try {
            consultaSeleccionada = historialService.buscarConsulta(codigoConsulta);
            recetas = historialService.listarRecetas(codigoConsulta);
        } catch (Exception e) {
            consultaSeleccionada = null;
            recetas = Collections.emptyList();
            MensajesApp.error(e.getMessage());
        }
    }

    public void verDetalleInternamiento(int codigoInternamiento) {
        try {
            internamientoSeleccionado = historialService.buscarInternamiento(codigoInternamiento);
        } catch (Exception e) {
            internamientoSeleccionado = null;
            MensajesApp.error(e.getMessage());
        }
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    public List<Internamiento> getInternamientos() {
        return internamientos;
    }

    public List<Receta> getRecetas() {
        return recetas;
    }

    public Paciente getPacienteSeleccionado() {
        return pacienteSeleccionado;
    }

    public Consulta getConsultaSeleccionada() {
        return consultaSeleccionada;
    }

    public Internamiento getInternamientoSeleccionado() {
        return internamientoSeleccionado;
    }
}
