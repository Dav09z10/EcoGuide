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
public class MapasTest {
    
    public MapasTest() {
    }
      @Test
    public void testTildes() {
        System.out.println("tildes");
        // Como esta asignada la variable
        String texto = "Bogotá";
        //Como la escribiria yo 
        String expResult = "Bogota";
        // Llamada al método
        String result = Mapas.tildes(texto);
        // Verificar que el resultado sea el esperado
        assertEquals(expResult, result);
    }
    
}