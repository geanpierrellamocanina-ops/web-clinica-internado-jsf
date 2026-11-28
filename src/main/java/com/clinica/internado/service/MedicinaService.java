package com.clinica.internado.service;

import com.clinica.internado.dao.MedicinaDAO;
import com.clinica.internado.modelo.Medicina;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class MedicinaService {

    @Inject
    private MedicinaDAO medicinaDAO;

    public List<Medicina> listar() {
        return medicinaDAO.ListarMedicina();
    }

    public Medicina BuscarPorId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código de la medicina no es válido.");
        }

        Medicina medicina = medicinaDAO.BuscarPorId(id);

        if (medicina == null) {
            throw new IllegalArgumentException("No se encontró la medicina.");
        }

        return medicina;
    }

    public boolean guardar(Medicina medicina) {
        if (medicina == null) {
            throw new IllegalArgumentException("Ingresa los datos de la medicina.");
        }

        if (medicina.getCodigoMedicina() < 0) {
            throw new IllegalArgumentException("El código de la medicina no es válido.");
        }

        if (medicinaDAO.ValidarExistencia(medicina.getCodigoMedicina(), medicina.getNombre()) > 0) {
            throw new IllegalArgumentException("El nombre de la medicina ya está registrado.");
        }

        return (medicina.getCodigoMedicina() == 0
                ? medicinaDAO.Guardar(medicina)
                : medicinaDAO.Editar(medicina)) > 0;
    }

    public boolean eliminar(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El código de la medicina no es válido.");
        }

        return medicinaDAO.Eliminar(id) > 0;
    }

}
