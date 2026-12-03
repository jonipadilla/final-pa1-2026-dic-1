package ar.edu.undec.adapter.service.vehiculo.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import vehiculo.modelo.TipoVehiculo;
import java.time.LocalDate;
import java.util.UUID;

public class VehiculoDTO {
    private UUID id;

    private String patente;

    private String marca;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaIngreso;

    private TipoVehiculo tipo;

    private double tarifaDiaria;

    public VehiculoDTO() {
    }

    public VehiculoDTO(UUID id, String patente, String marca, LocalDate fechaIngreso, TipoVehiculo tipo, double tarifaDiaria) {
        this.id = id;
        this.patente = patente;
        this.marca = marca;
        this.fechaIngreso = fechaIngreso;
        this.tipo = tipo;
        this.tarifaDiaria = tarifaDiaria;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public LocalDate getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(LocalDate fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public TipoVehiculo getTipo() { return tipo; }
    public void setTipo(TipoVehiculo tipo) { this.tipo = tipo; }

    public double getTarifaDiaria() { return tarifaDiaria; }
    public void setTarifaDiaria(double tarifaDiaria) { this.tarifaDiaria = tarifaDiaria; }
}
