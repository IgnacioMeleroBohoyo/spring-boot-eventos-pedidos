package es.ignacio.eventos;
import java.math.BigDecimal;
import java.time.Instant;
/** Evento de dominio: algo que ya ha pasado y a otros les puede interesar. */
public record PedidoCreadoEvent(long pedidoId, String cliente, BigDecimal total, Instant creadoEn) {}
