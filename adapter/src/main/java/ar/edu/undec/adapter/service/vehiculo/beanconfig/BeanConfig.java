package ar.edu.undec.adapter.service.vehiculo.beanconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.output.RegistrarVehiculoRepository;
import vehiculo.usecase.RegistrarVehiculoUseCase;

@Configuration
public class BeanConfig {
    @Bean
    public RegistrarVehiculoInput registrarVehiculoInput(RegistrarVehiculoRepository repository) {
        return new RegistrarVehiculoUseCase(repository);
    }
}
