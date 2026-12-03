package vehiculo.output;

import vehiculo.modelo.Vehiculo;
import java.util.List;

public interface ListarVehiculosRepository {
    List<Vehiculo> listar();
}
