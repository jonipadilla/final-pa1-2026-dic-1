package ar.edu.undec.adapter.data.vehiculo;

import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import ar.edu.undec.adapter.data.vehiculo.repoimplementacion.RegistrarVehiculoImpl;
import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ar.edu.undec.adapter.data.exception.DataBaseException;
import org.springframework.dao.DataAccessResourceFailureException;
import vehiculo.modelo.Vehiculo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RegistrarVehiculoDataTest {

    @Mock
    private VehiculoRepositoryJpa vehiculoRepositoryJpa;

    @Mock
    private VehiculoDataMapper vehiculoDataMapper;

    @InjectMocks
    private RegistrarVehiculoImpl registrarVehiculoImpl;

    @Test
    void guardar_ProcesoCorrecto_DevuelveVehiculoGuardado() {
        Vehiculo vehiculoCore = FactoryVehiculoAdapter.sampleCore(1);
        VehiculoEntity entity = FactoryVehiculoAdapter.sampleEntity(1);

        when(vehiculoDataMapper.toEntity(vehiculoCore)).thenReturn(entity);
        when(vehiculoRepositoryJpa.save(entity)).thenReturn(entity);
        when(vehiculoDataMapper.toDomain(entity)).thenReturn(vehiculoCore);

        Vehiculo resultado = registrarVehiculoImpl.guardar(vehiculoCore);

        assertNotNull(resultado);
        assertEquals(vehiculoCore.getPatente(), resultado.getPatente());
        verify(vehiculoRepositoryJpa).save(any(VehiculoEntity.class));
    }

    @Test
    void existsByPatente_DevuelveResultadoDelRepositorio() {
        when(vehiculoRepositoryJpa.existsByPatente("AB101CD")).thenReturn(true);
        when(vehiculoRepositoryJpa.existsByPatente("ZZ999ZZ")).thenReturn(false);

        assertEquals(true, registrarVehiculoImpl.existsByPatente("AB101CD"));
        assertEquals(false, registrarVehiculoImpl.existsByPatente("ZZ999ZZ"));
        verify(vehiculoRepositoryJpa).existsByPatente("AB101CD");
        verify(vehiculoRepositoryJpa).existsByPatente("ZZ999ZZ");
        verifyNoInteractions(vehiculoDataMapper);
    }

    @Test
    void existsByPatente_FallaDeAcceso_LanzaDataBaseException() {
        when(vehiculoRepositoryJpa.existsByPatente("AB101CD"))
                .thenThrow(new DataAccessResourceFailureException("Sin conexion"));

        assertThrows(DataBaseException.class,
                () -> registrarVehiculoImpl.existsByPatente("AB101CD"));
        verifyNoInteractions(vehiculoDataMapper);
    }

    @Test
    void guardar_FallaDeAcceso_LanzaDataBaseException() {
        Vehiculo vehiculo = FactoryVehiculoAdapter.sampleCore(1);
        VehiculoEntity entity = FactoryVehiculoAdapter.sampleEntity(1);
        when(vehiculoDataMapper.toEntity(vehiculo)).thenReturn(entity);
        when(vehiculoRepositoryJpa.save(entity))
                .thenThrow(new DataAccessResourceFailureException("Sin conexion"));

        assertThrows(DataBaseException.class, () -> registrarVehiculoImpl.guardar(vehiculo));
        org.mockito.Mockito.verify(vehiculoDataMapper, org.mockito.Mockito.never())
                .toDomain(any(VehiculoEntity.class));
    }
}
