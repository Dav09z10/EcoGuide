/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Jframe;

/**
 *
 * @author BF
 */

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.*;
import java.sql.*;


public class Login extends javax.swing.JFrame {
    private ImageIcon imagen1;
    private Icon icono;
    private static Bienvenida bienvenida; //Variable estatica para controlar la instnacia de Bienvenida
    /**
     * Creates new form Login
     */
    private registro v4;   
    String url="jdbc:sqlite:C:/Users/ticor/OneDrive/Documentos/BaseD/registros.db"; // URL de conexión a la base de datos SQLite   
    Connection connect; // Variable para almacenar la conexión con la base de datos

    public void setV4(registro v4) { // Método setter para asignar un valor a la variable 'v4'
      this.v4 = v4; // Asigna el valor recibido al objeto 'v4'
     }

    public Login() { // Constructor de la clase 'Login'
           initComponents(); // Inicializa los componentes gráficos de la interfaz
          
           setNeonColorsForButtonsAndLabels(); // Configura los colores "neón" específicos para botones y etiquetas
           conectar(); // Llama al método 'conectar' para establecer la conexión con la base de datos

           jButton1.addActionListener(new java.awt.event.ActionListener() { // Agrega un ActionListener al botón 'jButton1'
               public void actionPerformed(java.awt.event.ActionEvent evt) { // Acción a ejecutar cuando se hace clic en el botón
                   jButton1ActionPerformed(evt); // Llama al método 'jButton1ActionPerformed' para manejar el evento
               }
           });       

    }
        
    private void setNeonColorsForButtonsAndLabels() {
    
        Color ecoGreen = new Color(34, 139, 34);  // Color verde neón
        Color white = Color.WHITE;  // Color blanco para el texto
        a.setBackground(ecoGreen);
        a.setForeground(white);
        c.setBackground(ecoGreen);
        c.setForeground(white);
        jButton1.setBackground(ecoGreen);
        jButton1.setForeground(white);
        jButton3.setBackground(ecoGreen);
        jButton3.setForeground(white);
        jButton4.setBackground(ecoGreen);
        jButton4.setForeground(white);
        nUsuario.setBackground(ecoGreen);
        nUsuario.setForeground(white);
        contraseñaR.setBackground(ecoGreen);
        contraseñaR.setForeground(white);
    }
    
    // Métodos para refrescar o limpiar ciertos campos de la interfaz
    public void refrescar(){ 
      nUsuario.setText(""); // Establece el texto del componente 'nUsuario' a vacío, limpiando el campo de texto
    }
   
    public void refrescar3(){
       contraseñaR.setText("");
    }
         
