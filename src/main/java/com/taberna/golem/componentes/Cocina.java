package com.taberna.golem.componentes;

import com.taberna.golem.bus.EventBus;
import com.taberna.golem.bus.Suscriptor;
import com.taberna.golem.eventos.ComidaPreparadaEvent;
import com.taberna.golem.eventos.PedidoRealizadoEvent;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Componente que actúa como suscriptor y publicador.
 *
 * <ul>
 *   <li>Suscriptor: escucha {@link PedidoRealizadoEvent} y filtra los platos de comida.</li>
 *   <li>Publicador: tras preparar cada plato (5 segundos simulados),
 *       publica un {@link ComidaPreparadaEvent}.</li>
 * </ul>
 *
 * <p>No tiene ninguna referencia directa a otros componentes; solo conoce al EventBus.</p>
 */
public class Cocina implements Suscriptor<PedidoRealizadoEvent> {

    /** Palabras clave que identifican comida en la lista de ítems. */
    private static final List<String> KEYWORDS_COMIDA = List.of(
            "hamburguesa", "pizza", "sandwich", "ensalada", "pasta",
            "taco", "burrito", "alitas", "nachos", "sopa", "arroz",
            "pollo", "carne", "vegano", "postre", "helado"
    );

    private final EventBus bus;
    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor(r -> {
                Thread t = new Thread(r, "cocina-scheduler");
                t.setDaemon(true);
                return t;
            });

    public Cocina(EventBus bus) {
        this.bus = bus;
        bus.suscribir(PedidoRealizadoEvent.TIPO, this);
    }

    @Override
    public void manejarEvento(PedidoRealizadoEvent evento) {
        List<String> platos = filtrarComida(evento.getItems());

        if (platos.isEmpty()) {
            System.out.printf("  [COCINA] Pedido '%s': sin platos que preparar.%n",
                    evento.getPedidoId());
            return;
        }

        System.out.printf("  [COCINA] Pedido '%s': cocinando %d plato(s): %s%n",
                evento.getPedidoId(), platos.size(), platos);

        for (String plato : platos) {
            final String pedidoId = evento.getPedidoId();
            // Simula 5 segundos de preparación
            scheduler.schedule(() -> {
                System.out.printf("  [COCINA] ¡Plato listo! '%s' para el pedido '%s'.%n",
                        plato, pedidoId);
                bus.publicar(new ComidaPreparadaEvent(pedidoId, plato));
            }, 5, TimeUnit.SECONDS);
        }
    }

    /** Filtra los ítems del pedido y retorna solo los que sean comida. */
    private List<String> filtrarComida(List<String> items) {
        return items.stream()
                .filter(item -> KEYWORDS_COMIDA.stream()
                        .anyMatch(kw -> item.toLowerCase().contains(kw)))
                .toList();
    }
}
