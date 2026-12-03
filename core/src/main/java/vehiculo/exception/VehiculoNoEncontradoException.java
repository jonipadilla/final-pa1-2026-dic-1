package vehiculo.exception;

public class VehiculoNoEncontradoException extends RuntimeException {
    public VehiculoNoEncontradoException(String patente) {
        super("No se encontro un vehiculo con patente: " + patente);
    }
}
