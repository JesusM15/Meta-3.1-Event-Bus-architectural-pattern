package com.taberna.golem.componentes;

import com.taberna.golem.bus.EventBus;
import com.taberna.golem.eventos.BandaTocandoEvent;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Componente publicador que simula una banda musical en vivo.
 *
 * <p>Publica un {@link BandaTocandoEvent} periódicamente (cada {@code intervaloSegundos}
 * segundos). No tiene conocimiento de ningún otro componente del sistema.</p>
 */
public class Banda {

    private final String nombreBanda;
    private final EventBus bus;
    private final List<String[]> repertorio; // [nombreCancion, duracion]
    private final ScheduledExecutorService scheduler;
    private final AtomicInteger indiceCanciones = new AtomicInteger(0);

    /**
     * @param nombreBanda       Nombre artístico de la banda.
     * @param bus               El EventBus donde se publicarán los eventos.
     * @param intervaloSegundos Cada cuántos segundos la banda toca una nueva canción.
     */
    public Banda(String nombreBanda, EventBus bus, int intervaloSegundos) {
        this.nombreBanda = nombreBanda;
        this.bus         = bus;
        this.repertorio  = construirRepertorio();
        this.scheduler   = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "banda-scheduler");
            t.setDaemon(true);
            return t;
        });

        // Toca la primera canción inmediatamente, luego una cada intervaloSegundos
        scheduler.scheduleAtFixedRate(this::tocarSiguienteCancion,
                0, intervaloSegundos, TimeUnit.SECONDS);
    }

    /** Toca la siguiente canción del repertorio en forma cíclica. */
    private void tocarSiguienteCancion() {
        int idx = indiceCanciones.getAndUpdate(i -> (i + 1) % repertorio.size());
        String[] cancion = repertorio.get(idx);

        System.out.printf("%n  ♫ [BANDA: %s] Tocando: \"%s\" (%s segundos)%n",
                nombreBanda, cancion[0], cancion[1]);

        bus.publicar(new BandaTocandoEvent(
                nombreBanda,
                cancion[0],
                Integer.parseInt(cancion[1])
        ));
    }

    /** Detiene la banda (limpieza de recursos). */
    public void detener() {
        scheduler.shutdown();
    }

    /** Repertorio hardcodeado de la banda. */
    private List<String[]> construirRepertorio() {
        return List.of(
                new String[]{"El Algoritmo del Amor",         "210"},
                new String[]{"Puntero a Tu Corazón",          "195"},
                new String[]{"Through the Fire and Flames",   "444"},
                new String[]{"Stack Overflow de Sentimientos","180"},
                new String[]{"Merge Request de la Pasión",    "230"}
        );
    }
}
