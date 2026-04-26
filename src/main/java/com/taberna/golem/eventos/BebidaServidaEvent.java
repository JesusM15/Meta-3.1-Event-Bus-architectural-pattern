package com.taberna.golem.eventos;

import com.taberna.golem.bus.Evento;

import java.time.Instant;

/**
 * Evento publicado por la Barra cuando una bebida ha sido servida en una mesa.
 * Inmutable por diseño.
 */
public final class BebidaServidaEvent implements Evento {

    public static final String TIPO = "BEBIDA_SERVIDA";

    private final String mesaId;
    private final String bebida;
    private final Instant timestamp;

    public BebidaServidaEvent(String mesaId, String bebida) {
        this.mesaId    = mesaId;
        this.bebida    = bebida;
        this.timestamp = Instant.now();
    }

    @Override
    public String getTipoEvento() { return TIPO; }

    @Override
    public Instant getTimestamp() { return timestamp; }

    public String getMesaId()  { return mesaId; }
    public String getBebida()  { return bebida; }

    @Override
    public String toString() {
        return String.format("BebidaServidaEvent{mesaId='%s', bebida='%s'}", mesaId, bebida);
    }
}
