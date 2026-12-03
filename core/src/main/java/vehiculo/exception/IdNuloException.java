package vehiculo.exception;

public class IdNuloException extends RuntimeException {
    public IdNuloException() {
        super("El identificador es obligatorio para reconstruir un vehiculo.");
    }
}
