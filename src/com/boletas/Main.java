
package com.boletas;

import com.boletas.model.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Evento> eventos = new ArrayList<>();
        List<Reserva> reservas = new ArrayList<>();

        while (true) {

            System.out.println("\n1. Crear Evento");
            System.out.println("2. Ver Eventos");
            System.out.println("3. Comprar Boletas");
            System.out.println("4. Registrar Pago");
            System.out.println("5. Ver Mis Compras");
            System.out.println("6. Salir");

            int opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Fecha: ");
                    String fecha = scanner.nextLine();
                    System.out.print("Hora: ");
                    String hora = scanner.nextLine();
                    System.out.print("Lugar: ");
                    String lugar = scanner.nextLine();
                    System.out.print("Patrocinador: ");
                    String patrocinador = scanner.nextLine();

                    Evento evento = new Evento(nombre, fecha, hora, lugar, patrocinador);

                    System.out.print("¿Cuántas zonas?: ");
                    int numZonas = Integer.parseInt(scanner.nextLine());

                    for (int i = 0; i < numZonas; i++) {
                        System.out.print("Nombre zona: ");
                        String zn = scanner.nextLine();
                        System.out.print("Capacidad: ");
                        int cap = Integer.parseInt(scanner.nextLine());
                        System.out.print("Precio: ");
                        double precio = Double.parseDouble(scanner.nextLine());
                        evento.agregarZona(new Zona(zn, cap, precio));
                    }

                    eventos.add(evento);
                    System.out.println("Evento creado.");
                    break;

                case 2:
                    eventos.forEach(System.out::println);
                    break;

                case 3:
                    if (eventos.isEmpty()) {
                        System.out.println("No hay eventos.");
                        break;
                    }

                    for (int i = 0; i < eventos.size(); i++) {
                        System.out.println((i+1) + ". " + eventos.get(i));
                    }

                    int evIndex = Integer.parseInt(scanner.nextLine()) - 1;
                    Evento ev = eventos.get(evIndex);

                    System.out.print("Nombre cliente: ");
                    String nom = scanner.nextLine();
                    System.out.print("Documento: ");
                    String doc = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String tel = scanner.nextLine();
                    System.out.print("Correo: ");
                    String cor = scanner.nextLine();

                    Cliente cliente = new Cliente(nom, doc, tel, cor);
                    Reserva reserva = new Reserva(cliente, ev);

                    int continuar = 1;

                    while (continuar == 1) {
                        for (int i = 0; i < ev.getZonas().size(); i++) {
                            System.out.println((i+1) + ". " + ev.getZonas().get(i));
                        }

                        int zIndex = Integer.parseInt(scanner.nextLine()) - 1;
                        Zona zona = ev.getZonas().get(zIndex);

                        System.out.print("Cantidad: ");
                        int cant = Integer.parseInt(scanner.nextLine());

                        reserva.agregarZona(zona, cant);

                        System.out.print("¿Agregar otra zona? (1=SI / 0=NO): ");
                        continuar = Integer.parseInt(scanner.nextLine());
                    }

                    reservas.add(reserva);
                    System.out.println("Reserva creada.");
                    break;

                case 4:
                    System.out.print("Documento: ");
                    String documento = scanner.nextLine();

                    for (Reserva r : reservas) {
                        if (r.getDocumentoCliente().equals(documento)) {
                            System.out.print("Comprobante: ");
                            String comp = scanner.nextLine();
                            System.out.print("Valor: ");
                            double val = Double.parseDouble(scanner.nextLine());
                            r.registrarPago(comp, val);
                            System.out.println("Pago registrado.");
                        }
                    }
                    break;

                case 5:
                    reservas.stream()
                            .sorted((r1, r2) -> r2.getFechaReserva()
                            .compareTo(r1.getFechaReserva()))
                            .forEach(System.out::println);
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }
}
