
package com.boletas.model;

public class Cliente {

    private String nombre;
    private String documento;
    private String telefono;
    private String correo;

    public Cliente(String nombre, String documento, String telefono, String correo) {
        this.nombre = nombre;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getDocumento() {
        return documento;
    }

    @Override
    public String toString() {
        return nombre + " - CC: " + documento;
    }
}
