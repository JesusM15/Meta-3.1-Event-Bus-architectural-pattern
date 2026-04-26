package com.taberna.golem.componentes;

import com.taberna.golem.bus.EventBus;
import com.taberna.golem.bus.Suscriptor;
import com.taberna.golem.eventos.BandaTocandoEvent;
import com.taberna.golem.eventos.BebidaServidaEvent;
import com.taberna.golem.eventos.ComidaPreparadaEvent;
import com.taberna.golem.eventos.PedidoRealizadoEvent;

/**
 * Componente suscriptor que representa el panel de LEDs de la taberna.
 *
 * <p>Se suscribe a múltiples tipos de eventos para mostrar notificaciones
 * coloridas en consola. Demuestra que un suscriptor puede registrarse a
 * tantos tipos de eventos como necesite, sin alterar a ningún publicador.</p>
 */
public class PanelLED {

    // Colores ANSI para la consola
    private static final String RESET  = "\u001B[0m";
    private static final String AMARILLO = "\u001B[33m";
    private static final String CYAN     = "\u001B[36m";
    private static final String VERDE    = "\u001B[32m";
    private static final String MAGENTA  = "\u001B[35m";
    private static final String AZUL     = "\u001B[34m";

    public PanelLED(EventBus bus) {
        // Suscripción a todos los tipos de eventos de interés
        bus.suscribir(PedidoRealizadoEvent.TIPO,
                (Suscriptor<PedidoRealizadoEvent>) this::onPedidoRealizado);

        bus.suscribir(BebidaServidaEvent.TIPO,
                (Suscriptor<BebidaServidaEvent>) this::onBebidaServida);

        bus.suscribir(ComidaPreparadaEvent.TIPO,
                (Suscriptor<ComidaPreparadaEvent>) this::onComidaPreparada);

        bus.suscribir(BandaTocandoEvent.TIPO,
                (Suscriptor<BandaTocandoEvent>) this::onBandaTocando);
    }

    private void onPedidoRealizado(PedidoRealizadoEvent evento) {
        System.out.printf(AMARILLO + "  ★ [PANEL LED] Nuevo pedido en Mesa %s → %s" + RESET + "%n",
                evento.getMesaId(), evento.getItems());
    }

    private void onBebidaServida(BebidaServidaEvent evento) {
        System.out.printf(CYAN + "  ★ [PANEL LED] ¡Nueva bebida servida en la Mesa %s! 🍺 (%s)" + RESET + "%n",
                evento.getMesaId(), evento.getBebida());
    }

    private void onComidaPreparada(ComidaPreparadaEvent evento) {
        System.out.printf(VERDE + "  ★ [PANEL LED] ¡Plato listo para el pedido %s! 🍽 (%s)" + RESET + "%n",
                evento.getPedidoId(), evento.getPlato());
    }

    private void onBandaTocando(BandaTocandoEvent evento) {
        System.out.printf(MAGENTA + "  ★ [PANEL LED] 🎸 Ahora suena: \"%s\" de %s (%ds)" + RESET + "%n",
                evento.getNombreCancion(), evento.getNombreBanda(), evento.getDuracionSegundos());
    }
}
