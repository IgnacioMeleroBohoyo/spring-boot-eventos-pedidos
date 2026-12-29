package es.ignacio.eventos;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api")
public class PedidoController {
    private final ServicioPedidos servicio;
    private final OyentesPedido oyentes;
    public PedidoController(ServicioPedidos servicio, OyentesPedido oyentes) {
        this.servicio = servicio; this.oyentes = oyentes;
    }
    public record SolicitudPedido(@NotBlank String cliente, @NotBlank String producto,
                                  @Min(1) int cantidad, @NotNull @Positive BigDecimal precioUnitario) {}
    @PostMapping("/pedidos")
    @ResponseStatus(HttpStatus.CREATED)
    public Pedido crear(@Valid @RequestBody SolicitudPedido solicitud) {
        return servicio.crear(solicitud.cliente(), solicitud.producto(), solicitud.cantidad(), solicitud.precioUnitario());
    }
    @GetMapping("/pedidos/{id}")
    public ResponseEntity<?> buscar(@PathVariable long id) {
        return servicio.buscar(id).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Pedido no encontrado")));
    }
    @GetMapping("/notificaciones")
    public List<String> notificaciones() { return oyentes.notificaciones(); }
    @GetMapping("/stock/movimientos")
    public List<String> movimientosStock() { return oyentes.movimientosStock(); }
}
