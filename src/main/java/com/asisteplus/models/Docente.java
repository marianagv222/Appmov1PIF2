package com.asisteplus.models;

public class Docente extends Persona {

    private int idDocente;
    private String estado;

    public Docente(int idDocente, String nombre, String correo, String telefono, String estado) {
        super(nombre, correo, telefono);
        this.idDocente = idDocente;
        this.estado = estado;
    }

    public Docente(int idDocente, String nombre, String correo, String telefono) {
        this(idDocente, nombre, correo, telefono, "Activo");
    }

    public int getIdDocente() { return idDocente; }

    @Override
    public String getEstado() { return estado; }

    public void setIdDocente(int idDocente) { this.idDocente = idDocente; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public void mostrarInfo() {
        System.out.println("[Docente] ID: " + idDocente + " | " + super.toString() + " | Estado: " + estado);
    }
}
