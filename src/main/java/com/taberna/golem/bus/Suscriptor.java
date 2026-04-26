package com.taberna.golem.bus;

/**
 * Interfaz funcional que representa a cualquier suscriptor del EventBus.
 * Cualquier componente que implemente esta interfaz puede recibir eventos.
 *
 * @param <T> Tipo específico del evento que maneja este suscriptor.
 */
@FunctionalInterface
public interface Suscriptor<T extends Evento> {

    /**
     * Método invocado por el EventBus cuando se publica un evento
     * del tipo al que este suscriptor está registrado.
     *
     * @param evento El evento publicado.
     */
    void manejarEvento(T evento);
}
