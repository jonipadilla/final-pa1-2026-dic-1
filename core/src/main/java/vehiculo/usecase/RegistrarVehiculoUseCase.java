package vehiculo.usecase;

import vehiculo.exception.VehiculoDuplicadoException;
import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.output.RegistrarVehiculoRepository;
import vehiculo.modelo.Vehiculo;

public class RegistrarVehiculoUseCase implements RegistrarVehiculoInput {
    private final RegistrarVehiculoRepository repository;

    public RegistrarVehiculoUseCase(RegistrarVehiculoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Vehiculo registrar(Vehiculo vehiculo) {
        if (repository.existsByPatente(vehiculo.getPatente())) {
            throw new VehiculoDuplicadoException(vehiculo.getPatente());
        }
        return repository.guardar(vehiculo);
    }
}
