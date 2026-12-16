/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Jframe;

import java.util.Date;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author ticor
 */
public class DatosTest {  
    @Test
    public void testGetNombre() {
        System.out.println("getNombre");
        Datos datos = new Datos("Brayan", "Messi", 1234567890L, new Date(), 30, "M", 
                                "Cali", 1234567890, "dbrayher@.com", "david09z10", "123A");
        // Valor esperado
        String expResult = "Brayan";
        // Llamar al método a probar
        String result = Datos.getNombre();
        // Comparar el valor esperado con el resultado
        assertEquals(expResult, result);
    }

    // Prueba para el método getApellidos()
    @Test
    public void testGetApellidos() {
        System.out.println("getApellidos");
        Datos datos = new Datos("Brayan", "Messi", 1234567890, new Date("/09/05/2005"), 30, "M", 
                                "Cali", 1234567890, "dbrayher@.com", "david09z10", "123A");
        String expResult = "Messi";
        String result = Datos.getApellidos(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getIdentificacion()
    @Test
    public void testGetIdentificacion() {
        System.out.println("getIdentificacion");
        Datos datos = new Datos("Brayan", "Messio", 1234567890, new Date("/09/05/2005"), 30, "M", 
                                "Cali", 1234567890, "dbrayher@.com", "david09z10", "123A");
        long expResult = 1234567890;
        long result = Datos.getIdentificacion(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getFechaSeleccionada()
    @Test
    public void testGetFechaSeleccionada() {
        System.out.println("getFechaSeleccionada");
        Date fecha = new Date(); 
        Datos datos = new Datos("Brayan", "Messio", 1234567890L,new Date("/09/05/2005"), 30, "M", 
                                "Cali", 1234567890, "dbrayher@.com", "david09z10", "123A");
        Date expResult = new Date("/09/05/2005");
        Date result = Datos.getFechaSeleccionada(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getEdad()
    @Test
    public void testGetEdad() {
        System.out.println("getEdad");
        Datos datos = new Datos("Brayan", "Messio", 1234567890, new Date(), 30, "M", 
                                "Cali", 1234567890, "dbrayher@.com", "david09z10", "123A");
        int expResult = 30;
        int result = Datos.getEdad(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getGenero()
    @Test
    public void testGetGenero() {
        System.out.println("getGenero");
        Datos datos = new Datos("Brayan", "Messio", 1234567890L, new Date(), 30, "M", 
                                "Cali", 1234567890, "dbrayher@.com", "david09z10", "123A");
        String expResult = "M";
        String result = Datos.getGenero(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getUbicacion()
    @Test
    public void testGetUbicacion() {
        System.out.println("getUbicacion");
        Datos datos = new Datos("Brayan", "Messio", 1234567890L, new Date(), 30, "M", 
                                "Cali", 1234567890, "dbrayher@.com", "david09z10", "123A");
        String expResult = "Cali";
        String result = Datos.getUbicacion(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getTelefono()
    @Test
    public void testGetTelefono() {
        System.out.println("getTelefono");
        Datos datos = new Datos("Brayan", "Messio", 1234567890L, new Date(), 30, "M", 
                                "Cali", 1234567890L, "dbrayher@.com", "david09z10", "123A");
        long expResult = 1234567890L;
        long result = Datos.getTelefono(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getCorreo()
    @Test
    public void testGetCorreo() {
        System.out.println("getCorreo");
        Datos datos = new Datos("Brayan", "Messio", 1234567890L, new Date(), 30, "M", 
                                "Cali", 1234567890, "dbrayher@.com", "david09z10", "123A");
        String expResult = "dbrayher@.com";
        String result = Datos.getCorreo(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getNombreUsuario()
    @Test
    public void testGetNombreUsuario() {
        System.out.println("getNombreUsuario");
        Datos datos = new Datos("Brayan", "Messio", 1234567890, new Date(), 30, "M", 
                                "Cali", 1234567890L, "dbrayher@.com", "david09z10", "123A");
        String expResult = "david09z10";
        String result = Datos.getNombreUsuario(); 
        assertEquals(expResult, result);
    }

    // Prueba para el método getContraseña()
    @Test
    public void testGetContraseña() {
        System.out.println("getContraseña");
        Datos datos = new Datos("Brayan", "Messio", 1234567890, new Date(), 30, "M", 
                                "Cali", 1234567890L, "dbrayher@.com", "david09z10", "123A");
        String expResult = "123A";
        String result = Datos.getContraseña(); 
        assertEquals(expResult, result);
    }
}