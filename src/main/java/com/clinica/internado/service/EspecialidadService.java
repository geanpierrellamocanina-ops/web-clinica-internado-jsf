package com.clinica.internado.service;

import com.clinica.internado.dao.EspecialidadDAO;
import com.clinica.internado.modelo.Especialidad;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class EspecialidadService {

    @Inject
    private EspecialidadDAO especialidadDAO;

    public List<Especialidad> listar() {
        return especialidadDAO.ListarEspecialidad();
    }

    public Especialidad BuscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código de la especialidad no es válido.");
        }
        
        return especialidadDAO.BuscarPorId(id);
    }

    public boolean guardar(Especialidad especialidad) {
        if (especialidad == null) {
            throw new IllegalArgumentException("Ingresa los datos de la especialidad.");
        }
        
        if (especialidadDAO.ValidarExistencia(especialidad.getCodigoEspecialidad(), especialidad.getNombre()) > 0) {
            throw new IllegalArgumentException("El nombre de la especialidad ya está registrado.");
        }

        return (especialidad.getCodigoEspecialidad() == 0
                ? especialidadDAO.Guardar(especialidad)
                : especialidadDAO.Editar(especialidad)) > 0;
    }

    public boolean eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código de la especialidad no es válido.");
        }
        
        return especialidadDAO.Eliminar(id) > 0;
    }
}
