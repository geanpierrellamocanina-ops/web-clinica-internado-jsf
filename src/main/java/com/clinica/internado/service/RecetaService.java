package com.clinica.internado.service;

import com.clinica.internado.dao.RecetaDAO;
import com.clinica.internado.modelo.Medicina;
import com.clinica.internado.modelo.Receta;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;

@ApplicationScoped
public class RecetaService {

    @Inject
    private MedicinaService medicinaService;
    @Inject
    private RecetaDAO recetaDAO;

    public Receta crear(int codigoMedicina, int cantidad, String comentario) {
        if (codigoMedicina <= 0) {
            throw new IllegalArgumentException("Selecciona una medicina válida.");
        }
        
        if (cantidad < 1) {
            throw new IllegalArgumentException("La cantidad de la receta debe ser mayor que cero.");
        }
        
        Medicina medicina = medicinaService.BuscarPorId(codigoMedicina);
        Receta receta = new Receta();
        receta.setCodigoMedicina(medicina.getCodigoMedicina());
        receta.setNombre(medicina.getNombre());
        receta.setCantidad(cantidad);
        receta.setComentario(comentario);
        
        return receta;
    }

    public List<Receta> listarPorConsulta(int codigoConsulta) {
        return recetaDAO.ListarRecetaPorConsulta(codigoConsulta);
    }
}
