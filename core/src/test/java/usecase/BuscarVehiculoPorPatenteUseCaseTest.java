package usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vehiculo.exception.VehiculoNoEncontradoException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;
import vehiculo.usecase.BuscarVehiculoPorPatenteUseCase;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BuscarVehiculoPorPatenteUseCaseTest {
    @Mock
    private BuscarVehiculoPorPatenteRepository repository;

    @InjectMocks
    private BuscarVehiculoPorPatenteUseCase useCase;

    @Test
    void buscarPorPatente_Existente_DevuelveVehiculo() {
        Vehiculo vehiculo = Vehiculo.factory("AB123CD", "Toyota",
                LocalDate.of(2025, 5, 10), TipoVehiculo.AUTO, 30000);
        when(repository.buscarPorPatente("AB123CD")).thenReturn(Optional.of(vehiculo));

        Vehiculo resultado = useCase.buscarPorPatente("AB123CD");

        assertSame(vehiculo, resultado);
        verify(repository).buscarPorPatente("AB123CD");
    }

    @Test
    void buscarPorPatente_Inexistente_LanzaExcepcion() {
        when(repository.buscarPorPatente("ZZ999ZZ")).thenReturn(Optional.empty());

        assertThrows(VehiculoNoEncontradoException.class,
                () -> useCase.buscarPorPatente("ZZ999ZZ"));

        verify(repository).buscarPorPatente("ZZ999ZZ");
    }
}
