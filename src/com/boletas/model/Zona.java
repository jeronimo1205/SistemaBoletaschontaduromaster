
package com.boletas.model;

public class Zona {

    private String nombre;
    private int capacidad;
    private int disponibles;
    private double precio;

    public Zona(String nombre, int capacidad, double precio) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.disponibles = capacidad;
        this.precio = precio;
    }

    public boolean reservarBoletas(int cantidad) {
        if (cantidad <= disponibles) {
            disponibles -= cantidad;
            return true;
        }
        return false;
    }

    public double getPrecio() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDisponibles() {
        return disponibles;
    }

    @Override
    public String toString() {
        return nombre + " | Disponibles: " + disponibles + " | Precio: $" + precio;
    }
}
