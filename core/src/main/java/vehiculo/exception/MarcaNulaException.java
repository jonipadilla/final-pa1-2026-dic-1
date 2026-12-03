package vehiculo.exception;

public class MarcaNulaException extends RuntimeException {
    public MarcaNulaException() {
        super("La marca es obligatoria.");
    }
}
