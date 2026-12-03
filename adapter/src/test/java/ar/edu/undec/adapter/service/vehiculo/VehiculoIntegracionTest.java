package ar.edu.undec.adapter.service.vehiculo;

import ar.edu.undec.adapter.AdapterApplication;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = AdapterApplication.class, properties = {
        "spring.datasource.url=jdbc:h2:mem:flota_integracion;DB_CLOSE_DELAY=-1",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.show-sql=false"
})
@AutoConfigureMockMvc
@Transactional
class VehiculoIntegracionTest {
    @Autowired private MockMvc mvc;
    @Autowired private ObjectMapper objectMapper;

    @Test
    void flujoCompleto_ConH2_ConservaIdentidadYRespondeErrores() throws Exception {
        mvc.perform(get("/vehiculos")).andExpect(status().isNoContent());

        UUID idDelCliente = UUID.randomUUID();
        String request = """
                {
                  "id": "%s",
                  "patente": "AB123CD",
                  "marca": "Toyota",
                  "fechaIngreso": "2025-05-10",
                  "tipo": "CAMIONETA",
                  "tarifaDiaria": 60000
                }
                """.formatted(idDelCliente);

        String respuesta = mvc.perform(post("/vehiculos")
                        .contentType(MediaType.APPLICATION_JSON).content(request))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.fechaIngreso").value("2025-05-10"))
                .andReturn().getResponse().getContentAsString();
        JsonNode creado = objectMapper.readTree(respuesta);
        String id = creado.get("id").asText();
        assertNotEquals(idDelCliente, UUID.fromString(id));

        mvc.perform(get("/vehiculos/AB123CD"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.marca").value("Toyota"))
                .andExpect(jsonPath("$.tipo").value("CAMIONETA"))
                .andExpect(jsonPath("$.tarifaDiaria").value(60000));

        mvc.perform(get("/vehiculos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(id));

        mvc.perform(post("/vehiculos").contentType(MediaType.APPLICATION_JSON).content(request))
                .andExpect(status().isConflict());
        mvc.perform(get("/vehiculos/ZZ999ZZ")).andExpect(status().isNotFound());
        mvc.perform(post("/vehiculos").contentType(MediaType.APPLICATION_JSON)
                        .content(request.replace("AB123CD", "EF456GH").replace("60000", "100")))
                .andExpect(status().isBadRequest());

        mvc.perform(get("/vehiculos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}
