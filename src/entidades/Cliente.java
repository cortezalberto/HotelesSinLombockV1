package entidades;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
// Clase Cliente
public class Cliente extends Persona implements Serializable {
    private Pasaporte pasaporte;
    private final ObraSocial obraSocial;
    private final List<Reserva> reservas = new ArrayList<>();

    public Cliente(String nombre, String apellido, ObraSocial obraSocial) {
        super(nombre, apellido);
        this.obraSocial = Objects.requireNonNull(obraSocial, "La obra social no puede ser nula");
    }

    public void setPasaporte(Pasaporte pasaporte) {
        this.pasaporte = pasaporte;
    }

    public Pasaporte getPasaporte() {
        return pasaporte;
    }

    public ObraSocial getObraSocial() {
        return obraSocial;
    }

    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(new ArrayList<>(reservas));
    }

    void addReserva(Reserva reserva) {
        this.reservas.add(reserva);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", pasaporte=" + pasaporte +
                ", obraSocial=" + obraSocial +
                '}';
    }
}