    public static String getnUsuario() {
    return nUsuario.getText(); 
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 =  new FondoPanel();
        a = new javax.swing.JLabel();
        nUsuario = new javax.swing.JTextField();
        c = new javax.swing.JLabel();
        contraseñaR = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        cuenta = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Login");

        jPanel2.setPreferredSize(new java.awt.Dimension(700, 700));

        a.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        a.setForeground(new java.awt.Color(255, 255, 255));
        a.setText(" Nombre de usuario: ");
        a.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        nUsuario.setBackground(new java.awt.Color(51, 51, 255));
        nUsuario.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nUsuario.setForeground(new java.awt.Color(255, 255, 255));
        nUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nUsuarioActionPerformed(evt);
            }
        });

        c.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        c.setForeground(new java.awt.Color(255, 255, 255));
        c.setText("contraseña: ");
        c.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        contraseñaR.setBackground(new java.awt.Color(51, 51, 255));
        contraseñaR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        contraseñaR.setForeground(new java.awt.Color(255, 255, 255));
        contraseñaR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contraseñaRActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        jButton1.setText("Iniciar Sesión");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        jButton3.setText("Refrescar");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        jButton4.setText("Refrescar");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        cuenta.setText("Crear cuenta");
        cuenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cuentaActionPerformed(evt);
            }
        });

        jButton2.setText("Olvide mi contraseña");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(126, 126, 126)
                .addComponent(jButton2)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(157, 157, 157)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(contraseñaR, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton4))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(a)
                                    .addComponent(nUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(14, 14, 14)
                                .addComponent(jButton3)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 290, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(c, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(52, 52, 52)
                                .addComponent(cuenta, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 310, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 234, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(a, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(nUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(c, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jButton3)
                                .addGap(66, 66, 66)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton4)
                            .addComponent(contraseñaR, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(cuenta, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(98, 98, 98))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 767, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void nUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nUsuarioActionPerformed
       refrescar();
    }//GEN-LAST:event_nUsuarioActionPerformed

    private void contraseñaRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contraseñaRActionPerformed
     refrescar3();
    }//GEN-LAST:event_contraseñaRActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
      String usuario = nUsuario.getText();
        String contraseña = contraseñaR.getText(); 

        if (autentificar(usuario, contraseña)) {
            // Verifica si la ventana 'Bienvenida' ya está instanciada
            if (bienvenida == null) {
                bienvenida = new Bienvenida(); // Si no está creada, crea una nueva instancia
                bienvenida.setVisible(true);   // Muestra la ventana Bienvenida
            }
            this.setVisible(false);  // Oculta la ventana Login
            this.dispose();          // Cierra la ventana Login
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales inválidas o tienes los campos vacíos");
        }
    
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
      refrescar();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
     refrescar3();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void cuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cuentaActionPerformed
       // Botón que lleva al usuairo a registrase 
        datosUsuario datos = new  datosUsuario(); 
       datos.setVisible(true);
       this.dispose();
    }//GEN-LAST:event_cuentaActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       //Botón que lleva al usuario a la ventana de recuperar contraseña
        ReContraseña recontraseña = new  ReContraseña(); 
        recontraseña.setVisible(true);
       
    }//GEN-LAST:event_jButton2ActionPerformed

   public void conectar() { // Método para establecer una conexión con la base de datos
     try {
        // Intenta obtener una conexión a la base de datos usando la URL previamente definida
        connect = DriverManager.getConnection(url);       
        // Si la conexión es exitosa, muestra un mensaje de éxito
        if (connect != null) {
            JOptionPane.showMessageDialog(null, "Conectado a la base de datos correctamente");
        }
        
      } catch (Exception e) { // Si ocurre un error durante la conexión
            // Muestra el mensaje de error usando un cuadro de diálogo
            JOptionPane.showMessageDialog(null, e.getMessage().toString());
        }       
    }

    private boolean autentificar(String nombreUsuario, String Contraseña) { // Método para autenticar un usuario con nombre de usuario y contraseña
        String url = "jdbc:sqlite:C:/Users/ticor/OneDrive/Documentos/BaseD/registros.db"; // URL de la base de datos SQLite

        try (Connection connect = DriverManager.getConnection(url)) { // Intenta obtener una conexión a la base de datos
            // Prepara una sentencia SQL para buscar un registro de usuario y contraseña en la tabla 'Persona'
            PreparedStatement st = connect.prepareStatement("SELECT nombreUsuario FROM Persona WHERE nombreUsuario = ? AND Contraseña = ?");

            // Establece los parámetros en la sentencia SQL con los valores proporcionados
            st.setString(1, nombreUsuario); // Establece el nombre de usuario
            st.setString(2, Contraseña); // Establece la contraseña

            // Ejecuta la consulta y obtiene los resultados
            ResultSet rs = st.executeQuery();

            // Si hay un resultado, significa que el nombre de usuario y la contraseña coinciden, por lo tanto, retorna 'true'
            return rs.next(); 

        } catch (SQLException e) { // Si ocurre un error al ejecutar la consulta
            // Muestra el mensaje de error usando un cuadro de diálogo
            JOptionPane.showMessageDialog(null, e.getMessage());
            // Retorna 'false' si hubo un error o no se encontró el usuario y contraseña
            return false;
        }
    }
     
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel a;
    private javax.swing.JLabel c;
    public static javax.swing.JTextField contraseñaR;
    private javax.swing.JButton cuenta;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel2;
    public static javax.swing.JTextField nUsuario;
    // End of variables declaration//GEN-END:variables
  
    class FondoPanel extends JPanel {  // Definición de la clase 'FondoPanel', que extiende JPanel para personalizar el fondo
        private Image imagenFondo;  // Declaración de la variable para almacenar la imagen de fondo
        @Override
        public void paint(Graphics g) {  // Sobrescribe el método 'paint' de JPanel para personalizar el dibujo en el panel
            // Carga la imagen de fondo 
            imagenFondo = new ImageIcon(getClass().getResource("/imagenes/star.png")).getImage();
            // Dibuja la imagen de fondo, ajustándola al tamaño del panel
            g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
            setOpaque(false);  // Establece que el panel no sea opaco, permitiendo que el fondo se vea a través del panel
            super.paint(g);  // Llama al método 'paint' de la clase base (JPanel) para asegurarse de que se pinten otros componentes
        }
    }
}

