package com.taberna.golem.componentes;

import com.taberna.golem.bus.EventBus;
import com.taberna.golem.eventos.PedidoRealizadoEvent;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/**
 * Componente publicador que representa el sistema de recepción de pedidos.
 *
 * <p>Su única responsabilidad es crear un {@link PedidoRealizadoEvent} y
 * publicarlo en el bus. No sabe quién recibirá el evento.</p>
 */
public class SistemaDePedidos {

    private final EventBus bus;

    public SistemaDePedidos(EventBus bus) {
        this.bus = bus;
    }

    /**
     * Registra un nuevo pedido para la mesa indicada con los ítems proporcionados
     * y publica el evento correspondiente en el EventBus.
     *
     * @param mesaId Identificador de la mesa.
     * @param items  Ítems del pedido (bebidas, comida, etc.).
     * @return El identificador único asignado al pedido.
     */
    public String realizarPedido(String mesaId, String... items) {
        String pedidoId = "pedido-" + UUID.randomUUID().toString().substring(0, 8);
        List<String> listaItems = Arrays.asList(items);

        System.out.printf("%n╔══════════════════════════════════════════════════╗%n");
        System.out.printf("║  [SISTEMA DE PEDIDOS] Nuevo pedido recibido      ║%n");
        System.out.printf("║  Mesa: %-10s  ID: %-22s║%n", mesaId, pedidoId);
        System.out.printf("║  Ítems: %-41s║%n", listaItems);
        System.out.printf("╚══════════════════════════════════════════════════╝%n");

        PedidoRealizadoEvent evento = new PedidoRealizadoEvent(mesaId, pedidoId, listaItems);
        bus.publicar(evento);

        return pedidoId;
    }
}
