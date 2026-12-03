package vehiculo.exception;

public class TarifaDiariaInvalidaException extends RuntimeException {
    public TarifaDiariaInvalidaException() {
        super("La tarifa diaria debe ser finita, positiva y respetar el minimo del tipo de vehiculo.");
    }
}
