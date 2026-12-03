package model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import vehiculo.exception.FechaIngresoInvalidaException;
import vehiculo.exception.FechaIngresoNulaException;
import vehiculo.exception.MarcaNulaException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.exception.TarifaDiariaInvalidaException;
import vehiculo.exception.TipoVehiculoNuloException;
import vehiculo.modelo.TipoVehiculo;
import vehiculo.modelo.Vehiculo;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoValidacionesTest {

    // Cada escenario se verifica tanto al crear como al reconstruir.
    private Vehiculo crear(boolean reconstruir, String patente, String marca,
                           LocalDate fecha, TipoVehiculo tipo, double tarifa) {
        if (reconstruir) {
            return Vehiculo.reconstruir(UUID.randomUUID(), patente, marca, fecha, tipo, tarifa);
        }
        return Vehiculo.factory(patente, marca, fecha, tipo, tarifa);
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void deberiaRechazarPatenteVaciaOEnBlanco(boolean reconstruir) {
        for (String patente : new String[]{"", "   ", "\t"}) {
            assertThrows(PatenteNulaException.class, () -> crear(
                    reconstruir, patente, "Toyota", LocalDate.now(), TipoVehiculo.AUTO, 30000));
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void deberiaRechazarMarcaNulaVaciaOEnBlanco(boolean reconstruir) {
        for (String marca : new String[]{null, "", "   ", "\t"}) {
            assertThrows(MarcaNulaException.class, () -> crear(
                    reconstruir, "AB123CD", marca, LocalDate.now(), TipoVehiculo.AUTO, 30000));
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void deberiaRechazarFechaNula(boolean reconstruir) {
        assertThrows(FechaIngresoNulaException.class, () -> crear(
                reconstruir, "AB123CD", "Toyota", null, TipoVehiculo.AUTO, 30000));
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void deberiaRechazarFechaFutura(boolean reconstruir) {
        assertThrows(FechaIngresoInvalidaException.class, () -> crear(
                reconstruir, "AB123CD", "Toyota", LocalDate.now().plusDays(1), TipoVehiculo.AUTO, 30000));
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void deberiaAceptarFechaActualYPasada(boolean reconstruir) {
        LocalDate hoy = LocalDate.now();
        for (LocalDate fecha : new LocalDate[]{hoy, hoy.minusDays(1)}) {
            Vehiculo vehiculo = assertDoesNotThrow(() -> crear(
                    reconstruir, "AB123CD", "Toyota", fecha, TipoVehiculo.AUTO, 30000));
            assertEquals(fecha, vehiculo.getFechaIngreso());
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void deberiaRechazarTipoNulo(boolean reconstruir) {
        assertThrows(TipoVehiculoNuloException.class, () -> crear(
                reconstruir, "AB123CD", "Toyota", LocalDate.now(), null, 60000));
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void deberiaRechazarTarifaNoPositivaONoFinita(boolean reconstruir) {
        for (TipoVehiculo tipo : TipoVehiculo.values()) {
            for (double tarifa : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
                assertThrows(TarifaDiariaInvalidaException.class, () -> crear(
                        reconstruir, "AB123CD", "Toyota", LocalDate.now(), tipo, tarifa));
            }
        }
    }

    @ParameterizedTest
    @ValueSource(booleans = {false, true})
    void deberiaRespetarMinimosSegunTipo(boolean reconstruir) {
        verificarMinimo(reconstruir, TipoVehiculo.AUTO, 30000);
        verificarMinimo(reconstruir, TipoVehiculo.UTILITARIO, 45000);
        verificarMinimo(reconstruir, TipoVehiculo.CAMIONETA, 55000);
    }

    private void verificarMinimo(boolean reconstruir, TipoVehiculo tipo, double minimo) {
        assertThrows(TarifaDiariaInvalidaException.class, () -> crear(
                reconstruir, "AB123CD", "Toyota", LocalDate.now(), tipo, minimo - 0.01));
        for (double tarifa : new double[]{minimo, minimo + 1}) {
            Vehiculo vehiculo = assertDoesNotThrow(() -> crear(
                    reconstruir, "AB123CD", "Toyota", LocalDate.now(), tipo, tarifa));
            assertEquals(tarifa, vehiculo.getTarifaDiaria());
        }
    }
}
