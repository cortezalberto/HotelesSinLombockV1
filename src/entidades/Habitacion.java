package entidades;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
public class Habitacion implements Serializable {
    private final int numero;
    private final String tipo;
    private final Hotel hotel;
    private final List<Reserva> reservas = new ArrayList<>();  // Lista de reservas

    public Habitacion(int numero, String tipo, Hotel hotel) {
        this.numero = numero;
        this.tipo = Objects.requireNonNull(tipo, "El tipo de habitación no puede ser nulo");
        this.hotel = Objects.requireNonNull(hotel, "El hotel no puede ser nulo");
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(new ArrayList<>(reservas));  // Devuelve una copia inmutable
    }

    void addReserva(Reserva reserva) {
        this.reservas.add(reserva);
    }

    @Override
    public String toString() {
        return "Habitacion{" +
                "numero=" + numero +
                ", tipo='" + tipo + '\'' +
                ", hotel=" + hotel.getNombre() +
                '}';
    }
}