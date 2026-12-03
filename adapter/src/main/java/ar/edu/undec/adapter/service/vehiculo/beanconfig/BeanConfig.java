package ar.edu.undec.adapter.service.vehiculo.beanconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.output.RegistrarVehiculoRepository;
import vehiculo.usecase.RegistrarVehiculoUseCase;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.output.ListarVehiculosRepository;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;
import vehiculo.usecase.ListarVehiculosUseCase;
import vehiculo.usecase.BuscarVehiculoPorPatenteUseCase;

@Configuration
public class BeanConfig {
    @Bean
    public RegistrarVehiculoInput registrarVehiculoInput(RegistrarVehiculoRepository repository) {
        return new RegistrarVehiculoUseCase(repository);
    }

    @Bean
    public ListarVehiculosInput listarVehiculosInput(ListarVehiculosRepository repository) {
        return new ListarVehiculosUseCase(repository);
    }

    @Bean
    public BuscarVehiculoPorPatenteInput buscarVehiculoPorPatenteInput(
            BuscarVehiculoPorPatenteRepository repository) {
        return new BuscarVehiculoPorPatenteUseCase(repository);
    }
}
