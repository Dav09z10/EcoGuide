/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Jframe;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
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
public class registroTest {
    
    public registroTest() {
    }

        @Test
        public void testBuscarUsuario() {
            System.out.println("buscarUsuario");
            // Crear la instancia de registro y agregar elementos a la lista
            registro instance = new registro();
            Registros usuario1 = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara23", "brayan@email.com");
            instance.lista.add(usuario1);
            // Probar con un usuario que ya existe
            Registros usuario11 = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM","Cara23", "brayan@email.com");
            boolean result = instance.buscarUsuario(usuario11);         
            if (result) {
                JOptionPane.showMessageDialog(null, "No se puede registrar el mismo nombre de usuario.");
            }
        }

        @Test
        public void testBuscarDato() {
            System.out.println("buscarID");
            
            registro instance = new registro();
            Registros dato1 = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM", "Cara23", "brayan@email.com");
            instance.lista.add(dato1);
            // Probar con un ID que ya existe
            Registros datoRepetido = new Registros("Brayan", "Messi", 1234567890, "M", 25, 322000000, "BrayanM", "Cara23", "brayan@email.com");
            boolean result = instance.buscarDato(datoRepetido);
            // Mostrar mensaje si el ID es repetido
            if (result) {
                JOptionPane.showMessageDialog(null, "No se puede registrar el mismo ID.");
            }
        }
        

        @Test
        public void testBuscarCorreo() {
            System.out.println("buscarCorreo");
            // Crear la instancia de registro y agregar elementos a la lista
            registro instance = new registro();
            Registros correo1 = new Registros("Brayan", "Messi", 1234567890, "M", 18, 322597091, "BrayanM","Cara23", "brayan@email.com");
            instance.lista.add(correo1);
            // Probar con un correo que ya existe
            Registros correoRepetido = new Registros("Otro", "Apellido", 987654321, "M", 25, 322000000, "BrayanM","Cara23", "brayan@email.com");
            boolean result = instance.buscarCorreo(correoRepetido);
            // Mostrar mensaje si el correo es repetido
            if (result) {
                JOptionPane.showMessageDialog(null, "No se puede registrar el mismo correo.");
            }
        }
}
