package entidades;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.io.Serializable;
public class ReservaManager implements ReservaService {
    private final List<Reserva> reservas = new ArrayList<>();
    private final Map<Cliente, List<Reserva>> reservasPorCliente = new ConcurrentHashMap<>(); // Indice para búsquedas eficientes
    private final Map<Habitacion, List<Reserva>> reservasPorHabitacion = new ConcurrentHashMap<>(); // Indice para búsquedas eficientes

    @Override
    public Reserva crearReserva(Cliente cliente, Habitacion habitacion, LocalDate checkIn, LocalDate checkOut, BigDecimal precio) throws ReservaException {

        validarReserva(checkIn, checkOut, precio);

        // Verificar disponibilidad (esto requeriría una lógica más compleja para evitar concurrencia)
        if (!esHabitacionDisponible(habitacion, checkIn, checkOut)) {
            throw new ReservaException("La habitación no está disponible en las fechas solicitadas.");
        }

        Reserva reserva = new Reserva(cliente, habitacion, checkIn, checkOut, precio);
        reservas.add(reserva);

        // Actualizar los indices
        actualizarIndiceCliente(cliente, reserva);
        actualizarIndiceHabitacion(habitacion, reserva);

        // Actualizar las listas de reservas en Cliente y Habitacion
        cliente.addReserva(reserva);
        habitacion.addReserva(reserva); // Implementación de la relación en Habitacion

        return reserva;
    }

    //Metodos privados para actualizar los indices
    private void actualizarIndiceCliente(Cliente cliente, Reserva reserva) {
        List<Reserva> reservasCliente = reservasPorCliente.get(cliente);
        if (reservasCliente == null) {
            reservasCliente = new ArrayList<>();
            reservasPorCliente.put(cliente, reservasCliente);
        }
        reservasCliente.add(reserva);
    }

    private void actualizarIndiceHabitacion(Habitacion habitacion, Reserva reserva) {
        List<Reserva> reservasHabitacion = reservasPorHabitacion.get(habitacion);
        if (reservasHabitacion == null) {
            reservasHabitacion = new ArrayList<>();
            reservasPorHabitacion.put(habitacion, reservasHabitacion);
        }
        reservasHabitacion.add(reserva);
    }

    //Metodo privado para validar la reserva
    private void validarReserva(LocalDate checkIn, LocalDate checkOut, BigDecimal precio) throws ReservaException {
        if (checkIn.isAfter(checkOut)) {
            throw new ReservaException("La fecha de check-in no puede ser posterior a la fecha de check-out.");
        }

        if (precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ReservaException("El precio debe ser mayor que cero.");
        }
    }

    // Nueva funcion para verificar si la habitacion esta disponible
    private boolean esHabitacionDisponible(Habitacion habitacion, LocalDate checkIn, LocalDate checkOut) {
        List<Reserva> reservasExistentes = reservasPorHabitacion.get(habitacion);
        if (reservasExistentes != null) {
            for (Reserva reservaExistente : reservasExistentes) {
                if (!(checkOut.isBefore(reservaExistente.getCheckIn()) || checkIn.isAfter(reservaExistente.getCheckOut()))) {
                    // Hay superposición de fechas, la habitación no está disponible
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public List<Reserva> getReservasPorCliente(Cliente cliente) {
        List<Reserva> reservasCliente = reservasPorCliente.get(cliente);
        if (reservasCliente != null) {
            return Collections.unmodifiableList(reservasCliente);
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public List<Reserva> getReservasPorHabitacion(Habitacion habitacion) {
        List<Reserva> reservasHabitacion = reservasPorHabitacion.get(habitacion);
        if (reservasHabitacion != null) {
            return Collections.unmodifiableList(reservasHabitacion);
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public void guardarReservas(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Reserva reserva : reservas) {
                writer.println(reserva.toCsvString());
            }
        }
    }

    @Override
    public void cargarReservas(String filename, Map<String, Cliente> clientes, Map<Integer, Habitacion> habitaciones) throws IOException, ClassNotFoundException, ReservaException {
        reservas.clear();
        reservasPorCliente.clear();
        reservasPorHabitacion.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    Reserva reserva = Reserva.fromCsvString(line, clientes, habitaciones);
                    reservas.add(reserva);
                    actualizarIndiceCliente(reserva.getCliente(), reserva);
                    actualizarIndiceHabitacion(reserva.getHabitacion(), reserva);

                } catch (ReservaException e) {
                    System.err.println("Error al cargar reserva desde CSV: " + line + " - " + e.getMessage());
                    throw e; // Re-lanza la excepción para que el Main la capture
                }
            }
        }
    }
}