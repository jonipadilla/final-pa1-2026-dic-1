package vehiculo.usecase;

import vehiculo.exception.VehiculoNoEncontradoException;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;

public class BuscarVehiculoPorPatenteUseCase implements BuscarVehiculoPorPatenteInput {
    private final BuscarVehiculoPorPatenteRepository repository;

    public BuscarVehiculoPorPatenteUseCase(BuscarVehiculoPorPatenteRepository repository) {
        this.repository = repository;
    }

    @Override
    public Vehiculo buscarPorPatente(String patente) {
        return repository.buscarPorPatente(patente)
                .orElseThrow(() -> new VehiculoNoEncontradoException(patente));
    }
}
