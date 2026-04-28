package com.asisteplus.models;

public class Estudiante extends Persona {

    private int idEstudiante;
    private String documento;
    private String fechaNacimiento;
    private int idCurso;
    private int idAcudiente;
    private String estado;

    public Estudiante(int idEstudiante, String nombre, String documento, String correo,
                      String fechaNacimiento, int idCurso, int idAcudiente, String estado) {
        super(nombre, correo, "N/A");
        this.idEstudiante = idEstudiante;
        this.documento = documento;
        this.fechaNacimiento = fechaNacimiento;
        this.idCurso = idCurso;
        this.idAcudiente = idAcudiente;
        this.estado = estado;
    }

    public Estudiante(int idEstudiante, String nombre, String documento, String correo,
                      String fechaNacimiento, int idCurso, int idAcudiente) {
        this(idEstudiante, nombre, documento, correo, fechaNacimiento, idCurso, idAcudiente, "Activo");
    }

    public int getIdEstudiante() { return idEstudiante; }
    public String getDocumento() { return documento; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public int getIdCurso() { return idCurso; }
    public int getIdAcudiente() { return idAcudiente; }

    @Override
    public String getEstado() { return estado; }

    public void setIdEstudiante(int idEstudiante) { this.idEstudiante = idEstudiante; }
    public void setDocumento(String documento) { this.documento = documento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }
    public void setIdAcudiente(int idAcudiente) { this.idAcudiente = idAcudiente; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public void mostrarInfo() {
        System.out.println("[Estudiante] ID: " + idEstudiante + " | " + super.toString()
                + " | Doc: " + documento + " | Curso ID: " + idCurso + " | Estado: " + estado);
    }
}
