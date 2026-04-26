package com.taberna.golem.bus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Implementación del Event Bus central del sistema.
 *
 * <p>El EventBus actúa como intermediario entre publicadores y suscriptores,
 * garantizando que ningún componente necesite conocer la existencia de otro.
 * Es thread-safe gracias a las colecciones concurrentes.</p>
 *
 * <p>Internamente mantiene un mapa de {@code tipoEvento -> [lista de suscriptores]}.
 * Cuando se publica un evento, el bus recupera la lista correspondiente al tipo
 * y notifica a cada suscriptor registrado.</p>
 */
public class EventBus {

    // Mapa concurrente: tipo de evento -> lista de suscriptores
    private final Map<String, CopyOnWriteArrayList<Suscriptor<? extends Evento>>> suscriptores =
            new ConcurrentHashMap<>();

    // ───────────────────────────────────────────────────────────────────────────
    // Métodos públicos de la API del EventBus
    // ───────────────────────────────────────────────────────────────────────────

    /**
     * Registra un suscriptor para que reciba notificaciones de un tipo de evento específico.
     *
     * @param tipoEvento Identificador único del tipo de evento (ej: "PEDIDO_REALIZADO").
     * @param suscriptor El suscriptor que será notificado cuando se publique el evento.
     * @param <T>        Tipo del evento.
     */
    public <T extends Evento> void suscribir(String tipoEvento, Suscriptor<T> suscriptor) {
        suscriptores
                .computeIfAbsent(tipoEvento, k -> new CopyOnWriteArrayList<>())
                .add(suscriptor);

        System.out.printf("[EventBus] Suscriptor registrado para tipo: '%s'%n", tipoEvento);
    }

    /**
     * Elimina el registro de un suscriptor para un tipo de evento específico.
     *
     * @param tipoEvento Identificador único del tipo de evento.
     * @param suscriptor El suscriptor a eliminar.
     * @param <T>        Tipo del evento.
     */
    public <T extends Evento> void desuscribir(String tipoEvento, Suscriptor<T> suscriptor) {
        List<Suscriptor<? extends Evento>> lista = suscriptores.get(tipoEvento);
        if (lista != null) {
            lista.remove(suscriptor);
            System.out.printf("[EventBus] Suscriptor eliminado del tipo: '%s'%n", tipoEvento);
        }
    }

    /**
     * Publica un evento en el bus. Todos los suscriptores registrados para el
     * tipo de este evento serán notificados de forma síncrona y en orden de registro.
     *
     * @param evento El evento a publicar. No puede ser null.
     * @param <T>    Tipo concreto del evento.
     */
    @SuppressWarnings("unchecked")
    public <T extends Evento> void publicar(T evento) {
        if (evento == null) {
            throw new IllegalArgumentException("El evento no puede ser null.");
        }

        String tipo = evento.getTipoEvento();
        System.out.printf("%n[EventBus] ─── Publicando evento '%s' ───%n", tipo);

        List<Suscriptor<? extends Evento>> lista =
                suscriptores.getOrDefault(tipo, new CopyOnWriteArrayList<>());

        if (lista.isEmpty()) {
            System.out.printf("[EventBus] No hay suscriptores para el evento '%s'.%n", tipo);
            return;
        }

        for (Suscriptor<? extends Evento> suscriptor : lista) {
            // El cast es seguro porque suscribir() garantiza la correspondencia de tipos
            ((Suscriptor<T>) suscriptor).manejarEvento(evento);
        }

        System.out.printf("[EventBus] Evento '%s' entregado a %d suscriptor(es).%n",
                tipo, lista.size());
    }

    /**
     * Retorna una vista no-modificable de los tipos de eventos registrados actualmente.
     * Útil para depuración e introspección.
     */
    public List<String> getTiposRegistrados() {
        return Collections.unmodifiableList(new ArrayList<>(suscriptores.keySet()));
    }

    /**
     * Retorna cuántos suscriptores hay para un tipo de evento dado.
     */
    public int contarSuscriptores(String tipoEvento) {
        List<Suscriptor<? extends Evento>> lista = suscriptores.get(tipoEvento);
        return lista == null ? 0 : lista.size();
    }
}
