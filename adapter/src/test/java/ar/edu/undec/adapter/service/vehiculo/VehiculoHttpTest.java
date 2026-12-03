package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.factory.FactoryVehiculoAdapter;
import ar.edu.undec.adapter.handler.GeneralExceptionHandler;
import ar.edu.undec.adapter.service.vehiculo.controller.BuscarVehiculoPorPatenteController;
import ar.edu.undec.adapter.service.vehiculo.controller.ListarVehiculosController;
import ar.edu.undec.adapter.service.vehiculo.controller.RegistrarVehiculoController;
import ar.edu.undec.adapter.service.vehiculo.mapper.VehiculoServiceMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import vehiculo.exception.*;
import vehiculo.input.BuscarVehiculoPorPatenteInput;
import vehiculo.input.ListarVehiculosInput;
import vehiculo.input.RegistrarVehiculoInput;
import vehiculo.modelo.Vehiculo;

import java.util.List;
import java.util.stream.Stream;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class VehiculoHttpTest {
    private RegistrarVehiculoInput registrar;
    private ListarVehiculosInput listar;
    private BuscarVehiculoPorPatenteInput buscar;
    private MockMvc mvc;

    private static final String DATOS_VALIDOS = """
            {
              "patente": "AB101CD",
              "marca": "Toyota",
              "fechaIngreso": "2025-03-15",
              "tipo": "CAMIONETA",
              "tarifaDiaria": 60000
            }
            """;

    @BeforeEach
    void configurar() {
        registrar = mock(RegistrarVehiculoInput.class);
        listar = mock(ListarVehiculosInput.class);
        buscar = mock(BuscarVehiculoPorPatenteInput.class);
        VehiculoServiceMapper mapper = new VehiculoServiceMapper();
        mvc = MockMvcBuilders.standaloneSetup(
                new RegistrarVehiculoController(registrar, mapper),
                new ListarVehiculosController(listar, mapper),
                new BuscarVehiculoPorPatenteController(buscar, mapper))
                .setControllerAdvice(new GeneralExceptionHandler())
                .build();
    }

    @Test
    void registrar_DatosValidos_Devuelve201ConVehiculo() throws Exception {
        when(registrar.registrar(any(Vehiculo.class))).thenAnswer(invocation -> invocation.getArgument(0));

        mvc.perform(post("/vehiculos").contentType(MediaType.APPLICATION_JSON).content(DATOS_VALIDOS))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.patente").value("AB101CD"))
                .andExpect(jsonPath("$.marca").value("Toyota"))
                .andExpect(jsonPath("$.fechaIngreso").value("2025-03-15"))
                .andExpect(jsonPath("$.tipo").value("CAMIONETA"))
                .andExpect(jsonPath("$.tarifaDiaria").value(60000));
        verify(registrar).registrar(any(Vehiculo.class));
    }

    @Test
    void listar_ConRegistros_Devuelve200ConLista() throws Exception {
        List<Vehiculo> vehiculos = FactoryVehiculoAdapter.sampleManyCore(2);
        when(listar.listar()).thenReturn(vehiculos);

        mvc.perform(get("/vehiculos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(vehiculos.get(0).getId().toString()))
                .andExpect(jsonPath("$[0].patente").value("AB100CD"))
                .andExpect(jsonPath("$[1].patente").value("AB101CD"));
        verify(listar).listar();
    }

    @Test
    void listar_SinRegistros_Devuelve204SinCuerpo() throws Exception {
        when(listar.listar()).thenReturn(List.of());

        mvc.perform(get("/vehiculos"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));
        verify(listar).listar();
    }

    @Test
    void buscar_Existente_Devuelve200ConVehiculo() throws Exception {
        Vehiculo vehiculo = FactoryVehiculoAdapter.sampleCore(1);
        when(buscar.buscarPorPatente("AB101CD")).thenReturn(vehiculo);

        mvc.perform(get("/vehiculos/AB101CD"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(vehiculo.getId().toString()))
                .andExpect(jsonPath("$.patente").value("AB101CD"));
        verify(buscar).buscarPorPatente("AB101CD");
    }

    @Test
    void buscar_Inexistente_Devuelve404() throws Exception {
        VehiculoNoEncontradoException error = new VehiculoNoEncontradoException("ZZ999ZZ");
        when(buscar.buscarPorPatente("ZZ999ZZ")).thenThrow(error);

        mvc.perform(get("/vehiculos/ZZ999ZZ"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(error.getMessage()));
    }

    @Test
    void registrar_Duplicado_Devuelve409() throws Exception {
        VehiculoDuplicadoException error = new VehiculoDuplicadoException("AB101CD");
        when(registrar.registrar(any(Vehiculo.class))).thenThrow(error);

        mvc.perform(post("/vehiculos").contentType(MediaType.APPLICATION_JSON).content(DATOS_VALIDOS))
                .andExpect(status().isConflict())
                .andExpect(content().string(error.getMessage()));
    }

    @Test
    void registrar_PatenteInvalida_Devuelve400SinInvocarCasoDeUso() throws Exception {
        mvc.perform(post("/vehiculos").contentType(MediaType.APPLICATION_JSON)
                        .content(DATOS_VALIDOS.replace("AB101CD", "INVALIDA")))
                .andExpect(status().isBadRequest());
        verifyNoInteractions(registrar);
    }

    @ParameterizedTest
    @MethodSource("erroresDeDominio")
    void registrar_ErrorDeDominio_Devuelve400(RuntimeException error) throws Exception {
        when(registrar.registrar(any(Vehiculo.class))).thenThrow(error);

        mvc.perform(post("/vehiculos").contentType(MediaType.APPLICATION_JSON).content(DATOS_VALIDOS))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(error.getMessage()));
    }

    static Stream<RuntimeException> erroresDeDominio() {
        return Stream.of(
                new IdNuloException(),
                new PatenteNulaException(),
                new PatenteFormatoInvalidoException(),
                new MarcaNulaException(),
                new FechaIngresoNulaException(),
                new FechaIngresoInvalidaException(),
                new TipoVehiculoNuloException(),
                new TarifaDiariaInvalidaException());
    }
}
