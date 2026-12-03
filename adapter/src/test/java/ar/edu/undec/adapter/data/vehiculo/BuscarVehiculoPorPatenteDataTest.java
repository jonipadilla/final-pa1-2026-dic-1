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

import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.BuscarVehiculoPorPatenteImpl;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class BuscarVehiculoPorPatenteDataTest {
    @Mock private VehiculoRepositoryJpa repository;
    @Mock private VehiculoDataMapper mapper;
    @InjectMocks private BuscarVehiculoPorPatenteImpl adapter;

    @Test
    void buscarPorPatente_Existente_DevuelveDominio() {
        VehiculoEntity entity = FactoryVehiculoAdapter.sampleEntity(1);
        Vehiculo vehiculo = FactoryVehiculoAdapter.sampleCore(1);
        when(repository.findByPatente("AB101CD")).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(vehiculo);

        assertEquals(Optional.of(vehiculo), adapter.buscarPorPatente("AB101CD"));
        verify(repository).findByPatente("AB101CD");
        verify(mapper).toDomain(entity);
    }

    @Test
    void buscarPorPatente_Inexistente_DevuelveOptionalVacio() {
        when(repository.findByPatente("ZZ999ZZ")).thenReturn(Optional.empty());

        assertTrue(adapter.buscarPorPatente("ZZ999ZZ").isEmpty());
        verify(repository).findByPatente("ZZ999ZZ");
        verifyNoInteractions(mapper);
    }

    @Test
    void buscarPorPatente_FallaDeAcceso_LanzaDataBaseException() {
        when(repository.findByPatente("AB101CD"))
                .thenThrow(new DataAccessResourceFailureException("Sin conexion"));

        assertThrows(DataBaseException.class, () -> adapter.buscarPorPatente("AB101CD"));
        verifyNoInteractions(mapper);
    }
}
