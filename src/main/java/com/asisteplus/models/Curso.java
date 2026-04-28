package com.asisteplus.models;

public class Curso {

    private int idCurso;
    private String nombreCurso;
    private String jornada;
    private int idDocente;

    public Curso(int idCurso, String nombreCurso, String jornada, int idDocente) {
        this.idCurso = idCurso;
        this.nombreCurso = nombreCurso;
        this.jornada = jornada;
        this.idDocente = idDocente;
    }

    public Curso(int idCurso, String nombreCurso, int idDocente) {
        this(idCurso, nombreCurso, "Manana", idDocente);
    }

    public int getIdCurso() { return idCurso; }
    public String getNombreCurso() { return nombreCurso; }
    public String getJornada() { return jornada; }
    public int getIdDocente() { return idDocente; }

    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }
    public void setNombreCurso(String nombreCurso) { this.nombreCurso = nombreCurso; }
    public void setJornada(String jornada) { this.jornada = jornada; }
    public void setIdDocente(int idDocente) { this.idDocente = idDocente; }

    public void mostrarInfo() {
        System.out.println("[Curso] ID: " + idCurso + " | Nombre: " + nombreCurso
                + " | Jornada: " + jornada + " | Docente ID: " + idDocente);
    }
}
