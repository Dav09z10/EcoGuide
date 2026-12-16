/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Jframe;
import java.awt.Graphics;
import java.awt.Image;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;


/**
 *
 * @author Brayan
 */
public class datosUsuario extends javax.swing.JFrame {
      

     private ImageIcon imagen1;
     private Icon icono;
    private String nombreUsuario;
    private String correo;
    private String contraseña;
      private FondoPanel fondo;
    
 

    /**
     * Creates new form datosUsuario
     */
    public datosUsuario() {
        
        initComponents();      
        this.pintarImagen(this.jLabel1,"src/imagenes/logo.jpg");
          setDatosVentana1(nombreUsuario, correo, contraseña);        
    }
    
     public void setDatosVentana1(String nombreUsuario, String correo, String contraseña) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.contraseña = contraseña;
    }
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new FondoPanel();
        jLabel1 = new javax.swing.JLabel();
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
        atras1 = new javax.swing.JButton();
        siguiente2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Datos basicos");

        jPanel1.setPreferredSize(new java.awt.Dimension(728, 600));

        jLabel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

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

        atras1.setBackground(new java.awt.Color(51, 51, 255));
        atras1.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        atras1.setText("Atras");
        atras1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                atras1ActionPerformed(evt);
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

        jButton1.setText("jButton1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("jButton2");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(atras1, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(d)
                        .addComponent(c)
                        .addComponent(e)
                        .addComponent(f)
                        .addComponent(g)))
                .addGap(65, 65, 65)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(identificacionDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(calendario, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cgenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(siguiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(145, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(apellidosDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton2))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(nombreDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton1)))
                        .addGap(30, 30, 30))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(c, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nombreDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(jButton1)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(d, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(apellidosDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jButton2)))
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(e, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(identificacionDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(calendario, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(f, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(g, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cgenero, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 68, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(siguiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(atras1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(62, 62, 62))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void atras1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_atras1ActionPerformed
 Formulario v1 = new  Formulario();

    String mUsuario= registro.nUsuarioR.getText();
    Formulario.nUsuario.setText(mUsuario);
    
    String mCorreo= registro.correoElectronicoR.getText();   
    Formulario.correoElectronico.setText(mCorreo);
    
     String mContraseña= registro.contraseñaMR.getText();   
    Formulario.contraseñaR.setText(mContraseña);
   
        v1.setVisible(true);
        this.setVisible(false);     
         

    }//GEN-LAST:event_atras1ActionPerformed

    private void siguiente2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_siguiente2ActionPerformed
     String nombre = nombreDi.getText();
     registro.nombreDiR.setText(nombre); 
     
        String apellidos = apellidosDi.getText();
        registro.apellidosDiR.setText(apellidos); 
        
      long identificacion = Long.parseLong(identificacionDi.getText());
      registro.identificacionDiR.setText(String.valueOf(identificacion));
      
     Date fechaSeleccionada = calendario.getDate();
     SimpleDateFormat guion = new SimpleDateFormat("dd/MM/yyyy");
     String fechaSet = guion.format(fechaSeleccionada);
     registro.FechaDiR.setText(fechaSet);
        
        String genero = cgenero.getSelectedItem().toString();
        registro.generoDiR2.setText(genero);
        
            dContacto v3 = new dContacto();
              v3.setDatosVentana2(nombreUsuario, correo, contraseña, nombre, apellidos, identificacion,fechaSeleccionada,genero);
           v3.setVisible(true);
           this.setVisible(false);     
         
         String mUsuario= registro.nUsuarioR.getText();
    Formulario.nUsuario.setText(mUsuario);
    
    String mCorreo= registro.correoElectronicoR.getText();   
    Formulario.correoElectronico.setText(mCorreo);
    
     String mContraseña= registro.contraseñaMR.getText();   
    Formulario.contraseñaR.setText(mContraseña);
      
           
           
    }//GEN-LAST:event_siguiente2ActionPerformed

     public void refrescar(){
       nombreDi.setText("");
            } 
      public void refrescar2(){
       apellidosDi.setText("");
            } 
     
     
    
    private void cgeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cgeneroActionPerformed
      
    }//GEN-LAST:event_cgeneroActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       refrescar();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       refrescar2();
    }//GEN-LAST:event_jButton2ActionPerformed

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
    public static javax.swing.JTextField apellidosDi;
    private javax.swing.JButton atras1;
    private javax.swing.JLabel c;
    public static com.toedter.calendar.JDateChooser calendario;
    public static javax.swing.JComboBox<String> cgenero;
    private javax.swing.JLabel d;
    private javax.swing.JLabel e;
    private javax.swing.JLabel f;
    private javax.swing.JLabel g;
    public static javax.swing.JTextField identificacionDi;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    public static javax.swing.JTextField nombreDi;
    private javax.swing.JButton siguiente2;
    // End of variables declaration//GEN-END:variables
           class FondoPanel extends JPanel  {
        private Image imagenFondo;
//        
        @Override
        public void paint (Graphics g) {
         imagenFondo= new ImageIcon(getClass().getResource("/imagenes/fondoTren.jpg")).getImage();
         g.drawImage(imagenFondo, 0,0,getWidth(),getHeight(),this);
         setOpaque(false);
         super.paint(g);          
            
        }
                
    }
               private void pintarImagen(JLabel lbl,String ruta){
             this.imagen1= new ImageIcon(ruta);
             this.icono = new ImageIcon
             (this.imagen1.getImage().getScaledInstance(
                     lbl.getWidth(),lbl.getHeight(),
                     Image.SCALE_DEFAULT
             )
             );
             lbl.setIcon(this.icono); 
             this.repaint();
         }      
               













}
