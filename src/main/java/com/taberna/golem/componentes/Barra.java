package com.taberna.golem.componentes;

import com.taberna.golem.bus.EventBus;
import com.taberna.golem.bus.Suscriptor;
import com.taberna.golem.eventos.BebidaServidaEvent;
import com.taberna.golem.eventos.PedidoRealizadoEvent;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Componente que actúa como suscriptor y publicador.
 *
 * <ul>
 *   <li>Suscriptor: escucha {@link PedidoRealizadoEvent} y filtra las bebidas.</li>
 *   <li>Publicador: tras preparar cada bebida (2 segundos simulados),
 *       publica un {@link BebidaServidaEvent}.</li>
 * </ul>
 *
 * <p>No tiene ninguna referencia directa a otros componentes; solo conoce al EventBus.</p>
 */
public class Barra implements Suscriptor<PedidoRealizadoEvent> {

    /** Palabras clave que identifican bebidas en la lista de ítems. */
    private static final List<String> KEYWORDS_BEBIDAS = List.of(
            "cerveza", "agua", "vino", "refresco", "jugo", "cocktail",
            "whisky", "ron", "vodka", "tequila", "champagne", "sidra"
    );

    private final EventBus bus;
    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor(r -> {
                Thread t = new Thread(r, "barra-scheduler");
                t.setDaemon(true);
                return t;
            });

    public Barra(EventBus bus) {
        this.bus = bus;
        // La Barra se auto-suscribe al crear la instancia
        bus.suscribir(PedidoRealizadoEvent.TIPO, this);
    }

    @Override
    public void manejarEvento(PedidoRealizadoEvent evento) {
        List<String> bebidas = filtrarBebidas(evento.getItems());

        if (bebidas.isEmpty()) {
            System.out.printf("  [BARRA] Pedido '%s': sin bebidas para preparar.%n",
                    evento.getPedidoId());
            return;
        }

        System.out.printf("  [BARRA] Pedido '%s': preparando %d bebida(s): %s%n",
                evento.getPedidoId(), bebidas.size(), bebidas);

        for (String bebida : bebidas) {
            final String mesaId = evento.getMesaId();
            // Simula 2 segundos de preparación
            scheduler.schedule(() -> {
                System.out.printf("  [BARRA] ¡Bebida lista! Sirviendo '%s' en mesa '%s'.%n",
                        bebida, mesaId);
                bus.publicar(new BebidaServidaEvent(mesaId, bebida));
            }, 2, TimeUnit.SECONDS);
        }
    }

    /** Filtra los ítems del pedido y retorna solo los que sean bebidas. */
    private List<String> filtrarBebidas(List<String> items) {
        return items.stream()
                .filter(item -> KEYWORDS_BEBIDAS.stream()
                        .anyMatch(kw -> item.toLowerCase().contains(kw)))
                .toList();
    }
}
