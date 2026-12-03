package usecase;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;
import vehiculo.usecase.ListarVehiculosUseCase;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListarVehiculosUseCaseTest {
    @Mock
    private ListarVehiculosRepository repository;

    @InjectMocks
    private ListarVehiculosUseCase useCase;

    @Test
    void listar_ConRegistros_DevuelveTodosLosVehiculos() {
        Vehiculo auto = Vehiculo.factory("AB123CD", "Toyota",
                LocalDate.of(2025, 5, 10), TipoVehiculo.AUTO, 30000);
        Vehiculo camioneta = Vehiculo.factory("EF456GH", "Ford",
                LocalDate.of(2025, 5, 10), TipoVehiculo.CAMIONETA, 55000);
        when(repository.listar()).thenReturn(List.of(auto, camioneta));

        List<Vehiculo> resultado = useCase.listar();

        assertEquals(List.of(auto, camioneta), resultado);
        verify(repository).listar();
    }

    @Test
    void listar_SinRegistros_DevuelveListaVacia() {
        when(repository.listar()).thenReturn(List.of());

        List<Vehiculo> resultado = useCase.listar();

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());
        verify(repository).listar();
    }
}
