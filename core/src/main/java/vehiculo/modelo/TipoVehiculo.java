package vehiculo.modelo;

public enum TipoVehiculo {
    AUTO(30000),
    CAMIONETA(55000),
    UTILITARIO(45000);

    private final double tarifaMinima;

    TipoVehiculo(double tarifaMinima) {
        this.tarifaMinima = tarifaMinima;
    }

    public double getTarifaMinima() {
        return tarifaMinima;
    }
}
