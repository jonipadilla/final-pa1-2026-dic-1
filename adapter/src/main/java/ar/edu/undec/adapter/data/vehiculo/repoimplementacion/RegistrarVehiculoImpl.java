package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.stereotype.Repository;
import org.springframework.dao.DataAccessException;
import ar.edu.undec.adapter.data.exception.DataBaseException;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.RegistrarVehiculoRepository;

@Repository
public class RegistrarVehiculoImpl implements RegistrarVehiculoRepository {
    private final VehiculoRepositoryJpa repositoryJpa;
    private final VehiculoDataMapper mapper;

    public RegistrarVehiculoImpl(VehiculoRepositoryJpa repositoryJpa, VehiculoDataMapper mapper) {
        this.repositoryJpa = repositoryJpa;
        this.mapper = mapper;
    }

    @Override
    public boolean existsByPatente(String patente) {
        try {
            return repositoryJpa.existsByPatente(patente);
        } catch (DataAccessException ex) {
            throw new DataBaseException("No se pudo consultar la existencia de la patente.", ex);
        }
    }

    @Override
    public Vehiculo guardar(Vehiculo vehiculo) {
        VehiculoEntity entity = mapper.toEntity(vehiculo);
        VehiculoEntity guardado;
        try {
            guardado = repositoryJpa.save(entity);
        } catch (DataAccessException ex) {
            throw new DataBaseException("No se pudo guardar el vehiculo.", ex);
        }
        return mapper.toDomain(guardado);
    }
}
