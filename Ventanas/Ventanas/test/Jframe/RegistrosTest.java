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
public class RegistrosTest {
    
    public RegistrosTest() {
    }
    
    @Test
    public void testGetSetNombre() {
        System.out.println("getSetNombre");
        
        Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18,322597091, "BrayanM", "Cara123", "brayan@email.com");
        // Establece el valor esperado
        String expNombre = "Brayan";
        // Verifica el valor con el getter
        assertEquals(expNombre, instance.getNombre());
        // Cambia el valor con el setter
        instance.setNombre("Carlos");
        // Establece el nuevo valor esperado
        String expNuevoNombre = "Carlos";
        // Verifica el valor con el getter después de usar el setter
        assertEquals(expNuevoNombre, instance.getNombre());
    }

    // Prueba para el método getApellido y setApellido
    @Test
    public void testGetSetApellido() {
        System.out.println("getSetApellido");
  
       Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18,322597091, "BrayanM", "Cara123", "brayan@email.com");
        // Establece el valor esperado
        String expApellido = "Messi";
        // Verifica el valor con el getter
        assertEquals(expApellido, instance.getApellido());
        // Cambia el valor con el setter
        instance.setApellido("Perez");
        // Establece el nuevo valor esperado
        String expNuevoApellido = "Perez";
        // Verifica el valor con el getter después de usar el setter
        assertEquals(expNuevoApellido, instance.getApellido());
    }

    // Prueba para el método getIdentificacion y setIdentificacion
    @Test
    public void testGetSetIdentificacion() {
        System.out.println("getSetIdentificacion");

        Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara123", "brayan@email.com");
        // Establece el valor esperado
        long expId = 1234567890;
        // Verifica el valor con el getter
        assertEquals(expId, instance.getId());
        // Cambia el valor con el setter
        instance.setId(123454);
        // Establece el nuevo valor esperado
        long expNuevoId = 123454;
        // Verifica el valor con el getter después de usar el setter
        assertEquals(expNuevoId, instance.getId());
    }

    // Prueba para el método getEdad y setEdad
    @Test
    public void testGetSetEdad() {
        System.out.println("getSetEdad");
       
        Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara123", "brayan@email.com");
        // Establece el valor esperado
        int expEdad = 18;
        // Verifica el valor con el getter
        assertEquals(expEdad, instance.getEdad());
        // Cambia el valor con el setter
        instance.setEdad(25);
        // Establece el nuevo valor esperado
        int expNuevaEdad = 25;
        // Verifica el valor con el getter después de usar el setter
        assertEquals(expNuevaEdad, instance.getEdad());
    }
    
        @Test
    public void testGetSetGenero() {
        System.out.println("getSetGenero");
        Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara123", "brayan@email.com");
        String expGenero = "M";
        assertEquals(expGenero, instance.getGenero());
        instance.setGenero("F");
        String expNuevoGenero = "F";
        assertEquals(expNuevoGenero, instance.getGenero());
    }

    @Test
    public void testGetSetTelefono() {
        System.out.println("getSetTelefono");
        Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara123", "brayan@email.com");
        long expTelefono = 322597091;
        assertEquals(expTelefono, instance.getTelefono());
        instance.setTelefono(987654321);
        long expNuevoTelefono = 987654321;
        assertEquals(expNuevoTelefono, instance.getTelefono());
    }

    @Test
    public void testGetSetNombreUsuario() {
        System.out.println("getSetNombreUsuario");
        Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara123", "brayan@email.com");
        String expNombreUsuario = "BrayanM";
        assertEquals(expNombreUsuario, instance.getNombreUsuario());
        instance.setNombreUsuario("Brayanelmejor");
        String expNuevoNombreUsuario = "Brayanelmejor";
        assertEquals(expNuevoNombreUsuario, instance.getNombreUsuario());
    }

    @Test
    public void testGetSetContraseña() {
        System.out.println("getSetContraseña");
        Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara123", "brayan@email.com");
        /*Todos los datos asignados deben coincidir con el constructor*/String expContraseña = "Cara123";
        assertEquals(expContraseña, instance.getContraseña());
        instance.setContraseña("crack23");
        String expNuevaContraseña = "crack23";
        assertEquals(expNuevaContraseña, instance.getContraseña());
    }

    @Test
    public void testGetSetCorreo() {
        System.out.println("getSetCorreo");
        Registros instance = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara123", "brayan@email.com");
        String expCorreo = "brayan@email.com";
        assertEquals(expCorreo, instance.getCorreo());
        instance.setCorreo("brayan.updated@email.com");
        String expNuevoCorreo = "brayan.updated@email.com";
        assertEquals(expNuevoCorreo, instance.getCorreo());
    }
  
}