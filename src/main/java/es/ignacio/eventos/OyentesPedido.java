package es.ignacio.eventos;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/** Dos listeners independientes reaccionan al mismo evento. */
@Component
public class OyentesPedido {
    private final List<String> notificaciones = new CopyOnWriteArrayList<>();
    private final List<String> movimientosStock = new CopyOnWriteArrayList<>();
    @EventListener
    public void avisarAlCliente(PedidoCreadoEvent evento) {
        notificaciones.add("Pedido " + evento.pedidoId() + " confirmado para " + evento.cliente() + " (" + evento.total() + " €)");
    }
    @EventListener
    public void reservarStock(PedidoCreadoEvent evento) {
        movimientosStock.add("Stock reservado para el pedido " + evento.pedidoId());
    }
    public List<String> notificaciones() { return List.copyOf(notificaciones); }
    public List<String> movimientosStock() { return List.copyOf(movimientosStock); }
}
