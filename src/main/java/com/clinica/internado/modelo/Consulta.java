package com.clinica.internado.modelo;

import java.io.Serializable;

public class Consulta implements Serializable {

    private static final long serialVersionUID = 1L;

    private int codigoConsulta;
    private int codigoPaciente;
    private int codigoMedico;
    private String fechaRegistro;
    private String fechaAtencion;
    private String horaAtencion;
    private double totalPagar;
    private String estadoConsulta;
    private String observacion;
    private String nomPac;
    private String nomMed;
    private String nomEsp;

    @Override
    public String toString() {
        return "Consulta{" + "codigoConsulta=" + codigoConsulta + ", codigoPaciente=" + codigoPaciente + ", codigoMedico=" + codigoMedico + ", fechaRegistro=" + fechaRegistro + ", fechaAtencion=" + fechaAtencion + ", horaAtencion=" + horaAtencion + ", totalPagar=" + totalPagar + ", estadoConsulta=" + estadoConsulta + ", observacion=" + observacion + ", nomPac=" + nomPac + ", nomMed=" + nomMed + '}';
    }

    public int getCodigoConsulta() {
        return codigoConsulta;
    }

    public void setCodigoConsulta(int codigoConsulta) {
        this.codigoConsulta = codigoConsulta;
    }

    public int getCodigoPaciente() {
        return codigoPaciente;
    }

    public void setCodigoPaciente(int codigoPaciente) {
        this.codigoPaciente = codigoPaciente;
    }

    public int getCodigoMedico() {
        return codigoMedico;
    }

    public void setCodigoMedico(int codigoMedico) {
        this.codigoMedico = codigoMedico;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(String fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public String getHoraAtencion() {
        return horaAtencion;
    }

    public void setHoraAtencion(String horaAtencion) {
        this.horaAtencion = horaAtencion;
    }

    public double getTotalPagar() {
        return totalPagar;
    }

    public void setTotalPagar(double totalPagar) {
        this.totalPagar = totalPagar;
    }

    public String getEstadoConsulta() {
        return estadoConsulta;
    }

    public void setEstadoConsulta(String estadoConsulta) {
        this.estadoConsulta = estadoConsulta;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getNomPac() {
        return nomPac;
    }

    public void setNomPac(String nomPac) {
        this.nomPac = nomPac;
    }

    public String getNomMed() {
        return nomMed;
    }

    public void setNomMed(String nomMed) {
        this.nomMed = nomMed;
    }

    public String getNomEsp() {
        return nomEsp;
    }

    public void setNomEsp(String nomEsp) {
        this.nomEsp = nomEsp;
    }

}
