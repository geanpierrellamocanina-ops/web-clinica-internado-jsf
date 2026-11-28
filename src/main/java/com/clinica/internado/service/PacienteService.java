package com.clinica.internado.service;

import com.clinica.internado.dao.PacienteDAO;
import com.clinica.internado.modelo.Paciente;
import com.clinica.internado.util.ConstantesApp;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class PacienteService {

    @Inject
    private PacienteDAO pacienteDAO;

    public List<String> listarTiposDocumento() {
        return ConstantesApp.TIPOS_DOCUMENTO;
    }

    public List<Paciente> listar() {
        return pacienteDAO.ListarPacientes();
    }

    public Paciente BuscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código del paciente no es válido.");
        }
        Paciente paciente = pacienteDAO.BuscarPorId(id);

        if (paciente == null) {
            throw new IllegalArgumentException("No se encontró el paciente.");
        }
        return paciente;
    }

    public boolean guardar(Paciente paciente) {
        if (paciente == null) {
            throw new IllegalArgumentException("Ingresa los datos del paciente.");
        }
        String documento = paciente.getDocumentoIdentidad();

        int id = paciente.getCodigoPaciente();
        if (id < 0) {
            throw new IllegalArgumentException("El código del paciente no es válido.");
        }
        if (id > 0) {
            BuscarPorId(id);
        }
        if (pacienteDAO.ValidarDocumento(id, documento) > 0) {
            throw new IllegalArgumentException("El documento del paciente ya está registrado.");
        }

        return (paciente.getCodigoPaciente() == 0
                ? pacienteDAO.Guardar(paciente)
                : pacienteDAO.Editar(paciente)) > 0;
    }

    public boolean eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código del paciente no es válido.");
        }
        return pacienteDAO.Eliminar(id) > 0;
    }

}
