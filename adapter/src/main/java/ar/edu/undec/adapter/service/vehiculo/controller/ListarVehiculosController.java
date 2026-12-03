package ar.edu.undec.adapter.service.vehiculo.controller;

import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.modelo.Vehiculo;

import java.util.List;

@RestController
@RequestMapping("/vehiculos")
public class ListarVehiculosController {
    private final ListarVehiculosInput listarVehiculosInput;
    private final VehiculoServiceMapper mapper;

    public ListarVehiculosController(ListarVehiculosInput listarVehiculosInput,
                                    VehiculoServiceMapper mapper) {
        this.listarVehiculosInput = listarVehiculosInput;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<VehiculoDTO>> listar() {
        List<Vehiculo> vehiculos = listarVehiculosInput.listar();
        if (vehiculos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(vehiculos.stream().map(mapper::toDto).toList());
    }
}
