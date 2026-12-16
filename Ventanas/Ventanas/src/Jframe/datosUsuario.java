/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package Jframe;


import static Jframe.dContacto.correoa;
import static Jframe.dContacto.telefonoDi;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author BF
 */
public class datosUsuario extends javax.swing.JFrame {
      
    private dContacto v2;
 
    /**
     * Creates new form datosUsuario
     * @param v2
     */
       
    public void setV2(dContacto v2) {  // Método setter que asigna el valor recibido al campo 'v2'
    this.v2 = v2;  // Asigna el objeto 'v2' recibido como parámetro a la variable de instancia 'v2'
    }
    
    public datosUsuario() {  // Constructor de la clase 'DatosUsuario'   
      initComponents();  // Inicializa los componentes gráficos de la interfaz (probablemente generados automáticamente)
       setNeonColorsForButtonsAndLabels(); 
        v2 = new dContacto();  // Crea una nueva instancia de la clase 'dContacto' y la asigna a la variable 'v2'
      
    }
    
    public void refrescar(){
      nombreDi.setText("");
    } 
    public void refrescar2(){
      apellidosDi.setText("");
    }
    public void refrescar3(){
       identificacionDi.setText("");
    }
    public void refrescar4(){
       calendario.setDate(null);
    }
    public void refrescar5(){
       cgenero.setSelectedIndex(-1);
    }
    public void refrescar6(){
         edad.setText("");
    }
        
   private void setNeonColorsForButtonsAndLabels() {        
        Color ecoGreen = new Color(34, 139, 34);  // Color verde neón
        Color white = Color.WHITE;  // Color blanco para el texto 
        c.setBackground(ecoGreen);
        c.setForeground(white);
        d.setBackground(ecoGreen);
        d.setForeground(white);
        e.setBackground(ecoGreen);
        e.setForeground(white);
        f.setBackground(ecoGreen);
        f.setForeground(white);
        g.setBackground(ecoGreen);
        g.setForeground(white);
        g1.setBackground(ecoGreen);
        g1.setForeground(white);
        nombreDi.setBackground(ecoGreen);
        nombreDi.setForeground(white);
        apellidosDi.setBackground(ecoGreen);
        apellidosDi.setForeground(white);
        identificacionDi.setBackground(ecoGreen);
        identificacionDi.setForeground(white);
        calendario.setBackground(ecoGreen);
        calendario.setForeground(white);
        cgenero.setBackground(ecoGreen);
        cgenero.setForeground(white);
        edad.setBackground(ecoGreen);
        edad.setForeground(white);
        NombreR.setBackground(ecoGreen);
        NombreR.setForeground(white);
        ApellidoR.setBackground(ecoGreen);
        ApellidoR.setForeground(white);
        IdentificacionR.setBackground(ecoGreen);
        IdentificacionR.setForeground(white);
        Calendario.setBackground(ecoGreen);
        Calendario.setForeground(white);
        GeneroR.setBackground(ecoGreen);
        GeneroR.setForeground(white);
        jButton1.setBackground(ecoGreen);
        jButton1.setForeground(white);
        siguiente2.setBackground(ecoGreen);
        siguiente2.setForeground(white);      
     }
           
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton4 = new javax.swing.JButton();
        jPanel1 = new FondoPanel();
        c = new javax.swing.JLabel();
        d = new javax.swing.JLabel();
        e = new javax.swing.JLabel();
        f = new javax.swing.JLabel();
        g = new javax.swing.JLabel();
        cgenero = new javax.swing.JComboBox<>();
        apellidosDi = new javax.swing.JTextField();
        identificacionDi = new javax.swing.JTextField();
        nombreDi = new javax.swing.JTextField();
        calendario = new com.toedter.calendar.JDateChooser();
        siguiente2 = new javax.swing.JButton();
        NombreR = new javax.swing.JButton();
        ApellidoR = new javax.swing.JButton();
        IdentificacionR = new javax.swing.JButton();
        Calendario = new javax.swing.JButton();
        GeneroR = new javax.swing.JButton();
        g1 = new javax.swing.JLabel();
        edad = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        jButton4.setText("jButton4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Datos basicos");
        setPreferredSize(new java.awt.Dimension(768, 600));

        jPanel1.setPreferredSize(new java.awt.Dimension(728, 600));

