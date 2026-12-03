package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import vehiculo.modelo.Vehiculo;
import vehiculo.output.ListarVehiculosRepository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ListarVehiculosImpl implements ListarVehiculosRepository {
    private final VehiculoRepositoryJpa repositoryJpa;
    private final VehiculoDataMapper mapper;

    public ListarVehiculosImpl(VehiculoRepositoryJpa repositoryJpa, VehiculoDataMapper mapper) {
        this.repositoryJpa = repositoryJpa;
        this.mapper = mapper;
    }

    @Override
    public List<Vehiculo> listar() {
        List<VehiculoEntity> entities = new ArrayList<>();
        try {
            repositoryJpa.findAll().forEach(entities::add);
        } catch (DataAccessException ex) {
            throw new DataBaseException("No se pudieron listar los vehiculos.", ex);
        }
        return entities.stream().map(mapper::toDomain).toList();
    }
}
