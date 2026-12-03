package usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vehiculo.exception.VehiculoDuplicadoException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.RegistrarVehiculoRepository;
import vehiculo.usecase.RegistrarVehiculoUseCase;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RegistrarVehiculoUseCaseTest {

    @Mock
    private RegistrarVehiculoRepository registrarVehiculoRepository;

    @InjectMocks
    private RegistrarVehiculoUseCase registrarVehiculoUseCase;

    @Test
    void registrar_DeberiaRegistrarVehiculoCuandoPatenteNoExiste() {
        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA,
                60000
        );

        when(registrarVehiculoRepository.existsByPatente("AB123CD")).thenReturn(false);
        when(registrarVehiculoRepository.guardar(any(Vehiculo.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Vehiculo resultado = registrarVehiculoUseCase.registrar(vehiculo);

        assertNotNull(resultado);
        assertEquals("AB123CD", resultado.getPatente());
        verify(registrarVehiculoRepository, times(1)).existsByPatente("AB123CD");
        verify(registrarVehiculoRepository, times(1)).guardar(vehiculo);
    }

    @Test
    void registrar_PatenteDuplicada_DeberiaLanzarExcepcionSinGuardar() {
        Vehiculo vehiculo = Vehiculo.factory(
                "AB123CD",
                "Toyota",
                LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA,
                60000
        );
        when(registrarVehiculoRepository.existsByPatente("AB123CD")).thenReturn(true);

        assertThrows(VehiculoDuplicadoException.class,
                () -> registrarVehiculoUseCase.registrar(vehiculo));

        verify(registrarVehiculoRepository).existsByPatente("AB123CD");
        verify(registrarVehiculoRepository, never()).guardar(any(Vehiculo.class));
    }

    // TODO: Crear las clases de test para ListarVehiculosUseCase y BuscarVehiculoPorPatenteUseCase.
}
