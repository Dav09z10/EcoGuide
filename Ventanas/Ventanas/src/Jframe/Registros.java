/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jframe;

/**
 *
 * @author BF
 */
   //Clase encargada de ser la lista para almacenar los datos actuales que se le llenaran en la ventan registro
public class Registros {
    private String nombre;
    private String apellido;
    private  long id;
    private  String genero;
    private int edad;
    private long telefono;
    private String nombreUsuario;
    private  String contraseña;
    private  String correo;

    public Registros(String nombre, String apellido, long id, String genero, int edad, long telefono, String nombreUsuario, String contraseña, String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
        this.genero = genero;
        this.edad = edad;
        this.telefono = telefono;
        this.nombreUsuario = nombreUsuario;
        this.contraseña = contraseña;
        this.correo= correo;
    }
  
    public Registros(int id) {
        this.id = id;
    }

    public Registros(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public long getTelefono() {
        return telefono;
    }

    public void setTelefono(long telefono) {
        this.telefono = telefono;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    @Override
    public String toString() {
        return "Registros{" + "nombre=" + nombre + ", apellido=" + apellido + ", id=" + id + ", genero=" + genero + ", edad=" + edad + ", telefono=" + telefono + ", nombreUsuario=" 
                + nombreUsuario + ", contrase\u00f1a=" + contraseña + ", correo=" + correo + '}';
    }
    
}

    
