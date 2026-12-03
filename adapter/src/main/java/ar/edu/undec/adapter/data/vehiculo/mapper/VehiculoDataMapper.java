package ar.edu.undec.adapter.data.vehiculo.mapper;

import ar.edu.undec.adapter.data.vehiculo.model.VehiculoEntity;
import org.springframework.stereotype.Component;
import vehiculo.modelo.Vehiculo;

@Component
public class VehiculoDataMapper {
    public VehiculoEntity toEntity(Vehiculo vehiculo) {
        return new VehiculoEntity(vehiculo.getId(), vehiculo.getPatente(), vehiculo.getMarca(),
                vehiculo.getFechaIngreso(), vehiculo.getTipo(), vehiculo.getTarifaDiaria());
    }

    public Vehiculo toDomain(VehiculoEntity entity) {
        return Vehiculo.reconstruir(entity.getId(), entity.getPatente(), entity.getMarca(),
                entity.getFechaIngreso(), entity.getTipo(), entity.getTarifaDiaria());
    }
}
