package com.asisteplus.models;

public class Asistencia {

    private int idAsistencia;
    private String fechaRegistro;
    private String estado;
    private int idEstudiante;
    private int idSesion;

    public Asistencia(int idAsistencia, String estado, int idEstudiante, int idSesion, String fechaRegistro) {
        this.idAsistencia = idAsistencia;
        this.estado = estado;
        this.idEstudiante = idEstudiante;
        this.idSesion = idSesion;
        this.fechaRegistro = fechaRegistro;
    }

    public Asistencia(int idAsistencia, String estado, int idEstudiante, int idSesion) {
        this(idAsistencia, estado, idEstudiante, idSesion, java.time.LocalDateTime.now().toString());
    }

    public int getIdAsistencia() { return idAsistencia; }
    public String getFechaRegistro() { return fechaRegistro; }
    public String getEstado() { return estado; }
    public int getIdEstudiante() { return idEstudiante; }
    public int getIdSesion() { return idSesion; }

    public void setIdAsistencia(int idAsistencia) { this.idAsistencia = idAsistencia; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setIdEstudiante(int idEstudiante) { this.idEstudiante = idEstudiante; }
    public void setIdSesion(int idSesion) { this.idSesion = idSesion; }

    public void mostrarInfo() {
        System.out.println("[Asistencia] ID: " + idAsistencia + " | Estado: " + estado
                + " | Estudiante ID: " + idEstudiante + " | Sesion ID: " + idSesion
                + " | Fecha: " + fechaRegistro);
    }
}
