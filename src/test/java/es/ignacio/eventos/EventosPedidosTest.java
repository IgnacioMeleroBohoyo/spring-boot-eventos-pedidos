package es.ignacio.eventos;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class EventosPedidosTest {
    @Autowired MockMvc mockMvc;
    @Test void crearPedidoDisparaNotificacionYReservaDeStock() throws Exception {
        mockMvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cliente\":\"Ana\",\"producto\":\"Teclado\",\"cantidad\":2,\"precioUnitario\":49.99}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.total").value(99.98));
        mockMvc.perform(get("/api/notificaciones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasItem(containsString("confirmado para Ana"))));
        mockMvc.perform(get("/api/stock/movimientos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasItem(containsString("Stock reservado"))));
    }
    @Test void solicitudInvalidaDevuelve400() throws Exception {
        mockMvc.perform(post("/api/pedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cliente\":\"\",\"producto\":\"Teclado\",\"cantidad\":0,\"precioUnitario\":-1}"))
                .andExpect(status().isBadRequest());
    }
    @Test void pedidoInexistenteDevuelve404() throws Exception {
        mockMvc.perform(get("/api/pedidos/999999")).andExpect(status().isNotFound());
    }
}
