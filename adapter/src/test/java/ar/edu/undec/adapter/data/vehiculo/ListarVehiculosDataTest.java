package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import vehiculo.modelo.Vehiculo;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.ListarVehiculosImpl;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class ListarVehiculosDataTest {
    @Mock private VehiculoRepositoryJpa repository;
    @Mock private VehiculoDataMapper mapper;
    @InjectMocks private ListarVehiculosImpl adapter;

    @Test
    void listar_ConRegistros_ConvierteTodosLosVehiculos() {
        List<VehiculoEntity> entities = FactoryVehiculoAdapter.sampleManyEntity(2);
        List<Vehiculo> vehiculos = FactoryVehiculoAdapter.sampleManyCore(2);
        when(repository.findAll()).thenReturn(entities);
        when(mapper.toDomain(entities.get(0))).thenReturn(vehiculos.get(0));
        when(mapper.toDomain(entities.get(1))).thenReturn(vehiculos.get(1));

        assertEquals(vehiculos, adapter.listar());
        verify(repository).findAll();
        verify(mapper).toDomain(entities.get(0));
        verify(mapper).toDomain(entities.get(1));
    }

    @Test
    void listar_SinRegistros_DevuelveListaVacia() {
        when(repository.findAll()).thenReturn(List.of());

        assertTrue(adapter.listar().isEmpty());
        verify(repository).findAll();
        verifyNoInteractions(mapper);
    }

    @Test
    void listar_FallaDeAcceso_LanzaDataBaseException() {
        when(repository.findAll()).thenThrow(new DataAccessResourceFailureException("Sin conexion"));

        assertThrows(DataBaseException.class, () -> adapter.listar());
        verifyNoInteractions(mapper);
    }
}
