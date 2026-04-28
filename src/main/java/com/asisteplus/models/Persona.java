package com.asisteplus.models;

import com.asisteplus.interfaces.IPersona;

public abstract class Persona implements IPersona {

    private String nombre;
    private String correo;
    private String telefono;

    public Persona(String nombre, String correo, String telefono) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
    }

    @Override
    public String getNombre() { return nombre; }

    @Override
    public String getCorreo() { return correo; }

    @Override
    public String getTelefono() { return telefono; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    @Override
    public abstract void mostrarInfo();

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Correo: " + correo + " | Telefono: " + telefono;
    }
}
