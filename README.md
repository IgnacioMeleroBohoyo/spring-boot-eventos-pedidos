# Spring Boot: eventos de dominio al crear pedidos

Proyecto de práctica para dar un paso más en Spring Boot: desacoplar lo que pasa al crear un pedido usando **eventos de dominio** en lugar de llamar a cada servicio desde el controlador.

## Qué practico

- `ServicioPedidos` crea el pedido y publica un `PedidoCreadoEvent` con `ApplicationEventPublisher`. No conoce a nadie más.
- Dos listeners con `@EventListener` reaccionan por separado: uno genera la notificación al cliente y otro reserva stock.
- Añadir mañana un tercer listener (facturación, envío) no obliga a tocar el servicio: esa es la ventaja frente a encadenar llamadas.
- DTO de entrada con validación (`@Valid`, `@NotBlank`, `@Min`, `@Positive`) y respuestas 201/400/404.
- Tests de integración con MockMvc que comprueban que el evento llega a los dos listeners.

Los datos viven en memoria (`ConcurrentHashMap`) a propósito: el foco es el mecanismo de eventos, no la persistencia, que ya practico en otros proyectos con JPA. Los listeners son síncronos; el siguiente paso natural sería `@Async` o `@TransactionalEventListener` cuando haya base de datos.

## Tecnologías

Java 21, Spring Boot 3.3, Spring Web, Bean Validation, JUnit 5 y MockMvc.

## Cómo ejecutarlo

```bash
mvn test
mvn spring-boot:run
```

Ejemplos:

```bash
curl -X POST localhost:8080/api/pedidos -H 'Content-Type: application/json' \
  -d '{"cliente":"Ana","producto":"Teclado","cantidad":2,"precioUnitario":49.99}'
curl localhost:8080/api/notificaciones
curl localhost:8080/api/stock/movimientos
```
