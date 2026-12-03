package model;

import org.junit.jupiter.api.Test;
import vehiculo.exception.IdNuloException;
import vehiculo.exception.PatenteFormatoInvalidoException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoReconstruirTest {

    @Test
    void reconstruir_DeberiaConservarIdentificadorYAtributos() {
        UUID id = UUID.randomUUID();
        LocalDate fecha = LocalDate.of(2025, 5, 10);

        Vehiculo vehiculo = Vehiculo.reconstruir(
                id, "AB123CD", "Toyota", fecha, TipoVehiculo.CAMIONETA, 60000);

        assertEquals(id, vehiculo.getId());
        assertEquals("AB123CD", vehiculo.getPatente());
        assertEquals("Toyota", vehiculo.getMarca());
        assertEquals(fecha, vehiculo.getFechaIngreso());
        assertEquals(TipoVehiculo.CAMIONETA, vehiculo.getTipo());
        assertEquals(60000, vehiculo.getTarifaDiaria());
    }

    @Test
    void reconstruir_DeberiaRechazarIdNulo() {
        assertThrows(IdNuloException.class, () -> Vehiculo.reconstruir(
                null, "AB123CD", "Toyota", LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA, 60000));
    }

    @Test
    void reconstruir_DeberiaRechazarPatenteNula() {
        assertThrows(PatenteNulaException.class, () -> Vehiculo.reconstruir(
                UUID.randomUUID(), null, "Toyota", LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA, 60000));
    }

    @Test
    void reconstruir_DeberiaRechazarPatenteConFormatoInvalido() {
        assertThrows(PatenteFormatoInvalidoException.class, () -> Vehiculo.reconstruir(
                UUID.randomUUID(), "ABC123", "Toyota", LocalDate.of(2025, 5, 10),
                TipoVehiculo.CAMIONETA, 60000));
    }
}
