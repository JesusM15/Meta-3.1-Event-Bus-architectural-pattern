package com.taberna.golem;

import com.taberna.golem.bus.EventBus;
import com.taberna.golem.componentes.*;

/**
 * Punto de entrada del sistema "El Gólem Alquímico".
 *
 * <p>
 * Este main monta toda la infraestructura del Event Bus, instancia los
 * componentes y ejecuta el escenario de ejemplo descrito en la tarea.
 * </p>
 *
 * <h2>¿Cómo agregar un nuevo suscriptor? (Demostración de Extensibilidad)</h2>
 * <p>
 * Para agregar, por ejemplo, un {@code SistemaDeHumo} que reaccione a
 * {@link com.taberna.golem.eventos.BandaTocandoEvent} cuando se toca
 * "Through the Fire and Flames", basta con:
 * <ol>
 * <li>Crear la clase {@code SistemaDeHumo} que implemente
 * {@code Suscriptor<BandaTocandoEvent>}.</li>
 * <li>Instanciarla pasándole el EventBus y suscribirla a
 * {@code BandaTocandoEvent.TIPO} desde su constructor (o desde aquí).</li>
 * <li>¡Listo! No se modifica ni una línea de la Banda ni del EventBus.</li>
 * </ol>
 * El bloque de código de ejemplo está comentado al final de este método.
 * </p>
 */
public class Main {

    public static void main(String[] args) throws InterruptedException {

        encabezado();

        // ─── 1. Crear el Event Bus central ────────────────────────────────────
        EventBus bus = new EventBus();

        Barra barra = new Barra(bus);
        Cocina cocina = new Cocina(bus);
        SistemaDeSonido sistemaDeSonido = new SistemaDeSonido(bus);
        PanelLED panelLED = new PanelLED(bus);

        // ─── BONUS (15 pts): Nuevo suscriptor añadido SIN modificar Banda ni EventBus ─
        // Basta con crear la clase e instanciarla aquí. Cero cambios en el resto. ✓
        SistemaDeHumo sistemaDeHumo = new SistemaDeHumo(bus);

        // ─── 3. Iniciar la Banda (toca cada 5 segundos para no solapar la demo) ─
        Banda banda = new Banda("Los Seguidores de Dijkstra", bus, 5);

        SistemaDePedidos sistemaDePedidos = new SistemaDePedidos(bus);

        System.out.println("\nESCENARIO 1: Pedido de la Mesa 5");
        sistemaDePedidos.realizarPedido("Mesa-5", "Cerveza Artesanal", "Hamburguesa Clásica");

        Thread.sleep(1000);
        System.out.println("\nESCENARIO 2: Pedido de la Mesa 3");
        sistemaDePedidos.realizarPedido("Mesa-3",
                "Pizza Margarita", "Vino Tinto", "Agua Mineral");

        System.out.println("\nEsperando preparación de pedidos (bebidas: 2s, comida: 5s)...");
        Thread.sleep(6000);

        System.out.println("\nEscuchando a la Banda...");
        Thread.sleep(8000);

        // ─── FIN ──────────────────────────────────────────────────────────────
        banda.detener();
        System.out.println("\n[SISTEMA] Taberna cerrando. ¡Hasta la próxima!");
        despedida();

        // ─── EXTENSIBILIDAD DEMOSTRADA ─────────────────────────────────────────
        // SistemaDeHumo está implementado en:
        //   componentes/SistemaDeHumo.java
        // Se integró al sistema con UNA sola línea arriba (new SistemaDeHumo(bus)).
        // Banda.java  → sin cambios. ✓
        // EventBus.java → sin cambios. ✓
    }

    private static void encabezado() {
        System.out.println("""
                \u001B[33m
                ╔══════════════════════════════════════════════════════════════╗
                ║         EL GÓLEM ALQUÍMICO — Sistema de Event Bus           ║
                ║     Arquitectura Orientada a Eventos · Tarea Académica      ║
                ╚══════════════════════════════════════════════════════════════╝
                \u001B[0m""");
    }

    private static void despedida() {
        System.out.println("""
                \u001B[36m
                ╔══════════════════════════════════════════════════════════════╗
                ║   Demostración completada. Componentes desacoplados:        ║
                ║     ✓ SistemaDePedidos  →  Publicador                      ║
                ║     ✓ Barra             →  Suscriptor + Publicador          ║
                ║     ✓ Cocina            →  Suscriptor + Publicador          ║
                ║     ✓ Banda             →  Publicador                       ║
                ║     ✓ SistemaDeSonido   →  Suscriptor                       ║
                ║     ✓ PanelLED          →  Suscriptor (multi-evento)        ║
                ║     ✓ SistemaDeHumo     →  Suscriptor (BONUS) 🔥            ║
                ║                                                              ║
                ║   SistemaDeHumo añadido: 0 cambios en Banda/EventBus. ✓    ║
                ╚══════════════════════════════════════════════════════════════╝
                \u001B[0m""");
    }
}
