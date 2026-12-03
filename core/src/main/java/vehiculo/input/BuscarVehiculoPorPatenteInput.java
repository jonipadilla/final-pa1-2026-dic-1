package vehiculo.input;

import vehiculo.modelo.Vehiculo;

public interface BuscarVehiculoPorPatenteInput {
    Vehiculo buscarPorPatente(String patente);
}
