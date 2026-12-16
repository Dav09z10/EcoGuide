
package Jframe;

import static Jframe.Formulario.contraseñaR;
import static Jframe.Formulario.nUsuario;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author BF
 */

public class dContacto extends javax.swing.JFrame {
     
   
    private ImageIcon imagen1;
    private Icon icono; 
    private datosUsuario v1;
    private Formulario v3;
    
    /**
     * Creates new form dContacto
     */
             
        public dContacto() {             
        // Establece el 'fondo' como el panel de contenido principal de la ventana.     
        initComponents();  
         setNeonColorsForButtonsAndLabels();         
        v3 = new Formulario();  
        }
        
        public void setV1(datosUsuario v1) {    
         this.v1 = v1;                     
        }
    
     public void refrescar2(){
       telefonoDi.setText("");
      }
      
     public void refrescar3(){
        correoa.setText("");
     }
               
    private void setNeonColorsForButtonsAndLabels() {       
        Color ecoGreen = new Color(34, 139, 34);  // Color verde neón
        Color white = Color.WHITE;  // Color blanco para el texto 
        t.setBackground(ecoGreen);
        t.setForeground(white);
        d.setBackground(ecoGreen);
        d.setForeground(white);
        telefonoDi.setBackground(ecoGreen);
        telefonoDi.setForeground(white);
        correoa.setBackground(ecoGreen);
        correoa.setForeground(white);
        NumeroR.setBackground(ecoGreen);
        NumeroR.setForeground(white);
        DireccionR.setBackground(ecoGreen);
        DireccionR.setForeground(white);
        atras2.setBackground(ecoGreen);
        atras2.setForeground(white);
        siguiente3.setBackground(ecoGreen);
        siguiente3.setForeground(white);
    }
 

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new FondoPanel();
        t = new javax.swing.JLabel();
        telefonoDi = new javax.swing.JTextField();
        d = new javax.swing.JLabel();
        correoa = new javax.swing.JTextField();
        atras2 = new javax.swing.JButton();
        siguiente3 = new javax.swing.JButton();
        NumeroR = new javax.swing.JButton();
        DireccionR = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Datos de contacto\n\n");

        jPanel1.setPreferredSize(new java.awt.Dimension(728, 524));

        t.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        t.setForeground(new java.awt.Color(51, 51, 255));
        t.setText("Digite su numero telefonico: ");
        t.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        telefonoDi.setBackground(new java.awt.Color(51, 51, 255));
        telefonoDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        telefonoDi.setForeground(new java.awt.Color(255, 255, 255));
        telefonoDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                telefonoDiActionPerformed(evt);
            }
        });

        d.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        d.setForeground(new java.awt.Color(51, 51, 255));
        d.setText("Digite su correo: ");
        d.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        correoa.setBackground(new java.awt.Color(51, 51, 255));
        correoa.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        correoa.setForeground(new java.awt.Color(255, 255, 255));
        correoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                correoaActionPerformed(evt);
            }
        });

        atras2.setBackground(new java.awt.Color(51, 51, 255));
        atras2.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        atras2.setText("Atras");
        atras2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                atras2ActionPerformed(evt);
            }
        });

        siguiente3.setBackground(new java.awt.Color(51, 51, 255));
        siguiente3.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        siguiente3.setText("Siguiente");
        siguiente3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                siguiente3ActionPerformed(evt);
            }
        });

        NumeroR.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        NumeroR.setText("Refrescar");
        NumeroR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NumeroRActionPerformed(evt);
            }
        });

        DireccionR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        DireccionR.setText("Refrescar");
        DireccionR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DireccionRActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(t)
                    .addComponent(d)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(116, 116, 116)
                        .addComponent(atras2, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(83, 83, 83)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(correoa, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 51, 51)
                        .addComponent(DireccionR))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(telefonoDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(NumeroR))
                    .addComponent(siguiente3, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGap(350, 350, 350)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(correoa, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(DireccionR)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addGap(279, 279, 279)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(t, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(telefonoDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NumeroR))
                        .addGap(26, 26, 26)
                        .addComponent(d, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(47, 47, 47)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(atras2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(siguiente3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(70, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void telefonoDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_telefonoDiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_telefonoDiActionPerformed

    private void correoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_correoaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_correoaActionPerformed
 
    private void atras2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_atras2ActionPerformed
    v1.setVisible(true);
    this.setVisible(false);

    }//GEN-LAST:event_atras2ActionPerformed
     
    private void siguiente3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_siguiente3ActionPerformed

        long telefono = Validaciones.Telefono(telefonoDi.getText(), "teléfono");
            if (telefono == -1) return;  
            Datos.setTelefono(telefono);
      
        String correo = Validaciones.Correo(correoa.getText(), "correo");
            if (correo.equals("-1")) return;

        Datos.setCorreo(correoa.getText());

        v3.setV2(dContacto.this);
        v3.setVisible(true);
        this.setVisible(false);
        
    }//GEN-LAST:event_siguiente3ActionPerformed
    
    private void NumeroRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NumeroRActionPerformed

refrescar2();       
    }//GEN-LAST:event_NumeroRActionPerformed

    private void DireccionRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DireccionRActionPerformed

refrescar3();        
    }//GEN-LAST:event_DireccionRActionPerformed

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
            java.util.logging.Logger.getLogger(dContacto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(dContacto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(dContacto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(dContacto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new dContacto().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton DireccionR;
    private javax.swing.JButton NumeroR;
    private javax.swing.JButton atras2;
    public static javax.swing.JTextField correoa;
    private javax.swing.JLabel d;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton siguiente3;
    private javax.swing.JLabel t;
    public static javax.swing.JTextField telefonoDi;
    // End of variables declaration//GEN-END:variables

      class FondoPanel extends JPanel  {
        private Image imagenFondo;
    
            @Override
                public void paint (Graphics g) {
                 imagenFondo= new ImageIcon(getClass().getResource("/imagenes/lr.png")).getImage();
                 g.drawImage(imagenFondo, 0,0,getWidth(),getHeight(),this);
                 setOpaque(false);
                 super.paint(g);          

                }
                
      }
             

}
