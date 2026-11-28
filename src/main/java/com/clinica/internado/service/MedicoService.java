package com.clinica.internado.service;

import com.clinica.internado.dao.MedicoDAO;
import com.clinica.internado.modelo.Medico;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class MedicoService {

    @Inject
    private MedicoDAO medicoDAO;
    @Inject
    private EspecialidadService especialidadService;

    public List<Medico> listar() {
        return medicoDAO.ListarMedicos();
    }

    public Medico BuscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código del médico no es válido.");
        }
        Medico medico = medicoDAO.BuscarPorId(id);
        if (medico == null) {
            throw new IllegalArgumentException("No se encontró el médico.");
        }
        return medico;
    }

    public boolean guardar(Medico medico) {
        if (medico == null) {
            throw new IllegalArgumentException("Ingresa los datos del médico.");
        }
        if (medico.getCodigoEspecialidad() <= 0) {
            throw new IllegalArgumentException("Selecciona una especialidad válida.");
        }
        especialidadService.BuscarPorId(medico.getCodigoEspecialidad());

        int id = medico.getCodigoMedico();
        if (id < 0) {
            throw new IllegalArgumentException("El código del médico no es válido.");
        }
        if (id > 0) {
            BuscarPorId(id);
        }
        if (medicoDAO.ValidarExistencia(id, medico.getCorreo()) > 0) {
            throw new IllegalArgumentException("El correo del médico ya está registrado.");
        }

        return (medico.getCodigoMedico() == 0
                ? medicoDAO.Guardar(medico)
                : medicoDAO.Editar(medico)) > 0;
    }

    public boolean eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código del médico no es válido.");
        }
        return medicoDAO.Eliminar(id) > 0;
    }

}
