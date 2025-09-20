package entidades;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.Objects;

public class Reserva implements Serializable {
    private final Cliente cliente;
    private final Habitacion habitacion;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final BigDecimal precio;

    public Reserva(Cliente cliente, Habitacion habitacion, LocalDate checkIn, LocalDate checkOut, BigDecimal precio) {
        this.cliente = Objects.requireNonNull(cliente, "El cliente no puede ser nulo");
        this.habitacion = Objects.requireNonNull(habitacion, "La habitación no puede ser nula");
        this.checkIn = Objects.requireNonNull(checkIn, "La fecha de check-in no puede ser nula");
        this.checkOut = Objects.requireNonNull(checkOut, "La fecha de check-out no puede ser nula");
        this.precio = Objects.requireNonNull(precio, "El precio no puede ser nulo");
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "cliente=" + cliente.getNombre() + " " + cliente.getApellido() +
                ", habitacion=" + habitacion.getNumero() +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", precio=" + precio +
                '}';
    }

    public String toCsvString() {
        return String.format("%s,%s,%s,%s,%s",
                cliente.getNombre() + " " + cliente.getApellido(),
                habitacion.getNumero(),
                checkIn.toString(),
                checkOut.toString(),
                precio.toString());
    }

    public static Reserva fromCsvString(String csvString,
                                        Map<String, Cliente> clientes,
                                        Map<Integer, Habitacion> habitaciones) throws ReservaException {
        String[] values = csvString.split(",");
        if (values.length != 5) {
            throw new ReservaException("Formato de CSV inválido para Reserva: " + csvString);
        }

        String clienteNombre = values[0];
        Integer habitacionNumero = Integer.parseInt(values[1]);
        LocalDate checkIn = LocalDate.parse(values[2]);
        LocalDate checkOut = LocalDate.parse(values[3]);
        BigDecimal precio = new BigDecimal(values[4]);

        Cliente cliente = clientes.get(clienteNombre);
        Habitacion habitacion = habitaciones.get(habitacionNumero);

        if (cliente == null) {
            throw new ReservaException("Cliente no encontrado: " + clienteNombre);
        }

        if (habitacion == null) {
            throw new ReservaException("Habitación no encontrada: " + habitacionNumero);
        }

        return new Reserva(cliente, habitacion, checkIn, checkOut, precio);
    }
}
