package com.asisteplus.models;

import com.asisteplus.interfaces.ISesionable;

public class SesionAsistencia implements ISesionable {

    private int idSesion;
    private String fecha;
    private String horaInicio;
    private String metodo;
    private String codigoQr;
    private String linkAsistencia;
    private int idDocente;
    private int idCurso;

    public SesionAsistencia(int idSesion, String fecha, String horaInicio, String metodo,
                             String codigoQr, String linkAsistencia, int idDocente, int idCurso) {
        this.idSesion = idSesion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.metodo = metodo;
        this.codigoQr = codigoQr;
        this.linkAsistencia = linkAsistencia;
        this.idDocente = idDocente;
        this.idCurso = idCurso;
    }

    @Override
    public int getId() { return idSesion; }

    @Override
    public String getFecha() { return fecha; }

    @Override
    public String getMetodo() { return metodo; }

    public int getIdSesion() { return idSesion; }
    public String getHoraInicio() { return horaInicio; }
    public String getCodigoQr() { return codigoQr; }
    public String getLinkAsistencia() { return linkAsistencia; }
    public int getIdDocente() { return idDocente; }
    public int getIdCurso() { return idCurso; }
    public void setIdSesion(int idSesion) { this.idSesion = idSesion; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }
    public void setMetodo(String metodo) { this.metodo = metodo; }
    public void setCodigoQr(String codigoQr) { this.codigoQr = codigoQr; }
    public void setLinkAsistencia(String linkAsistencia) { this.linkAsistencia = linkAsistencia; }
    public void setIdDocente(int idDocente) { this.idDocente = idDocente; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    @Override
    public void mostrarInfo() {
        System.out.println("[Sesion] ID: " + idSesion + " | Fecha: " + fecha
                + " | Hora: " + horaInicio + " | Metodo: " + metodo + " | Curso ID: " + idCurso);
    }
}
