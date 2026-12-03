package vehiculo.exception;

public class FechaIngresoInvalidaException extends RuntimeException {
    public FechaIngresoInvalidaException() {
        super("La fecha de ingreso no puede ser posterior a la fecha actual.");
    }
}
