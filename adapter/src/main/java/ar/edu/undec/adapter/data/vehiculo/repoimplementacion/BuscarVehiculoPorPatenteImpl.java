package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.BuscarVehiculoPorPatenteRepository;

import java.util.Optional;

@Repository
public class BuscarVehiculoPorPatenteImpl implements BuscarVehiculoPorPatenteRepository {
    private final VehiculoRepositoryJpa repositoryJpa;
    private final VehiculoDataMapper mapper;

    public BuscarVehiculoPorPatenteImpl(VehiculoRepositoryJpa repositoryJpa, VehiculoDataMapper mapper) {
        this.repositoryJpa = repositoryJpa;
        this.mapper = mapper;
    }

    @Override
    public Optional<Vehiculo> buscarPorPatente(String patente) {
        Optional<VehiculoEntity> entity;
        try {
            entity = repositoryJpa.findByPatente(patente);
        } catch (DataAccessException ex) {
            throw new DataBaseException("No se pudo buscar el vehiculo por patente.", ex);
        }
        return entity.map(mapper::toDomain);
    }
}
