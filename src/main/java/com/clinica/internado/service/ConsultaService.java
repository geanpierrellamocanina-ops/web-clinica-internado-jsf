package com.clinica.internado.service;

import com.clinica.internado.dao.ConsultaDAO;
import com.clinica.internado.dao.PacienteDAO;
import com.clinica.internado.modelo.Consulta;
import com.clinica.internado.modelo.Medico;
import com.clinica.internado.modelo.Receta;
import com.clinica.internado.util.ConstantesApp;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class ConsultaService {

    @Inject
    private ConsultaDAO consultaDAO;
    @Inject
    private PacienteDAO pacienteDAO;

    @Inject
    private MedicoService medicoService;
    @Inject
    private MedicinaService medicinaService;

    public boolean guardar(Consulta consulta) {
        if (consulta == null) {
            throw new IllegalArgumentException("Ingresa los datos de la consulta.");
        }

        if (consulta.getCodigoPaciente() <= 0) {
            throw new IllegalArgumentException("Selecciona un paciente válido.");
        }

        if (pacienteDAO.BuscarPorId(consulta.getCodigoPaciente()) == null) {
            throw new IllegalArgumentException("No se encontro paciente con el código proporcionado.");
        }

        if (consulta.getCodigoMedico() <= 0) {
            throw new IllegalArgumentException("Selecciona un médico válido.");
        }

        Medico medico = medicoService.BuscarPorId(consulta.getCodigoMedico());

        if (!Double.isFinite(medico.getPrecio()) || medico.getPrecio() < 0) {
            throw new IllegalArgumentException("El precio de la consulta no es válido.");
        }

        consulta.setTotalPagar(medico.getPrecio());
        consulta.setEstadoConsulta(ConstantesApp.ESTADO_CONSULTA_PENDIENTE);

        return consultaDAO.Guardar(consulta) > 0;
    }

    public List<Consulta> listar(String estado, String inicio, String fin) {
        return consultaDAO.ListarFiltroPorEstado(estado, inicio, fin);
    }

    public List<Consulta> listarAtendidasPorPaciente(int codigoPaciente) {
        return consultaDAO.ListarPorEstado(ConstantesApp.ESTADO_CONSULTA_ATENDIDA, codigoPaciente);
    }

    public Consulta buscarPendiente(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código de la consulta no es válido.");
        }

        Consulta consulta = consultaDAO.BuscarPorId(ConstantesApp.ESTADO_CONSULTA_PENDIENTE, id);

        if (consulta == null) {
            throw new IllegalArgumentException("No se encontró una consulta pendiente con ese código.");
        }

        return consulta;
    }

    public Consulta buscarAtendida(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código de la consulta no es válido.");
        }

        Consulta consulta = consultaDAO.BuscarPorId(ConstantesApp.ESTADO_CONSULTA_ATENDIDA, id);

        if (consulta == null) {
            throw new IllegalArgumentException("No se encontró la consulta atendida.");
        }
        return consulta;
    }

    public boolean atender(Consulta consulta, List<Receta> recetas) {
        if (consulta == null) {
            throw new IllegalArgumentException("No se encontró la consulta que se desea atender.");
        }

        Consulta pendiente = buscarPendiente(consulta.getCodigoConsulta());

        List<Receta> recetasAGuardar = recetas == null ? List.of() : recetas;

        for (Receta receta : recetasAGuardar) {
            if (receta == null || receta.getCantidad() < 1) {
                throw new IllegalArgumentException("La receta debe tener una medicina y cantidad válida.");
            }
            medicinaService.BuscarPorId(receta.getCodigoMedicina());
        }

        consulta.setCodigoPaciente(pendiente.getCodigoPaciente());
        consulta.setCodigoMedico(pendiente.getCodigoMedico());
        consulta.setEstadoConsulta(ConstantesApp.ESTADO_CONSULTA_ATENDIDA);
        return consultaDAO.AtenderConsulta(consulta, new ArrayList<>(recetasAGuardar)) > 0;
    }

    public double obtenerPrecioConsulta(int codigoMedico) {
        return codigoMedico <= 0 ? 0 : medicoService.BuscarPorId(codigoMedico).getPrecio();
    }
}
