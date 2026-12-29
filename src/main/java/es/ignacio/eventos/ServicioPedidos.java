package es.ignacio.eventos;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
/**
 * Crea el pedido y publica el evento. No conoce a los listeners:
 * mañana se puede añadir otro (facturación, envío) sin tocar esta clase.
 */
@Service
public class ServicioPedidos {
    private final ApplicationEventPublisher publicador;
    private final Map<Long, Pedido> pedidos = new ConcurrentHashMap<>();
    private final AtomicLong secuencia = new AtomicLong();
    public ServicioPedidos(ApplicationEventPublisher publicador) { this.publicador = publicador; }
    public Pedido crear(String cliente, String producto, int cantidad, BigDecimal precioUnitario) {
        Pedido pedido = new Pedido(secuencia.incrementAndGet(), cliente, producto, cantidad,
                precioUnitario.multiply(BigDecimal.valueOf(cantidad)));
        pedidos.put(pedido.id(), pedido);
        publicador.publishEvent(new PedidoCreadoEvent(pedido.id(), cliente, pedido.total(), Instant.now()));
        return pedido;
    }
    public Optional<Pedido> buscar(long id) { return Optional.ofNullable(pedidos.get(id)); }
}
