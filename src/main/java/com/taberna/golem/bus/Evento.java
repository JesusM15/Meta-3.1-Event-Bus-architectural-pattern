package com.taberna.golem.bus;

import java.time.Instant;

/**
 * Interfaz base para todos los eventos del sistema.
 * Cada evento es inmutable y contiene un timestamp de creación.
 */
public interface Evento {

    /**
     * Retorna el tipo único del evento, usado por el EventBus para enrutar
     * notificaciones al conjunto correcto de suscriptores.
     */
    String getTipoEvento();

    /**
     * Retorna el instante en que fue creado el evento.
     */
    Instant getTimestamp();
}
