package entidades;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
// Clase Ciudad
public  class Ciudad implements Serializable {
    private final String nombre;
    private final List<Hotel> hoteles = new ArrayList<>();

    public Ciudad(String nombre) {
        this.nombre = validarString(nombre, "El nombre de la ciudad no puede ser nulo ni vacío");
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarHotel(Hotel hotel) {
        if (hotel != null && !hoteles.contains(hotel)) {
            hoteles.add(hotel);
            hotel.setCiudad(this);
        }
    }

    public List<Hotel> getHoteles() {
        return Collections.unmodifiableList(new ArrayList<>(hoteles));
    }

    List<Hotel> getInternalHoteles() {
        return hoteles;
    }

    @Override
    public String toString() {
        return "Ciudad{" +
                "nombre='" + nombre + '\'' +
                '}';
    }

    //Metodo privado para validar los String
    private String validarString(String valor, String mensajeError) {
        Objects.requireNonNull(valor, mensajeError);
        if (valor.trim().isEmpty()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return valor;
    }
}