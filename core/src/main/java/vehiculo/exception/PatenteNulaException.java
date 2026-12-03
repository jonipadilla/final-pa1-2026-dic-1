package vehiculo.exception;

public class PatenteNulaException extends RuntimeException {
    public PatenteNulaException() {
        super("La patente es obligatoria.");
    }
}
