package com.clinica.internado.service;

import com.clinica.internado.dao.CamaDAO;
import com.clinica.internado.modelo.Cama;
import com.clinica.internado.util.ConstantesApp;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class CamaService {

    @Inject
    private CamaDAO camaDAO;

    public List<Cama> listar() {
        return camaDAO.ListarCamas();
    }

    public List<Cama> listarDisponibles() {
        List<Cama> disponibles = new ArrayList<>();
        
        for (Cama cama : camaDAO.ListarCamas()) {
            if (ConstantesApp.ESTADO_CAMA_DISPONIBLE.equalsIgnoreCase(cama.getEstado())) {
                disponibles.add(cama);
            }
        }
        
        return disponibles;
    }

    public Cama buscarPorId(int id) {
        return camaDAO.BuscarPorId(id);
    }
}
