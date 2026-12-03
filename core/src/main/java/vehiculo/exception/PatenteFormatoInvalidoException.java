package vehiculo.exception;

public class PatenteFormatoInvalidoException extends RuntimeException {
    public PatenteFormatoInvalidoException() {
        super("La patente debe tener dos letras mayúsculas, tres dígitos y dos letras mayúsculas.");
    }
}
