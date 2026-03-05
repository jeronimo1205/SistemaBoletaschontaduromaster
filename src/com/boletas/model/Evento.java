
package com.boletas.model;

import java.util.ArrayList;
import java.util.List;

public class Evento {

    private String nombre;
    private String fecha;
    private String hora;
    private String lugar;
    private String patrocinador;
    private List<Zona> zonas;

    public Evento(String nombre, String fecha, String hora, String lugar, String patrocinador) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.hora = hora;
        this.lugar = lugar;
        this.patrocinador = patrocinador;
        this.zonas = new ArrayList<>();
    }

    public void agregarZona(Zona zona) {
        zonas.add(zona);
    }

    public List<Zona> getZonas() {
        return zonas;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre + " - " + fecha + " " + hora + " - " + lugar;
    }
}
