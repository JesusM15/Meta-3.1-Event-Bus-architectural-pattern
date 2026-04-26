package com.taberna.golem.componentes;

import com.taberna.golem.bus.EventBus;
import com.taberna.golem.bus.Suscriptor;
import com.taberna.golem.eventos.BandaTocandoEvent;

/**
 * Componente suscriptor que representa el sistema de sonido de la taberna.
 *
 * <p>Escucha {@link BandaTocandoEvent} y ajusta el ecualizador para la canción
 * que está tocando la banda. No tiene referencias a ningún otro componente.</p>
 */
public class SistemaDeSonido implements Suscriptor<BandaTocandoEvent> {

    public SistemaDeSonido(EventBus bus) {
        bus.suscribir(BandaTocandoEvent.TIPO, this);
    }

    @Override
    public void manejarEvento(BandaTocandoEvent evento) {
        System.out.printf("  [SISTEMA DE SONIDO] Ajustando ecualizador para: \"%s\" (%s)%n",
                evento.getNombreCancion(), evento.getNombreBanda());
    }
}
