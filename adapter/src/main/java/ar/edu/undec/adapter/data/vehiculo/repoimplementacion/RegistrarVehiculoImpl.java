package ar.edu.undec.adapter.data.vehiculo.repoimplementacion;

import ar.edu.undec.adapter.data.vehiculo.crud.VehiculoRepositoryJpa;
import ar.edu.undec.adapter.data.vehiculo.mapper.VehiculoDataMapper;
import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.stereotype.Repository;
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
        return repositoryJpa.existsByPatente(patente);
    }

    @Override
    public Vehiculo guardar(Vehiculo vehiculo) {
        VehiculoEntity entity = mapper.toEntity(vehiculo);
        VehiculoEntity guardado = repositoryJpa.save(entity);
        return mapper.toDomain(guardado);
    }
}
