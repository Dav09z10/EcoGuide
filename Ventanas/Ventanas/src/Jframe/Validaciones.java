/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Jframe;
import javax.swing.JOptionPane;

/**
 *
 * @author estudiante104
 */
// Clase Validaciones que contiene métodos estáticos para validar diferentes tipos de datos.
public class Validaciones {

    // Método para validar que una cadena contenga solo letras (sin números o caracteres especiales)
    public static String Cadena(String dato, String campo) {
        // Variable para almacenar el texto validado
        String texto = "";

        try {
            // Verifica si el dato ingresado está vacío
            if (dato.isEmpty()) {
                // Muestra un mensaje de error si el campo está vacío
                JOptionPane.showMessageDialog(null, "El campo " + campo + " no puede "
                        + "estar vacio, por favor revisar la informacion");
                texto = "-1";  // Retorna "-1" para indicar que la validación falló
            }
            // Verifica si el dato contiene solo letras
            else if (!dato.matches("[a-zA-Z]+")) {
                // Muestra un mensaje de error si el dato contiene caracteres no permitidos
                JOptionPane.showMessageDialog(null, "El campo " + campo + " debe contener solo letras");
                texto = "-1";  // Retorna "-1" para indicar que la validación falló
            } else {
                // Si pasa las validaciones, asigna el valor de dato a la variable texto
                texto = dato;
            }
        } catch (Exception e) {
            // Si ocurre alguna excepción inesperada, se imprime el error en consola
            e.printStackTrace();
        }
        // Retorna el texto validado (o "-1" si no fue válido)
        return texto;
    }

    // Método para validar una identificación 
    public static long Identificacion(String dato, String campo) {
        // Variable para almacenar el número validado
        long numero = -1;
        try {
            // Verifica si el dato está vacío
            if (dato.isEmpty()) {
                // Muestra un mensaje de error si el campo está vacío
                JOptionPane.showMessageDialog(null, "El campo " + campo + " no puede estar vacio, por favor revisar la informacion");
                numero = -1;  // Retorna -1 para indicar que la validación falló
            } else {          
                numero = Long.parseLong(dato);
            }
        } catch (NumberFormatException e) {
            // Si el dato no es un número válido, muestra un mensaje de error
            JOptionPane.showMessageDialog(null, "El valor para el campo " + campo + " debe ser numérico");
        }
        // Retorna el número validado (o -1 si no fue válido)
        return numero;
    }
     // Método para validar que el dato sea un número entero con un límite de 2 dígitos
    public static int Entero(String dato, String campo) {
        int numero = -1;
        try {
            // Verifica si el dato está vacío
            if (dato.isEmpty()) {
                // Muestra un mensaje de error si el campo está vacío
                JOptionPane.showMessageDialog(null, "El campo " + campo + " no puede estar vacío, por favor revisar la información");
                numero = -1;  // Retorna -1 para indicar que la validación falló
            } else if (dato.length() > 2) {  // Verifica si el dato tiene más de 2 caracteres
                // Muestra un mensaje de error si el número tiene más de 2 dígitos
                JOptionPane.showMessageDialog(null, "El campo " + campo + " debe contener un número de máximo 2 dígitos");
            } else {             
                numero = Integer.parseInt(dato);
            }
        } catch (NumberFormatException e) {
            // Muestra un mensaje de error si el dato no es numérico
            JOptionPane.showMessageDialog(null, "El valor para el campo " + campo + " debe ser numérico");
        }
        // Retorna el número entero validado (o -1 si no fue válido)
        return numero;
    }
    
    // Método para validar un número de teléfono con exactamente 10 dígitos
    public static long Telefono(String dato, String campo) {
        // Variable para almacenar el número telefónico validado
        long numero = -1;
        try {
            // Verifica si el dato está vacío
            if (dato.isEmpty()) {
                // Muestra un mensaje de error si el campo está vacío
                JOptionPane.showMessageDialog(null, "El campo " + campo + " no puede estar vacio, por favor revisar la informacion");
            } else if (!dato.matches("\\d{10}")) { // Verifica que el dato contenga exactamente 10 dígitos
                // Muestra un mensaje de error si el número no tiene exactamente 10 dígitos
                JOptionPane.showMessageDialog(null, "El campo " + campo + " debe contener exactamente 10 dígitos numéricos");
            } else {            
                numero = Long.parseLong(dato);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El valor para el campo " + campo + " debe ser numérico");
        }
        // Retorna el número telefónico validado (o -1 si no fue válido)
        return numero;        
    }
    
    public static String Correo(String dato, String campo) {
        String correoValido = "";
        try {
            // Verifica si el dato está vacío
            if (dato.isEmpty()) {
                // Muestra un mensaje de error si el campo está vacío
                JOptionPane.showMessageDialog(null, "El campo " + campo + " no puede estar vacío");
                correoValido = "-1";  // Retorna "-1" para indicar que la validación falló
            }
            // Verifica que el correo tenga un formato válido (simple regex)
            else if (!dato.matches("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$")) {
                // Muestra un mensaje de error si el correo no tiene un formato válido
                JOptionPane.showMessageDialog(null, "El campo " + campo + " debe ser un correo electrónico válido");
                correoValido = "-1";  // Retorna "-1" para indicar que la validación falló
            } else {
                // Si el correo tiene un formato válido, lo asigna a la variable correoValido
                correoValido = dato;
            }
        } catch (Exception e) {
            // Si ocurre alguna excepción, se imprime el error
            e.printStackTrace();
        }
        // Retorna el correo válido o "-1" si no es válido
        return correoValido;
    }
    
}   
