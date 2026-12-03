package vehiculo.exception;

public class FechaIngresoNulaException extends RuntimeException {
    public FechaIngresoNulaException() {
        super("La fecha de ingreso es obligatoria.");
    }
}
