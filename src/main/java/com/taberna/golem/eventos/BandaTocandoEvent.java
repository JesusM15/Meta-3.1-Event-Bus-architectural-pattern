package com.taberna.golem.eventos;

import com.taberna.golem.bus.Evento;

import java.time.Instant;

/**
 * Evento publicado por la Banda cada vez que comienza a tocar una canción.
 *
 * <p>Contiene el nombre de la banda, la canción y la duración en segundos.
 * Inmutable por diseño.</p>
 */
public final class BandaTocandoEvent implements Evento {

    public static final String TIPO = "BANDA_TOCANDO";

    private final String nombreBanda;
    private final String nombreCancion;
    private final int    duracionSegundos;
    private final Instant timestamp;

    public BandaTocandoEvent(String nombreBanda, String nombreCancion, int duracionSegundos) {
        this.nombreBanda      = nombreBanda;
        this.nombreCancion    = nombreCancion;
        this.duracionSegundos = duracionSegundos;
        this.timestamp        = Instant.now();
    }

    @Override
    public String getTipoEvento() { return TIPO; }

    @Override
    public Instant getTimestamp() { return timestamp; }

    public String getNombreBanda()     { return nombreBanda; }
    public String getNombreCancion()   { return nombreCancion; }
    public int    getDuracionSegundos(){ return duracionSegundos; }

    @Override
    public String toString() {
        return String.format("BandaTocandoEvent{banda='%s', cancion='%s', duracion=%ds}",
                nombreBanda, nombreCancion, duracionSegundos);
    }
}
