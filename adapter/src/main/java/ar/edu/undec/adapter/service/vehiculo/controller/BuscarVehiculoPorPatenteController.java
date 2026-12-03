package ar.edu.undec.adapter.service.vehiculo.controller;

import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import ar.edu.undec.adapter.service.vehiculo.model.VehiculoDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.modelo.Vehiculo;

@RestController
@RequestMapping("/vehiculos")
public class BuscarVehiculoPorPatenteController {
    private final BuscarVehiculoPorPatenteInput buscarVehiculoPorPatenteInput;
    private final VehiculoServiceMapper mapper;

    public BuscarVehiculoPorPatenteController(BuscarVehiculoPorPatenteInput buscarVehiculoPorPatenteInput,
                                             VehiculoServiceMapper mapper) {
        this.buscarVehiculoPorPatenteInput = buscarVehiculoPorPatenteInput;
        this.mapper = mapper;
    }

    @GetMapping("/{patente}")
    public ResponseEntity<VehiculoDTO> buscarPorPatente(@PathVariable("patente") String patente) {
        Vehiculo vehiculo = buscarVehiculoPorPatenteInput.buscarPorPatente(patente);
        return ResponseEntity.ok(mapper.toDto(vehiculo));
    }
}
