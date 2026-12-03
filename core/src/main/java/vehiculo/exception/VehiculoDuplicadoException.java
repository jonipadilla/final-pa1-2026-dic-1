package vehiculo.exception;

public class VehiculoDuplicadoException extends RuntimeException {
    public VehiculoDuplicadoException(String patente) {
        super("Ya existe un vehiculo con patente: " + patente);
    }
}
