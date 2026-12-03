package ar.edu.undec.adapter.service.vehiculo.controller;

import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.modelo.Vehiculo;

@RestController
@RequestMapping("/vehiculos")
public class RegistrarVehiculoController {
    private final RegistrarVehiculoInput registrarVehiculoInput;
    private final VehiculoServiceMapper mapper;

    public RegistrarVehiculoController(RegistrarVehiculoInput registrarVehiculoInput,
                                       VehiculoServiceMapper mapper) {
        this.registrarVehiculoInput = registrarVehiculoInput;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<VehiculoDTO> registrar(@RequestBody VehiculoDTO dto) {
        Vehiculo vehiculo = mapper.toDomain(dto);
        Vehiculo registrado = registrarVehiculoInput.registrar(vehiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(registrado));
    }
}
