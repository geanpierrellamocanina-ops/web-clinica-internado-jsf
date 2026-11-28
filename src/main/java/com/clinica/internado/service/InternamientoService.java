package com.clinica.internado.service;

import com.clinica.internado.dao.InternamientoDAO;
import com.clinica.internado.dao.MedicoDAO;
import com.clinica.internado.dao.PacienteDAO;
import com.clinica.internado.modelo.Cama;
import com.clinica.internado.modelo.Internamiento;
import com.clinica.internado.util.AppUtils;
import com.clinica.internado.util.ConstantesApp;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@ApplicationScoped
public class InternamientoService {

    @Inject
    private InternamientoDAO internamientoDAO;
    @Inject
    private PacienteDAO pacienteDAO;
    @Inject
    private MedicoDAO medicoDAO;
    @Inject
    private CamaService camaService;

    public boolean guardar(Internamiento internamiento) {
        if (internamiento == null) {
            throw new IllegalArgumentException("Ingresa los datos del internamiento.");
        }

        if (internamiento.getCodigoPaciente() <= 0) {
            throw new IllegalArgumentException("Selecciona un paciente válido.");
        }

        if (pacienteDAO.BuscarPorId(internamiento.getCodigoPaciente()) == null) {
            throw new IllegalArgumentException("No se encontro paciente con el código proporcionado.");
        }

        if (internamiento.getCodigoMedico() <= 0) {
            throw new IllegalArgumentException("Selecciona un médico válido.");
        }

        if (medicoDAO.BuscarPorId(internamiento.getCodigoMedico()) == null) {
            throw new IllegalArgumentException("No se encontro medico con el código proporcionado.");
        }

        Cama cama = obtenerCamaDisponible(internamiento.getCodigoCama());

        internamiento.setNomCama(cama.getCategoria() + " - " + cama.getNumeroCama());
        internamiento.setTotalPagar(cama.getPrecioDia());
        internamiento.setEstado(ConstantesApp.ESTADO_INTERNAMIENTO_ACTIVO);
        return internamientoDAO.Guardar(internamiento) > 0;
    }

    public Cama obtenerCamaDisponible(int codigoCama) {
        if (codigoCama <= 0) {
            throw new IllegalArgumentException("Selecciona una cama disponible.");
        }

        Cama cama = camaService.buscarPorId(codigoCama);

        if (cama == null || !ConstantesApp.ESTADO_CAMA_DISPONIBLE.equalsIgnoreCase(cama.getEstado())) {
            throw new IllegalArgumentException("La cama seleccionada no está disponible.");
        }

        return cama;
    }

    public List<Internamiento> listar(String estado, String inicio, String fin) {
        return internamientoDAO.ListarFiltroPorEstado(estado, inicio, fin);
    }

    public List<Internamiento> listarCerradosPorPaciente(int codigoPaciente) {
        return internamientoDAO.ListarPorEstado(
                ConstantesApp.ESTADO_INTERNAMIENTO_CERRADO, codigoPaciente);
    }

    public Internamiento buscarPendiente(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código del internamiento no es válido.");
        }

        Internamiento internamiento = internamientoDAO.BuscarPorId(ConstantesApp.ESTADO_INTERNAMIENTO_ACTIVO, id);

        if (internamiento == null) {
            throw new IllegalArgumentException("No se encontró un ingreso pendiente con ese código.");
        }

        return internamiento;
    }

    public Internamiento buscarCerrado(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código del internamiento no es válido.");
        }

        Internamiento internamiento = internamientoDAO.BuscarPorId(ConstantesApp.ESTADO_INTERNAMIENTO_CERRADO, id);

        if (internamiento == null) {
            throw new IllegalArgumentException("No se encontró el internamiento finalizado.");
        }

        return internamiento;
    }

    public boolean darDeAlta(Internamiento internamiento) {
        if (internamiento == null) {
            throw new IllegalArgumentException("No se encontró el internamiento que se desea cerrar.");
        }

        Internamiento pendiente = buscarPendiente(internamiento.getCodigoInternamiento());

        LocalDateTime fechaIngreso = AppUtils.validarFechaHora(pendiente.getFechaIngreso(),
                pendiente.getHoraIngreso(), "La fecha y hora de ingreso guardadas no son válidas.");

        LocalDateTime fechaSalida = AppUtils.validarFechaHora(internamiento.getFechaSalida(),
                internamiento.getHoraSalida(), "Completa una fecha y hora de salida válidas.");

        if (!fechaSalida.isAfter(fechaIngreso)) {
            throw new IllegalArgumentException("La fecha y hora de salida deben ser posteriores al ingreso.");
        }

        Cama cama = camaService.buscarPorId(pendiente.getCodigoCama());

        if (cama == null) {
            throw new IllegalArgumentException("No se encontró la cama del internamiento.");
        }

        if (!ConstantesApp.ESTADO_CAMA_OCUPADA.equalsIgnoreCase(cama.getEstado())) {
            throw new IllegalArgumentException("La cama ya no está ocupada por este internamiento.");
        }

        long dias = Math.max(1L, ChronoUnit.DAYS.between(fechaIngreso.toLocalDate(), fechaSalida.toLocalDate()));

        internamiento.setCodigoCama(pendiente.getCodigoCama());
        internamiento.setTotalPagar(dias * cama.getPrecioDia());
        internamiento.setEstado(ConstantesApp.ESTADO_INTERNAMIENTO_CERRADO);
        return internamientoDAO.DarDeAlta(internamiento) > 0;
    }
}
