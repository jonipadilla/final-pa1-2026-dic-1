package vehiculo.output;

import vehiculo.modelo.Vehiculo;

public interface RegistrarVehiculoRepository {
    boolean existsByPatente(String patente);
    Vehiculo guardar(Vehiculo vehiculo);
}
