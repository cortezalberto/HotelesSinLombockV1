package entidades;

import java.io.Serializable;

// Clase de Excepción personalizada
public class ReservaException extends Exception implements Serializable {
    public ReservaException(String message) {
        super(message);
    }
}