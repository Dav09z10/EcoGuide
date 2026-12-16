/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jframe;
import java.util.Date;

/**
 *
 * @author BF
 */
 //Clase con variables estaticas que se encargan de mantener los valores de cada campo durante todas las ventanas
public class Datos {   
    
    private static String nombre;
    private static String apellidos;
    private static long identificacion;
    private static Date fechaSeleccionada;
    private static String genero;
    private static int edad;
    private static String ubicacion;
    private static long telefono;
    private static String correo;
    private static String nombreUsuario;
    private static String contraseña;
                      
       public Datos(String nombre, String apellidos, long identificacion, Date fechaSeleccionada, int edad, String genero, 
               String ubicacion,long telefono, String correo,String nombreUsuario,  String contraseña) {

            Datos.nombreUsuario = nombreUsuario;       
            Datos.contraseña = contraseña;
            Datos.nombre = nombre;
            Datos.apellidos = apellidos;
            Datos.identificacion = identificacion;
            Datos.fechaSeleccionada = fechaSeleccionada;
            Datos.edad= edad;
            Datos.genero = genero;
            Datos.telefono = telefono;
            Datos.correo = correo;
            Datos.ubicacion = ubicacion;      
       }

    public static String getNombre() {
        return nombre;
    }

    public static void setNombre(String nombre) {
        Datos.nombre = nombre;
    }

    public static String getApellidos() {
        return apellidos;
    }

    public static void setApellidos(String apellidos) {
        Datos.apellidos = apellidos;
    }

    public static long getIdentificacion() {
        return identificacion;
    }

    public static void setIdentificacion(long identificacion) {
        Datos.identificacion = identificacion;
    }

    public static Date getFechaSeleccionada() {
        return fechaSeleccionada;
    }

    public static void setFechaSeleccionada(Date fechaSeleccionada) {
        Datos.fechaSeleccionada = fechaSeleccionada;
    }

    public static String getGenero() {
        return genero;
    }

    public static void setGenero(String genero) {
        Datos.genero = genero;
    }

    public static int getEdad() {
        return edad;
    }

    public static void setEdad(int edad) {
        Datos.edad = edad;
    }

    public static String getUbicacion() {
        return ubicacion;
    }

    public static void setUbicacion(String ubicacion) {
        Datos.ubicacion = ubicacion;
    }

    public static long getTelefono() {
        return telefono;
    }

    public static void setTelefono(long telefono) {
        Datos.telefono = telefono;
    }

    public static String getCorreo() {
        return correo;
    }

    public static void setCorreo(String correo) {
        Datos.correo = correo;
    }

    public static String getNombreUsuario() {
        return nombreUsuario;
    }

    public static void setNombreUsuario(String nombreUsuario) {
        Datos.nombreUsuario = nombreUsuario;
    }

    public static String getContraseña() {
        return contraseña;
    }

    public static void setContraseña(String contraseña) {
        Datos.contraseña = contraseña;
    }

}