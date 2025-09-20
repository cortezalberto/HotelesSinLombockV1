package entidades;

import java.io.Serializable;
import java.util.Objects;
// Clase Legajo
public class Legajo implements Serializable {
    private final String numero;
    private Empleado empleado;

    public Legajo(String numero) {
        this.numero = validarString(numero, "El número de legajo no puede ser nulo ni vacío");
    }

    public String getNumero() {
        return numero;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        if (this.empleado != empleado) {
            this.empleado = empleado;
            if (empleado != null && empleado.getLegajo() != this) {
                empleado.setLegajo(this);
            }
        }
    }

    @Override
    public String toString() {
        return "Legajo{" +
                "numero='" + numero + '\'' +
                ", empleado=" + (empleado != null ? empleado.getNombre() + " " + empleado.getApellido() : "null") +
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