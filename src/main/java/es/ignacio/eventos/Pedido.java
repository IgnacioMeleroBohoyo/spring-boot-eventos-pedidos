package es.ignacio.eventos;
import java.math.BigDecimal;
public record Pedido(long id, String cliente, String producto, int cantidad, BigDecimal total) {}
