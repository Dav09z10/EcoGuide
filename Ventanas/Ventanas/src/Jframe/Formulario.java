
package Jframe;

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
public class Formulario extends javax.swing.JFrame {
         
    FondoPanel fondo= new FondoPanel();
    
              
     private dContacto v2;
     private registro v4;

    public void setV2(dContacto v2) {
        this.v2 = v2;
    }
 
    /**
     * Creates new form Formulario
     */ 
        public Formulario () {   
            this.setContentPane(fondo);
            initComponents();                            
             v4 = new registro();           
             setNeonColorsForButtonsAndLabels();
        }
        
        public void refrescar(){
            nUsuario.setText("");
        } 
        
        public void refrescar3(){
            contraseñaR.setText("");
        }      
        
       private void setNeonColorsForButtonsAndLabels() {     
        Color ecoGreen = new Color(34, 139, 34);  // Color verde neón
        Color white = Color.WHITE;  // Color blanco para el texto
         a.setBackground(ecoGreen);
         a.setForeground(white);
         c.setBackground(ecoGreen);
         c.setForeground(white);
         nUsuario.setBackground(ecoGreen);
         nUsuario.setForeground(white);
         contraseñaR.setBackground(ecoGreen);
         contraseñaR.setForeground(white);
         nombreU.setBackground(ecoGreen);
         nombreU.setForeground(white);
         ContraR.setBackground(ecoGreen);
         ContraR.setForeground(white);
         Atras.setBackground(ecoGreen);
         Atras.setForeground(white);
         Siguiente1.setBackground(ecoGreen);
         Siguiente1.setForeground(white);
      }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new FondoPanel();
        a = new javax.swing.JLabel();
        contraseñaR = new javax.swing.JTextField();
        c = new javax.swing.JLabel();
        nUsuario = new javax.swing.JTextField();
        Siguiente1 = new javax.swing.JButton();
        nombreU = new javax.swing.JButton();
        ContraR = new javax.swing.JButton();
        Atras = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Registro y Usuario\n");

        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(650, 524));

        a.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        a.setForeground(new java.awt.Color(255, 255, 255));
        a.setText("Ingrese su nombre de usuario: ");
        a.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        contraseñaR.setBackground(new java.awt.Color(51, 51, 255));
        contraseñaR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        contraseñaR.setForeground(new java.awt.Color(255, 255, 255));
        contraseñaR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contraseñaRActionPerformed(evt);
            }
        });

        c.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        c.setForeground(new java.awt.Color(255, 255, 255));
        c.setText("Ingrese su contraseña: ");
        c.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        nUsuario.setBackground(new java.awt.Color(51, 51, 255));
        nUsuario.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nUsuario.setForeground(new java.awt.Color(255, 255, 255));
        nUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nUsuarioActionPerformed(evt);
            }
        });

        Siguiente1.setBackground(new java.awt.Color(51, 51, 255));
        Siguiente1.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        Siguiente1.setText("Siguiente");
        Siguiente1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Siguiente1ActionPerformed(evt);
            }
        });

        nombreU.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nombreU.setText("Refrescar");
        nombreU.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombreUActionPerformed(evt);
            }
        });

        ContraR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        ContraR.setText("Refrescar");
        ContraR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ContraRActionPerformed(evt);
            }
        });

        Atras.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        Atras.setText("Atras");
        Atras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AtrasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(a)
                    .addComponent(c, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Atras, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Siguiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(contraseñaR, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ContraR))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(nUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(39, 39, 39)
                            .addComponent(nombreU))))
                .addContainerGap(13, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(202, 202, 202)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(a, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nombreU))
                .addGap(97, 97, 97)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contraseñaR, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ContraR))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(Siguiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Atras, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 638, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 512, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void contraseñaRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contraseñaRActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contraseñaRActionPerformed

    private void nUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nUsuarioActionPerformed

          refrescar();
                   
    }//GEN-LAST:event_nUsuarioActionPerformed
   
    private void Siguiente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Siguiente1ActionPerformed

       String usuario = Validaciones.Cadena(nUsuario.getText(), "Usuario");
            if (usuario.equals("-1")) return;
            
       String contraseña = Validaciones.Cadena(contraseñaR.getText(), "Contraseña");
            if (contraseña.equals("-1")) return;
            
        Datos.setNombreUsuario(nUsuario.getText());
        Datos.setContraseña(contraseñaR.getText());     
        v4.setV3(Formulario.this);
        v4.setVisible(true);     
        this.setVisible(false);
    }//GEN-LAST:event_Siguiente1ActionPerformed

    private void nombreUActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreUActionPerformed
    refrescar();
    }//GEN-LAST:event_nombreUActionPerformed

    private void ContraRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ContraRActionPerformed
   refrescar3();
    }//GEN-LAST:event_ContraRActionPerformed

    private void AtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AtrasActionPerformed
              v2.setVisible(true);
                this.setVisible(false);
    }//GEN-LAST:event_AtrasActionPerformed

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
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Formulario ().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Atras;
    private javax.swing.JButton ContraR;
    private javax.swing.JButton Siguiente1;
    private javax.swing.JLabel a;
    private javax.swing.JLabel c;
    public static javax.swing.JTextField contraseñaR;
    private javax.swing.JPanel jPanel1;
    public static javax.swing.JTextField nUsuario;
    private javax.swing.JButton nombreU;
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