        c.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        c.setForeground(new java.awt.Color(255, 255, 255));
        c.setText("Ingrese su nombre: ");
        c.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        d.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        d.setForeground(new java.awt.Color(255, 255, 255));
        d.setText("Ingrese sus apellidos: ");
        d.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        e.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        e.setForeground(new java.awt.Color(255, 255, 255));
        e.setText("Ingrese su identificación: ");
        e.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        f.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        f.setForeground(new java.awt.Color(255, 255, 255));
        f.setText("Ingrese su fecha de nacimiento: ");
        f.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        g.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        g.setForeground(new java.awt.Color(255, 255, 255));
        g.setText("Ingrese su genero: ");
        g.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        cgenero.setBackground(new java.awt.Color(51, 51, 255));
        cgenero.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        cgenero.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "M", "F", "Otro", " " }));
        cgenero.setSelectedIndex(-1);
        cgenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cgeneroActionPerformed(evt);
            }
        });

        apellidosDi.setBackground(new java.awt.Color(51, 51, 255));
        apellidosDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        apellidosDi.setForeground(new java.awt.Color(255, 255, 255));
        apellidosDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apellidosDiActionPerformed(evt);
            }
        });

        identificacionDi.setBackground(new java.awt.Color(51, 51, 255));
        identificacionDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        identificacionDi.setForeground(new java.awt.Color(255, 255, 255));
        identificacionDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                identificacionDiActionPerformed(evt);
            }
        });

        nombreDi.setBackground(new java.awt.Color(51, 51, 255));
        nombreDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nombreDi.setForeground(new java.awt.Color(255, 255, 255));
        nombreDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombreDiActionPerformed(evt);
            }
        });

        calendario.addContainerListener(new java.awt.event.ContainerAdapter() {
            public void componentAdded(java.awt.event.ContainerEvent evt) {
                calendarioComponentAdded(evt);
            }
        });

        siguiente2.setBackground(new java.awt.Color(51, 51, 255));
        siguiente2.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        siguiente2.setText("Siguiente");
        siguiente2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                siguiente2ActionPerformed(evt);
            }
        });

        NombreR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        NombreR.setText("Refrescar");
        NombreR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombreRActionPerformed(evt);
            }
        });

        ApellidoR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        ApellidoR.setText("Refrescar");
        ApellidoR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ApellidoRActionPerformed(evt);
            }
        });

        IdentificacionR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        IdentificacionR.setText("Refrescar");
        IdentificacionR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IdentificacionRActionPerformed(evt);
            }
        });

        Calendario.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        Calendario.setText("Refrescar");
        Calendario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalendarioActionPerformed(evt);
            }
        });

        GeneroR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        GeneroR.setText("Refrescar");
        GeneroR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GeneroRActionPerformed(evt);
            }
        });

        g1.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        g1.setForeground(new java.awt.Color(255, 255, 255));
        g1.setText("Ingrese su edad ");
        g1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        edad.setBackground(new java.awt.Color(51, 51, 255));
        edad.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        edad.setForeground(new java.awt.Color(255, 255, 255));
        edad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                edadActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        jButton1.setText("Refrescar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(g1)
                        .addGap(147, 147, 147)
                        .addComponent(edad, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(68, 68, 68)
                        .addComponent(jButton1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(d)
                            .addComponent(c)
                            .addComponent(e)
                            .addComponent(f)
                            .addComponent(g))
                        .addGap(65, 65, 65)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nombreDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(apellidosDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(identificacionDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(calendario, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cgenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ApellidoR)
                            .addComponent(NombreR)
                            .addComponent(IdentificacionR)
                            .addComponent(Calendario)
                            .addComponent(GeneroR))))
                .addContainerGap(50, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(siguiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(311, 311, 311))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(129, 129, 129)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nombreDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NombreR))
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(d, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(apellidosDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ApellidoR))
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(e, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(identificacionDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(IdentificacionR))
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(calendario, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(f, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Calendario))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(g, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cgenero, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(GeneroR))
                .addGap(29, 29, 29)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(g1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(edad, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addComponent(siguiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 768, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void apellidosDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apellidosDiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_apellidosDiActionPerformed

    private void identificacionDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_identificacionDiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_identificacionDiActionPerformed

    private void nombreDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreDiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nombreDiActionPerformed

    private void cgeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cgeneroActionPerformed
      
    }//GEN-LAST:event_cgeneroActionPerformed

    private void ApellidoRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ApellidoRActionPerformed
    refrescar2();
    }//GEN-LAST:event_ApellidoRActionPerformed

    private void NombreRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreRActionPerformed
    refrescar();
    }//GEN-LAST:event_NombreRActionPerformed

    private void calendarioComponentAdded(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_calendarioComponentAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_calendarioComponentAdded

    private void IdentificacionRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IdentificacionRActionPerformed
    refrescar3();       
    }//GEN-LAST:event_IdentificacionRActionPerformed

    private void CalendarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalendarioActionPerformed
    refrescar4();
    }//GEN-LAST:event_CalendarioActionPerformed

    private void GeneroRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GeneroRActionPerformed
    refrescar5();
    }//GEN-LAST:event_GeneroRActionPerformed

    private void siguiente2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_siguiente2ActionPerformed
       String nombre = Validaciones.Cadena(nombreDi.getText(), "nombre"); // Llama al método 'Cadena' de la clase 'Validaciones' para validar el texto ingresado en el campo 'nombreDi'
        if (nombre.equals("-1")) return; // Si la validación es invalida no deja continuar a la siguiente ventana en otdos los casos
       
       String apellidos = Validaciones.Cadena(apellidosDi.getText(), "apellidos"); 
         if (apellidos.equals("-1")) return; 

        long identificacion = Validaciones.Identificacion(identificacionDi.getText(), "identificación"); 
        if (identificacion == -1) return; 

        int edad = Validaciones.Entero(this.edad.getText(), "edad"); // Valida la edad como un número entero
        if (edad == -1) return; // Si la edad es inválida, termina el método

        Datos.setNombre(nombre); // Asigna el valor validado del nombre a la propiedad 'nombre' de la clase 'Datos'
        Datos.setApellidos(apellidos);
        Datos.setIdentificacion(identificacion); 
        Datos.setEdad(edad);

        Date fechaSeleccionada = calendario.getDate(); // Obtiene la fecha seleccionada del componente 'calendario'
        try {
            Datos.setFechaSeleccionada(fechaSeleccionada); // Asigna la fecha seleccionada a la propiedad 'fechaSeleccionada' de la clase 'Datos'
        } catch (Exception e) {
            e.printStackTrace(); // Si ocurre un error al asignar la fecha, imprime el error en la consola
        }

        int indiceSeleccionado = cgenero.getSelectedIndex(); // Obtiene el índice del género seleccionado en el combo box 'cgenero'
        String generoSeleccionado = (String) cgenero.getItemAt(indiceSeleccionado); 
        Datos.setGenero(generoSeleccionado); // Asigna el género seleccionado a la propiedad 'genero' de la clase 'Datos'

        v2.setV1(datosUsuario.this); 
        v2.setVisible(true);
        this.setVisible(false); 
    }//GEN-LAST:event_siguiente2ActionPerformed

    private void edadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_edadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_edadActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
     refrescar6(); 
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(datosUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(datosUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(datosUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(datosUsuario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
          new datosUsuario().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ApellidoR;
    private javax.swing.JButton Calendario;
    private javax.swing.JButton GeneroR;
    private javax.swing.JButton IdentificacionR;
    private javax.swing.JButton NombreR;
    public static javax.swing.JTextField apellidosDi;
    private javax.swing.JLabel c;
    public static com.toedter.calendar.JDateChooser calendario;
    public static javax.swing.JComboBox<String> cgenero;
    private javax.swing.JLabel d;
    private javax.swing.JLabel e;
    public static javax.swing.JTextField edad;
    private javax.swing.JLabel f;
    private javax.swing.JLabel g;
    private javax.swing.JLabel g1;
    public static javax.swing.JTextField identificacionDi;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton4;
    private javax.swing.JPanel jPanel1;
    public static javax.swing.JTextField nombreDi;
    private javax.swing.JButton siguiente2;
    // End of variables declaration//GEN-END:variables

     class FondoPanel extends JPanel {  
            private Image imagenFondo; 

            @Override
            public void paint(Graphics g) {  // Sobrescribe el método 'paint' de JPanel para personalizar la forma en que se dibuja el panel.
                // Carga la imagen de fondo 
                imagenFondo = new ImageIcon(getClass().getResource("/imagenes/lr.png")).getImage();

                // Dibuja la imagen en el panel, ajustándola al tamaño completo del panel (utilizando getWidth() y getHeight()).
                g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this); 
                // Establece que el panel no sea opaco, para permitir que el fondo (imagen) se vea claramente.
                setOpaque(false);
                // Llama al método 'paint' de la clase base (JPanel) para asegurarse de que cualquier otro componente también se dibuje correctamente.
                super.paint(g);  
            }
     }

}
