package ar.edu.undec.adapter.data.vehiculo.crud;

import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.data.repository.CrudRepository;
import java.util.UUID;
import java.util.Optional;

public interface VehiculoRepositoryJpa extends CrudRepository<VehiculoEntity, UUID> {
    boolean existsByPatente(String patente);
    Optional<VehiculoEntity> findByPatente(String patente);
}
