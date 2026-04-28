package com.asisteplus.models;

public class Acudiente extends Persona {

    private int idAcudiente;

    public Acudiente(int idAcudiente, String nombre, String correo, String telefono) {
        super(nombre, correo, telefono);
        this.idAcudiente = idAcudiente;
    }

    public int getIdAcudiente() { return idAcudiente; }

    @Override
    public String getEstado() { return "N/A"; }

    public void setIdAcudiente(int idAcudiente) { this.idAcudiente = idAcudiente; }

    @Override
    public void mostrarInfo() {
        System.out.println("[Acudiente] ID: " + idAcudiente + " | " + super.toString());
    }
}
