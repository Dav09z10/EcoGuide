/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Jframe;

/**
 *
 * @author ticor
 */
public interface ObservadorNotificacion {
    /**
     * Metodo invocado por el Sujeto cuando se publica una nueva notificacion.
     * @param titulo  titulo de la noticia
     * @param url     enlace a la noticia
     */
    void actualizarNoticia(String titulo, String url);
}