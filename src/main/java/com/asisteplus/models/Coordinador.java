package com.asisteplus.models;

public class Coordinador extends Persona {

    private int idCoordinador;
    private String estado;

    public Coordinador(int idCoordinador, String nombre, String correo, String telefono, String estado) {
        super(nombre, correo, telefono);
        this.idCoordinador = idCoordinador;
        this.estado = estado;
    }

    public Coordinador(int idCoordinador, String nombre, String correo, String telefono) {
        this(idCoordinador, nombre, correo, telefono, "Activo");
    }

    public int getIdCoordinador() { return idCoordinador; }

    @Override
    public String getEstado() { return estado; }

    public void setIdCoordinador(int idCoordinador) { this.idCoordinador = idCoordinador; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public void mostrarInfo() {
        System.out.println("[Coordinador] ID: " + idCoordinador + " | " + super.toString() + " | Estado: " + estado);
    }
}
