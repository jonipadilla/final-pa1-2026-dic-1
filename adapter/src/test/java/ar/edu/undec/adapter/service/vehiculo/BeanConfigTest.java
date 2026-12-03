package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.service.vehiculo.beanconfig.BeanConfig;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;
import vehiculo.output.ListarVehiculosRepository;
import vehiculo.output.RegistrarVehiculoRepository;
import vehiculo.exception.VehiculoNoEncontradoException;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BeanConfigTest {
    @Test
    void configuracion_PublicaLosTresCasosDeUsoComoInputs() {
        RegistrarVehiculoRepository registrar = mock(RegistrarVehiculoRepository.class);
        ListarVehiculosRepository listar = mock(ListarVehiculosRepository.class);
        BuscarVehiculoPorPatenteRepository buscar = mock(BuscarVehiculoPorPatenteRepository.class);
        when(listar.listar()).thenReturn(List.of());
        when(buscar.buscarPorPatente("ZZ999ZZ")).thenReturn(Optional.empty());

        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
            context.registerBean(RegistrarVehiculoRepository.class, () -> registrar);
            context.registerBean(ListarVehiculosRepository.class, () -> listar);
            context.registerBean(BuscarVehiculoPorPatenteRepository.class, () -> buscar);
            context.register(BeanConfig.class);
            context.refresh();

            assertNotNull(context.getBean(RegistrarVehiculoInput.class));
            assertTrue(context.getBean(ListarVehiculosInput.class).listar().isEmpty());
            assertThrows(VehiculoNoEncontradoException.class,
                    () -> context.getBean(BuscarVehiculoPorPatenteInput.class).buscarPorPatente("ZZ999ZZ"));
            verify(listar).listar();
            verify(buscar).buscarPorPatente("ZZ999ZZ");
        }
    }
}
