package com.clinica.internado.service;

import com.clinica.internado.modelo.Consulta;
import com.clinica.internado.modelo.Internamiento;
import com.clinica.internado.modelo.Paciente;
import com.clinica.internado.modelo.Receta;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class HistorialService {

    @Inject
    private PacienteService pacienteService;
    @Inject
    private ConsultaService consultaService;
    @Inject
    private InternamientoService internamientoService;
    @Inject
    private RecetaService recetaService;

    public List<Paciente> listarPacientes() {
        return pacienteService.listar();
    }

    public Paciente buscarPaciente(int codigoPaciente) {
        return pacienteService.BuscarPorId(codigoPaciente);
    }

    public List<Consulta> listarConsultas(int codigoPaciente) {
        return consultaService.listarAtendidasPorPaciente(codigoPaciente);
    }

    public List<Internamiento> listarInternamientos(int codigoPaciente) {
        return internamientoService.listarCerradosPorPaciente(codigoPaciente);
    }

    public Consulta buscarConsulta(int codigoConsulta) {
        return consultaService.buscarAtendida(codigoConsulta);
    }

    public Internamiento buscarInternamiento(int codigoInternamiento) {
        return internamientoService.buscarCerrado(codigoInternamiento);
    }

    public List<Receta> listarRecetas(int codigoConsulta) {
        return recetaService.listarPorConsulta(codigoConsulta);
    }
}
