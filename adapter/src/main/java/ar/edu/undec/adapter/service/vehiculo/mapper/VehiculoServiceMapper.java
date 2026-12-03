package ar.edu.undec.adapter.service.vehiculo.mapper;

import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.springframework.stereotype.Component;
import vehiculo.modelo.Vehiculo;

@Component
public class VehiculoServiceMapper {
    public Vehiculo toDomain(VehiculoDTO dto) {
        return Vehiculo.factory(dto.getPatente(), dto.getMarca(), dto.getFechaIngreso(),
                dto.getTipo(), dto.getTarifaDiaria());
    }

    public VehiculoDTO toDto(Vehiculo vehiculo) {
        return new VehiculoDTO(vehiculo.getId(), vehiculo.getPatente(), vehiculo.getMarca(),
                vehiculo.getFechaIngreso(), vehiculo.getTipo(), vehiculo.getTarifaDiaria());
    }
}
