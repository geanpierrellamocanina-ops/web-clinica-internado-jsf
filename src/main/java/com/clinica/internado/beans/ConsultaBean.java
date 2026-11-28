package com.clinica.internado.beans;

import com.clinica.internado.modelo.Consulta;
import com.clinica.internado.modelo.Medicina;
import com.clinica.internado.modelo.Medico;
import com.clinica.internado.modelo.Paciente;
import com.clinica.internado.modelo.Receta;
import com.clinica.internado.service.ConsultaService;
import com.clinica.internado.service.MedicinaService;
import com.clinica.internado.service.MedicoService;
import com.clinica.internado.service.PacienteService;
import com.clinica.internado.service.RecetaService;
import com.clinica.internado.util.ConstantesApp;
import com.clinica.internado.util.MensajesApp;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Named("consultaBean")
@ViewScoped
public class ConsultaBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ConsultaService consultaService;
    @Inject
    private PacienteService pacienteService;
    @Inject
    private MedicoService medicoService;
    @Inject
    private MedicinaService medicinaService;
    @Inject
    private RecetaService recetaService;

    private Consulta consulta;
    private List<Consulta> consultas;
    private List<Paciente> pacientes;
    private List<Medico> medicos;
    private List<Medicina> medicinas;
    private List<Receta> recetas;
    private String inicio;
    private String fin;
    private int codigoPacienteSeleccionado;
    private int codigoMedicoSeleccionado;
    private String nombrePacienteSeleccionado;
    private String nombreMedicoSeleccionado;
    private int codigoMedicinaSeleccionada;
    private int cantidadReceta = 1;
    private String comentarioReceta;

    @PostConstruct
    public void init() {
        inicio = LocalDate.now().toString();
        fin = inicio;
        nuevaConsulta();
        recetas = new ArrayList<>();
        pacientes = pacienteService.listar();
        medicos = medicoService.listar();
        medicinas = medicinaService.listar();
        filtrarPendientes();
        
        String codigo = FacesContext.getCurrentInstance().getExternalContext()
                .getRequestParameterMap().get("id");
        if (codigo == null) {
            codigo = FacesContext.getCurrentInstance().getExternalContext()
                    .getRequestParameterMap().get("codigoConsulta");
        }
        
        if (codigo != null) {
            try {
                consulta = consultaService.buscarPendiente(Integer.parseInt(codigo));
            } catch (Exception e) {
                MensajesApp.error(e.getMessage());
            }
        }
    }

    public void nuevaConsulta() {
        consulta = new Consulta();
        consulta.setFechaAtencion(LocalDate.now().toString());
        codigoPacienteSeleccionado = 0;
        codigoMedicoSeleccionado = 0;
        nombrePacienteSeleccionado = null;
        nombreMedicoSeleccionado = null;
    }

    public void filtrarPendientes() {
        consultas = consultaService.listar(
                ConstantesApp.ESTADO_CONSULTA_PENDIENTE, inicio, fin);
    }

    public String guardarConsulta() {
        consulta.setCodigoPaciente(codigoPacienteSeleccionado);
        consulta.setCodigoMedico(codigoMedicoSeleccionado);
        try {
            if (!consultaService.guardar(consulta)) {
                MensajesApp.error("No se pudo guardar la consulta.");
                return null;
            }
            MensajesApp.successFlash("La consulta quedó pendiente de atención.");
            return "/PagNuevaConsulta?faces-redirect=true";
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public String prepararAtencion(int id) {
        try {
            consultaService.buscarPendiente(id);
            return "/PagAtenderConsulta?faces-redirect=true&id=" + id;
        } catch (Exception e) {
            MensajesApp.errorFlash(e.getMessage());
            return "/PagListaAtenderConsulta?faces-redirect=true";
        }
    }

    public String atenderConsulta() {
        try {
            if (!consultaService.atender(consulta, recetas)) {
                MensajesApp.error("No se pudo atender la consulta.");
                return null;
            }
            MensajesApp.successFlash("La consulta y sus recetas se guardaron correctamente.");
            return "/PagListaAtenderConsulta?faces-redirect=true";
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public void agregarReceta() {
        try {
            Receta receta = recetaService.crear(codigoMedicinaSeleccionada, cantidadReceta, comentarioReceta);
            recetas.add(receta);
            codigoMedicinaSeleccionada = 0;
            cantidadReceta = 1;
            comentarioReceta = null;
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
        }
    }

    public void quitarReceta(int indice) {
        if (indice >= 0 && indice < recetas.size()) {
            recetas.remove(indice);
        }
    }

    public double obtenerPrecioConsulta() {
        return consultaService.obtenerPrecioConsulta(codigoMedicoSeleccionado);
    }

    public void seleccionarPaciente(Paciente paciente) {
        codigoPacienteSeleccionado = paciente.getCodigoPaciente();
        nombrePacienteSeleccionado = paciente.nomCompletos();
    }

    public void seleccionarMedico(Medico medico) {
        codigoMedicoSeleccionado = medico.getCodigoMedico();
        nombreMedicoSeleccionado = medico.nomCompletos();
        consulta.setTotalPagar(medico.getPrecio());
    }

    public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }

    public List<Consulta> getConsultas() {
        return consultas;
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public List<Medico> getMedicos() {
        return medicos;
    }

    public List<Medicina> getMedicinas() {
        return medicinas;
    }

    public List<Receta> getRecetas() {
        return recetas;
    }

    public String getInicio() {
        return inicio;
    }

    public void setInicio(String inicio) {
        this.inicio = inicio;
    }

    public String getFin() {
        return fin;
    }

    public void setFin(String fin) {
        this.fin = fin;
    }

    public int getCodigoPacienteSeleccionado() {
        return codigoPacienteSeleccionado;
    }

    public void setCodigoPacienteSeleccionado(int codigoPacienteSeleccionado) {
        this.codigoPacienteSeleccionado = codigoPacienteSeleccionado;
    }

    public String getNombrePacienteSeleccionado() {
        return nombrePacienteSeleccionado;
    }

    public int getCodigoMedicoSeleccionado() {
        return codigoMedicoSeleccionado;
    }

    public void setCodigoMedicoSeleccionado(int codigoMedicoSeleccionado) {
        this.codigoMedicoSeleccionado = codigoMedicoSeleccionado;
    }

    public String getNombreMedicoSeleccionado() {
        return nombreMedicoSeleccionado;
    }

    public int getCodigoMedicinaSeleccionada() {
        return codigoMedicinaSeleccionada;
    }

    public void setCodigoMedicinaSeleccionada(int codigoMedicinaSeleccionada) {
        this.codigoMedicinaSeleccionada = codigoMedicinaSeleccionada;
    }

    public int getCantidadReceta() {
        return cantidadReceta;
    }

    public void setCantidadReceta(int cantidadReceta) {
        this.cantidadReceta = cantidadReceta;
    }

    public String getComentarioReceta() {
        return comentarioReceta;
    }

    public void setComentarioReceta(String comentarioReceta) {
        this.comentarioReceta = comentarioReceta;
    }
}
