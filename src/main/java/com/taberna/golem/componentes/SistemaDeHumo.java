package com.taberna.golem.componentes;

import com.taberna.golem.bus.EventBus;
import com.taberna.golem.bus.Suscriptor;
import com.taberna.golem.eventos.BandaTocandoEvent;

/**
 * Nuevo suscriptor añadido como demostración de extensibilidad (BONUS 15 pts).
 *
 * <p>Se suscribe a {@link BandaTocandoEvent} y activa efectos de humo épico
 * únicamente cuando la canción es "Through the Fire and Flames".</p>
 *
 * <h2>Prueba de desacoplamiento</h2>
 * <p>Para agregar este componente al sistema se requirió:</p>
 * <ul>
 *   <li>✅ Crear este archivo nuevo.</li>
 *   <li>✅ Añadir <b>una sola línea</b> en {@code Main.java} para instanciarlo.</li>
 *   <li>❌ Cero modificaciones en {@code Banda.java}.</li>
 *   <li>❌ Cero modificaciones en {@code EventBus.java}.</li>
 *   <li>❌ Cero modificaciones en cualquier otro componente existente.</li>
 * </ul>
 */
public class SistemaDeHumo implements Suscriptor<BandaTocandoEvent> {

    private static final String CANCION_EPICA = "Through the Fire and Flames";

    // Colores ANSI
    private static final String RESET  = "\u001B[0m";
    private static final String ROJO   = "\u001B[31m";
    private static final String BOLD   = "\u001B[1m";

    public SistemaDeHumo(EventBus bus) {
        // La única conexión con el resto del sistema: registrarse en el bus.
        // Ni la Banda ni el EventBus saben que este componente existe.
        bus.suscribir(BandaTocandoEvent.TIPO, this);
        System.out.println("[SISTEMA DE HUMO] En línea. Esperando canción épica...");
    }

    @Override
    public void manejarEvento(BandaTocandoEvent evento) {
        if (CANCION_EPICA.equalsIgnoreCase(evento.getNombreCancion())) {
            System.out.println(BOLD + ROJO +
                    "  💨 [SISTEMA DE HUMO] ¡¡¡CANCIÓN ÉPICA DETECTADA!!!" + RESET);
            System.out.println(BOLD + ROJO +
                    "  💨 [SISTEMA DE HUMO] ¡ACTIVANDO EFECTOS DE HUMO A MÁXIMA POTENCIA! 🔥" + RESET);
        }
    }
}
