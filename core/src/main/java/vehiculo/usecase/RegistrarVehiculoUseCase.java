package vehiculo.usecase;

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
        if (!repository.existsByPatente(vehiculo.getPatente())) {
            return repository.guardar(vehiculo);
        }
        // Pendiente del siguiente ciclo TDD: excepción para patente duplicada.
        return null;
    }
}
