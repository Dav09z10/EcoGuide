/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jframe;

import java.util.ArrayList;
import java.util.List;

/**
 * Sujeto del sistema de notificaciones.
 * Mantiene la lista de observadores y los notifica ante nuevos eventos.
 */
public class NotificacionSujeto {

    private final List<ObservadorNotificacion> observadores = new ArrayList<>();

    public void suscribir(ObservadorNotificacion observador) {
        if (observador == null) return;
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void desuscribir(ObservadorNotificacion observador) {
        observadores.remove(observador);
    }

    /**
     * Publica una nueva noticia y notifica a todos los observadores suscritos.
     */
    public void publicarNoticia(String titulo, String url) {
        for (ObservadorNotificacion obs : observadores) {
            obs.actualizarNoticia(titulo, url);
        }
    }

    public int totalObservadores() {
        return observadores.size();
    }
}