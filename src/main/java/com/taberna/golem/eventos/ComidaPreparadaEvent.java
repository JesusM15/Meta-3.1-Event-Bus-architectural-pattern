package com.taberna.golem.eventos;

import com.taberna.golem.bus.Evento;

import java.time.Instant;

/**
 * Evento publicado por la Cocina cuando un plato ha sido preparado.
 * Inmutable por diseño.
 */
public final class ComidaPreparadaEvent implements Evento {

    public static final String TIPO = "COMIDA_PREPARADA";

    private final String pedidoId;
    private final String plato;
    private final Instant timestamp;

    public ComidaPreparadaEvent(String pedidoId, String plato) {
        this.pedidoId  = pedidoId;
        this.plato     = plato;
        this.timestamp = Instant.now();
    }

    @Override
    public String getTipoEvento() { return TIPO; }

    @Override
    public Instant getTimestamp() { return timestamp; }

    public String getPedidoId() { return pedidoId; }
    public String getPlato()    { return plato; }

    @Override
    public String toString() {
        return String.format("ComidaPreparadaEvent{pedidoId='%s', plato='%s'}", pedidoId, plato);
    }
}
