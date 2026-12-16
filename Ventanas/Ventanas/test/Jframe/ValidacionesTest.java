/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Jframe;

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
public class ValidacionesTest {
    
    public ValidacionesTest() {
    }

    @Test
    public void testCadena() {
        System.out.println("Cadena");
        String dato = "Messi";
        String campo = "apellido";
        String expResult = "Messi";
        String result = Validaciones.Cadena(dato, campo);
        assertEquals(expResult, result);
    }

    @Test
    public void testIdentificacion() {
        System.out.println("Identificacion");
        String dato = "1060986555";
        String campo = "ID";
        long expResult = 1060986555;
        long result = Validaciones.Identificacion(dato, campo);
        assertEquals(expResult, result);
    }

    @Test
    public void testEntero() {
        System.out.println("Entero");
        String dato = "18";
        String campo = "Edad";
        int expResult = 18;
        int result = Validaciones.Entero(dato, campo);
        assertEquals(expResult, result);
    }

    @Test
    public void testTelefono() {
        System.out.println("Telefono");
        String dato = "1234567896";
        String campo = "Telefono";
        long expResult = 1234567896;
        long result = Validaciones.Telefono(dato, campo);
        assertEquals(expResult, result);
    }

    @Test
    public void testCorreo() {
        System.out.println("Correo");
        String dato = "dbra@gmail.com";
        String campo = "Coreo";
        String expResult = "dbra@gmail.com";
        String result = Validaciones.Correo(dato, campo);
        assertEquals(expResult, result);
    }
    
}
