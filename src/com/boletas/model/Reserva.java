
package com.boletas.model;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Reserva {

    private Cliente cliente;
    private Evento evento;
    private Map<Zona, Integer> zonasCompradas;
    private EstadoBoleta estado;
    private LocalDateTime fechaReserva;
    private double total;
    private String comprobante;

    public Reserva(Cliente cliente, Evento evento) {
        this.cliente = cliente;
        this.evento = evento;
        this.zonasCompradas = new HashMap<>();
        this.estado = EstadoBoleta.RESERVADA;
        this.fechaReserva = LocalDateTime.now();
    }

    public void agregarZona(Zona zona, int cantidad) {
        int totalActual = zonasCompradas.values().stream().mapToInt(Integer::intValue).sum();

        if (totalActual + cantidad > 10) {
            throw new IllegalArgumentException("Máximo 10 boletas por compra.");
        }

        if (!zona.reservarBoletas(cantidad)) {
            throw new IllegalArgumentException("No hay disponibilidad suficiente.");
        }

        zonasCompradas.put(zona, cantidad);
        total += zona.getPrecio() * cantidad;
    }

    public void registrarPago(String comprobante, double valor) {
        verificarExpiracion();

        if (valor != total) {
            throw new IllegalArgumentException("El valor pagado no coincide.");
        }

        this.comprobante = comprobante;
        this.estado = EstadoBoleta.PAGADA;
    }

    public void verificarExpiracion() {
        if (estado == EstadoBoleta.RESERVADA &&
                fechaReserva.plusHours(24).isBefore(LocalDateTime.now())) {
            estado = EstadoBoleta.CANCELADA_POR_NO_PAGO;
        }
    }

    public String getDocumentoCliente() {
        return cliente.getDocumento();
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    @Override
    public String toString() {
        return "Evento: " + evento.getNombre() +
                " | Total: $" + total +
                " | Estado: " + estado;
    }
}
