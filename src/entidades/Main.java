// Archivo: src/Main.java
package entidades;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {

            // Crear ciudades
            Ciudad mendoza = new Ciudad("Mendoza");
            Ciudad sanJuan = new Ciudad("San Juan");

            // Crear hoteles
            Hotel hotelSolAndino = new Hotel("Sol Andino");
            Hotel hotelCordillera = new Hotel("Cordillera Suites");
            Hotel hotelOeste = new Hotel("Oeste");

            // Asignar hoteles a ciudades
            mendoza.agregarHotel(hotelSolAndino);
            mendoza.agregarHotel(hotelCordillera);
            sanJuan.agregarHotel(hotelOeste);

            // Crear habitaciones
            Habitacion hab101 = hotelSolAndino.crearHabitacion(101, "Doble");
            Habitacion hab102 = hotelSolAndino.crearHabitacion(102, "Suite");
            Habitacion hab201 = hotelCordillera.crearHabitacion(201, "Doble");
            Habitacion hab301 = hotelOeste.crearHabitacion(301, "Suite");

            // Crear clientes
            Cliente cliente1 = new Cliente("Ana", "Gomez", ObraSocial.OSDE);
            cliente1.setPasaporte(new Pasaporte("AR-123456"));

            Cliente cliente2 = new Cliente("Carlos", "Lopez", ObraSocial.PAMI);
            cliente2.setPasaporte(new Pasaporte("BR-654321"));

            // Crear ReservaManager
            ReservaManager reservaManager = new ReservaManager();

            // Crear reservas
            try {
                Reserva reserva1 = reservaManager.crearReserva(cliente1, hab101, LocalDate.of(2025, 9, 10), LocalDate.of(2025, 9, 15), new BigDecimal("250000.00"));
                Reserva reserva2 = reservaManager.crearReserva(cliente2, hab102, LocalDate.of(2025, 12, 1), LocalDate.of(2025, 12, 3), new BigDecimal("180000.00"));
                Reserva reserva3 = reservaManager.crearReserva(cliente1, hab201, LocalDate.of(2026, 1, 15), LocalDate.of(2026, 1, 20), new BigDecimal("300000.00"));

                // Imprimir datos
                System.out.println("----- Datos de las Ciudades -----");
                System.out.println(mendoza);
                System.out.println(sanJuan);

                System.out.println("\n----- Hoteles en Mendoza -----");
                for (Hotel h : mendoza.getHoteles()) {
                    System.out.println(h);
                    for (Habitacion hab : h.getHabitaciones()) {
                        System.out.println("  " + hab);
                    }
                }

                System.out.println("\n----- Cliente y Reservas -----");
                System.out.println(cliente1);
                for (Reserva r : cliente1.getReservas()) {
                    System.out.println("  " + r);
                }

                System.out.println("\n----- Reservas de cliente2 -----");
                System.out.println(cliente2);
                for (Reserva r : cliente2.getReservas()) {
                    System.out.println("  " + r);
                }

                // Guardar reservas
                try {
                    reservaManager.guardarReservas("reservas.txt");
                    System.out.println("\nReservas guardadas en reservas.txt");
                } catch (IOException e) {
                    System.err.println("Error al guardar reservas: " + e.getMessage());
                }

                // Cargar reservas
                ReservaManager nuevoReservaManager = new ReservaManager();

                // Crear mapas para los clientes y habitaciones
                Map<String, Cliente> clientesMap = new HashMap<>();
                clientesMap.put(cliente1.getNombre() + " " + cliente1.getApellido(), cliente1);
                clientesMap.put(cliente2.getNombre() + " " + cliente2.getApellido(), cliente2);

                Map<Integer, Habitacion> habitacionesMap = new HashMap<>();
                habitacionesMap.put(hab101.getNumero(), hab101);
                habitacionesMap.put(hab102.getNumero(), hab102);
                habitacionesMap.put(hab201.getNumero(), hab201);
                habitacionesMap.put(hab301.getNumero(), hab301);

                try {
                    nuevoReservaManager.cargarReservas("reservas.txt", clientesMap, habitacionesMap);
                    System.out.println("\nReservas cargadas desde reservas.txt");

                    // Imprimir las reservas cargadas
                    System.out.println("\n----- Reservas en Septiembre cargadas del nuevo ReservaManager -----");
                    for (Reserva r : nuevoReservaManager.getReservasPorCliente(cliente1)) {
                        System.out.println("  " + r);
                    }

                    System.out.println("\n----- Reservas cargadas del nuevo ReservaManager para cliente 2 -----");
                    for (Reserva r : nuevoReservaManager.getReservasPorCliente(cliente2)) {
                        System.out.println("  " + r);
                    }
                } catch (IOException | ClassNotFoundException | ReservaException e) {
                    System.err.println("Error al cargar reservas: " + e.getMessage());
                }

            } catch (ReservaException e) {
                System.err.println("Error al crear reserva: " + e.getMessage());
            }
        }
    }