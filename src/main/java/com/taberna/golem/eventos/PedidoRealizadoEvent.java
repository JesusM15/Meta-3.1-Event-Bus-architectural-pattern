package com.taberna.golem.eventos;

import com.taberna.golem.bus.Evento;

import java.time.Instant;
import java.util.Collections;
import java.util.List;

/**
 * Evento publicado por el SistemaDePedidos cuando un cliente realiza un pedido.
 *
 * <p>Es inmutable: todos sus campos son finales y la lista de ítems está
 * envuelta en un wrapper no modificable.</p>
 */
public final class PedidoRealizadoEvent implements Evento {

    /** Identificador único de tipo de evento. */
    public static final String TIPO = "PEDIDO_REALIZADO";

    private final String mesaId;
    private final String pedidoId;
    private final List<String> items;
    private final Instant timestamp;

    public PedidoRealizadoEvent(String mesaId, String pedidoId, List<String> items) {
        this.mesaId    = mesaId;
        this.pedidoId  = pedidoId;
        this.items     = Collections.unmodifiableList(List.copyOf(items));
        this.timestamp = Instant.now();
    }

    @Override
    public String getTipoEvento() { return TIPO; }

    @Override
    public Instant getTimestamp() { return timestamp; }

    public String getMesaId()     { return mesaId; }
    public String getPedidoId()   { return pedidoId; }
    public List<String> getItems(){ return items; }

    @Override
    public String toString() {
        return String.format("PedidoRealizadoEvent{mesaId='%s', pedidoId='%s', items=%s}",
                mesaId, pedidoId, items);
    }
}
