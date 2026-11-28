package com.clinica.internado.beans;

import com.clinica.internado.modelo.Medicina;
import com.clinica.internado.util.MensajesApp;
import com.clinica.internado.service.MedicinaService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("medicinaBean")
@ViewScoped
public class MedicinaBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private MedicinaService medicinaService;

    private Medicina medicina;
    private List<Medicina> medicinas;
    private boolean edicion;

    @PostConstruct
    public void init() {
        nuevo();
        cargar();
        String id = FacesContext.getCurrentInstance().getExternalContext()
                .getRequestParameterMap().get("id");
        if (id != null) {
            try {
                medicina = medicinaService.BuscarPorId(Integer.parseInt(id));
                edicion = true;
            } catch (Exception e) {
                MensajesApp.error(e.getMessage());
            }
        }
    }

    public void cargar() {
        medicinas = medicinaService.listar();
    }

    public void nuevo() {
        medicina = new Medicina();
        edicion = false;
    }

    public void editar(Medicina seleccionada) {
        medicina = seleccionada;
    }

    public String guardar() {
        try {
            if (!medicinaService.guardar(medicina)) {
                MensajesApp.error("No se pudo guardar la medicina.");
                return null;
            }
            MensajesApp.successFlash("Los datos se guardaron correctamente.");
            return "/PagListaMedicina?faces-redirect=true";
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public void eliminar(int id) {
        try {
            if (!medicinaService.eliminar(id)) {
                MensajesApp.error("No se pudo eliminar la medicina.");
                return;
            }
            MensajesApp.success("El registro se eliminó correctamente.");
            cargar();
            if (medicina.getCodigoMedicina() == id) {
                nuevo();
            }
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
        }
    }

    public Medicina getMedicina() {
        return medicina;
    }

    public void setMedicina(Medicina medicina) {
        this.medicina = medicina;
    }

    public List<Medicina> getMedicinas() {
        return medicinas;
    }

    public boolean isEdicion() {
        return edicion;
    }
}
