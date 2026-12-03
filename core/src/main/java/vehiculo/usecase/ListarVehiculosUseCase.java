package vehiculo.usecase;

import vehiculo.input.ListarVehiculosInput;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;
import java.util.List;

public class ListarVehiculosUseCase implements ListarVehiculosInput {
    private final ListarVehiculosRepository repository;

    public ListarVehiculosUseCase(ListarVehiculosRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Vehiculo> listar() {
        return repository.listar();
    }
}
