package com.clinica.internado.beans;

import com.clinica.internado.modelo.Cama;
import com.clinica.internado.modelo.Internamiento;
import com.clinica.internado.modelo.Medico;
import com.clinica.internado.modelo.Paciente;
import com.clinica.internado.service.CamaService;
import com.clinica.internado.service.InternamientoService;
import com.clinica.internado.service.MedicoService;
import com.clinica.internado.service.PacienteService;
import com.clinica.internado.util.ConstantesApp;
import com.clinica.internado.util.MensajesApp;
import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Named("internamientoBean")
@ViewScoped
public class InternamientoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private InternamientoService internamientoService;
    @Inject
    private PacienteService pacienteService;
    @Inject
    private MedicoService medicoService;
    @Inject
    private CamaService camaService;

    private Internamiento internamiento;
    private List<Internamiento> internamientos;
    private List<Paciente> pacientes;
    private List<Medico> medicos;
    private List<Cama> camas;
    private String inicio;
    private String fin;
    private int codigoPacienteSeleccionado;
    private int codigoMedicoSeleccionado;
    private int codigoCamaSeleccionada;
    private String nombrePacienteSeleccionado;
    private String nombreMedicoSeleccionado;
    private String nombreCamaSeleccionada;
    private double precioCamaSeleccionada;

    @PostConstruct
    public void init() {
        inicio = LocalDate.now().toString();
        fin = inicio;
        nuevoInternamiento();
        pacientes = pacienteService.listar();
        medicos = medicoService.listar();
        camas = camaService.listar();
        filtrarPendientes();
        String codigo = FacesContext.getCurrentInstance().getExternalContext()
                .getRequestParameterMap().get("id");
        if (codigo == null) {
            codigo = FacesContext.getCurrentInstance().getExternalContext()
                    .getRequestParameterMap().get("codigoInternamiento");
        }
        if (codigo != null) {
            try {
                internamiento = internamientoService.buscarPendiente(Integer.parseInt(codigo));
                Cama cama = camaService.buscarPorId(internamiento.getCodigoCama());
                if (cama != null) {
                    internamiento.setNomCama(cama.getCategoria() + " - " + cama.getNumeroCama());
                }
                internamiento.setFechaSalida(LocalDate.now().toString());
                internamiento.setHoraSalida(LocalTime.now().withSecond(0).withNano(0).toString());
            } catch (Exception e) {
                MensajesApp.error(e.getMessage());
            }
        }
    }

    public void nuevoInternamiento() {
        internamiento = new Internamiento();
        internamiento.setFechaIngreso(LocalDate.now().toString());
        internamiento.setHoraIngreso(LocalTime.now().withSecond(0).withNano(0).toString());
        codigoPacienteSeleccionado = 0;
        codigoMedicoSeleccionado = 0;
        codigoCamaSeleccionada = 0;
        nombrePacienteSeleccionado = null;
        nombreMedicoSeleccionado = null;
        nombreCamaSeleccionada = null;
        precioCamaSeleccionada = 0;
    }

    public void filtrarPendientes() {
        internamientos = internamientoService.listar(ConstantesApp.ESTADO_INTERNAMIENTO_ACTIVO, inicio, fin);
    }

    public String guardarInternamiento() {
        internamiento.setCodigoPaciente(codigoPacienteSeleccionado);
        internamiento.setCodigoMedico(codigoMedicoSeleccionado);
        internamiento.setCodigoCama(codigoCamaSeleccionada);
        try {
            if (!internamientoService.guardar(internamiento)) {
                MensajesApp.error("No se pudo registrar el internamiento.");
                return null;
            }
            MensajesApp.successFlash("El paciente quedó ingresado correctamente.");
            return "/PagNuevoInternamiento?faces-redirect=true";
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public String prepararAtencion(int id) {
        try {
            internamientoService.buscarPendiente(id);
            return "/PagAtenderInternamiento?faces-redirect=true&id=" + id;
        } catch (Exception e) {
            MensajesApp.errorFlash(e.getMessage());
            return "/PagListaAtenderInternamiento?faces-redirect=true";
        }
    }

    public String darDeAlta() {
        try {
            if (!internamientoService.darDeAlta(internamiento)) {
                MensajesApp.error("No se pudo registrar el alta del internamiento.");
                return null;
            }
            MensajesApp.successFlash("El internamiento se cerró y la cama quedó disponible.");
            return "/PagListaAtenderInternamiento?faces-redirect=true";
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return null;
        }
    }

    public double obtenerPrecioCama() {
        Cama cama = camaService.buscarPorId(codigoCamaSeleccionada);
        return cama == null ? 0 : cama.getPrecioDia();
    }

    public void seleccionarPaciente(Paciente paciente) {
        codigoPacienteSeleccionado = paciente.getCodigoPaciente();
        nombrePacienteSeleccionado = paciente.nomCompletos();
    }

    public void seleccionarMedico(Medico medico) {
        codigoMedicoSeleccionado = medico.getCodigoMedico();
        nombreMedicoSeleccionado = medico.nomCompletos();
    }

    public void seleccionarCama(Cama cama) {
        try {
            cama = internamientoService.obtenerCamaDisponible(
                    cama == null ? 0 : cama.getCodigoCama());
        } catch (Exception e) {
            MensajesApp.error(e.getMessage());
            return;
        }
        codigoCamaSeleccionada = cama.getCodigoCama();
        nombreCamaSeleccionada = cama.getCategoria() + " - " + cama.getNumeroCama();
        precioCamaSeleccionada = cama.getPrecioDia();
    }

    public boolean esCamaDisponible(Cama cama) {
        return cama != null && ConstantesApp.ESTADO_CAMA_DISPONIBLE.equalsIgnoreCase(cama.getEstado());
    }

    public Internamiento getInternamiento() {
        return internamiento;
    }

    public void setInternamiento(Internamiento internamiento) {
        this.internamiento = internamiento;
    }

    public List<Internamiento> getInternamientos() {
        return internamientos;
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public List<Medico> getMedicos() {
        return medicos;
    }

    public List<Cama> getCamas() {
        return camas;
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

    public int getCodigoMedicoSeleccionado() {
        return codigoMedicoSeleccionado;
    }

    public void setCodigoMedicoSeleccionado(int codigoMedicoSeleccionado) {
        this.codigoMedicoSeleccionado = codigoMedicoSeleccionado;
    }

    public int getCodigoCamaSeleccionada() {
        return codigoCamaSeleccionada;
    }

    public void setCodigoCamaSeleccionada(int codigoCamaSeleccionada) {
        this.codigoCamaSeleccionada = codigoCamaSeleccionada;
    }

    public String getNombrePacienteSeleccionado() {
        return nombrePacienteSeleccionado;
    }

    public String getNombreMedicoSeleccionado() {
        return nombreMedicoSeleccionado;
    }

    public String getNombreCamaSeleccionada() {
        return nombreCamaSeleccionada;
    }

    public double getPrecioCamaSeleccionada() {
        return precioCamaSeleccionada;
    }
}
