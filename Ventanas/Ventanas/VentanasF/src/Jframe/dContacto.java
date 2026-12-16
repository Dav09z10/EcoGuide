/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Jframe;

import java.awt.Graphics;
import java.awt.Image;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Brayan
 */

public class dContacto extends javax.swing.JFrame {
     
    FondoPanel fondo= new FondoPanel();
    private ImageIcon imagen1;
     private Icon icono;
  

    private String nombreUsuario;
    private String correo;
    private String contraseña;
    private String nombre;
    private String apellidos;
    private long identificacion;
    private Date fechaSeleccionada;
    private String genero;
    private String textoSeleccionado = "";
    
    /**
     * Creates new form dContacto
     */
        private final String[] paises = {"Colombia", "España", "Mexico", "Italia"};
    private final String[][][] datos = {
        {{"Cundinamarca", "Antioquia", "Valle del Cauca", "Atlantico"},
            {"Bogotá,Soacha,Facatativá,Girardot,Zipaquirá", 
             "Medellín,Bello,Itagui,Envigado,Apartadó", 
             "Cali,Buenaventura,Buga,Cartago,Palmira,", 
             "Barranquilla,Malambo,Sabanalarga,Soledad,Baranoa"}},
        
        {{"Vizcaya", "Barcelona", "Valencia", "Sevilla"}, 
            {"Bilbao,Barakaldo,Getxo,Portugalete,Santurtzi", 
             "Barcelona.,Hospitalet de Llobregat,Badalona,Terrassa,Sabadell", 
             "Valencia.,Torrent,Gandía,Paterna,Sagunto", 
             "Sevilla.,Dos Hermanas,Alcalá de Guadaíra,Utrera,Mairena del Aljarafe"}},
        
        {{"Ciudad de México", "Jalisco", "Nuevo León", "Puebla"}, 
            {"Ciudad de Mexico,Mairena del Aljarafe,Nezahualcóyotl,Naucalpan de Juárez,Tlalnepantla de Baz",
             "Guadalajara,Zapopan,Tlaquepaque,Tonalá,Puerto Vallarta", 
             "Monterrey,Guadalupe,San Nicolás de los Garza,Apodaca,Escobedo",
             "Puebla.,Tehuacán,San Andrés Cholula,Cholula de Rivadavia,Atlixco"}},
        
        {{"Lacio", "Lombardia", "Veneto", "Toscana"}, 
            {"Roma,Latina,Fiumicino,Guidonia Montecelio,Viterbo", 
             "Milán (Milano),Bérgamo (Bergamo),Brescia,Como,Mantua (Mantova)", 
             "Venecia,Verona,Padua (Padova en italiano),Vicenza,Treviso", 
             "Florencia,Pisa,Siena,Lucca,Arezzo"}}
    };
       
       public dContacto() {
        this.setContentPane(fondo);  
        
        initComponents();    
        this.pintarImagen(this.jLabel2, "src/imagenes/logo.jpg");
         jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(paises));
        seleccion.setText("Seleccione país");
        
        jComboBox1.setSelectedIndex(-1); 
        setDatosVentana2(nombreUsuario, correo, contraseña, nombre, apellidos, identificacion,fechaSeleccionada,genero);

        
    }
      
    public void setDatosVentana2(String nombreUsuario, String correo, String contraseña, String nombre, String apellidos, long identificacion, Date fechaSeleccionada,String genero  ) {
        this.nombreUsuario = nombreUsuario;
        this.correo = correo;
        this.contraseña = contraseña;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.identificacion = identificacion;
        this.fechaSeleccionada= fechaSeleccionada;
        this.genero= genero;
    }
   

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new FondoPanel();
        jLabel2 = new javax.swing.JLabel();
        paiss = new javax.swing.JLabel();
        t = new javax.swing.JLabel();
        telefonoDi = new javax.swing.JTextField();
        d = new javax.swing.JLabel();
        direccionDi = new javax.swing.JTextField();
        atras2 = new javax.swing.JButton();
        siguiente3 = new javax.swing.JButton();
        seleccion = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        informacion = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Datos de contacto\n\n");

        jPanel1.setPreferredSize(new java.awt.Dimension(728, 524));

        jLabel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paiss.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        paiss.setForeground(new java.awt.Color(255, 255, 255));
        paiss.setText("Seleccione su País, Región y su Capital: ");
        paiss.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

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
        d.setText("Digite su direccion: ");
        d.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        direccionDi.setBackground(new java.awt.Color(51, 51, 255));
        direccionDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        direccionDi.setForeground(new java.awt.Color(255, 255, 255));
        direccionDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                direccionDiActionPerformed(evt);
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

        seleccion.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        seleccion.setForeground(new java.awt.Color(255, 255, 255));

        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        informacion.setBackground(new java.awt.Color(51, 51, 255));
        informacion.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        informacion.setForeground(new java.awt.Color(255, 255, 255));
        informacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                informacionActionPerformed(evt);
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
                    .addComponent(paiss)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(116, 116, 116)
                        .addComponent(atras2, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(informacion, javax.swing.GroupLayout.DEFAULT_SIZE, 265, Short.MAX_VALUE)
                        .addComponent(seleccion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(direccionDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(telefonoDi, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(siguiente3, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(178, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(paiss, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(142, 142, 142)
                        .addComponent(direccionDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addComponent(seleccion, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(informacion, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(t, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(telefonoDi, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addComponent(d, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(47, 47, 47)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(atras2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(siguiente3, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void direccionDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_direccionDiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_direccionDiActionPerformed
 
    private void atras2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_atras2ActionPerformed
   datosUsuario v2 = new datosUsuario();
  
          String mNombre= registro.nombreDiR.getText();
           datosUsuario.nombreDi.setText(mNombre);
           
            String mApellidos= registro.apellidosDiR.getText();
           datosUsuario.apellidosDi.setText(mApellidos);
           
            long mIdentificacion = Long.parseLong(registro.identificacionDiR.getText());
           datosUsuario.identificacionDi.setText(String.valueOf(mIdentificacion));
            
           String mFecha = registro.FechaDiR.getText();
           SimpleDateFormat fechaC = new SimpleDateFormat("dd/MM/yyyy");
            try {
                Date fechaTri = fechaC.parse(mFecha);
                datosUsuario.calendario.setDate(fechaTri); 
            } catch (ParseException ex) {
                ex.printStackTrace();

            }
            
             String mGenero = registro.generoDiR2.getText();
             datosUsuario.cgenero.setSelectedItem(mGenero);
           
                v2.setVisible(true);
                this.setVisible(false);

    }//GEN-LAST:event_atras2ActionPerformed
    
    private void siguiente3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_siguiente3ActionPerformed
//   
         long telefono = Long.parseLong(telefonoDi.getText());     
         registro.telefonoDiR1.setText(String.valueOf(telefono));
    
        String direccion = direccionDi.getText();
        registro.direccionDiR.setText(direccion);
        
       
        String ubicacion= informacion.getText();
        registro.ubicaconDiR1.setText(ubicacion);

    registro v4 = new registro();
    v4.setDatosVentana3(nombreUsuario, correo, contraseña, nombre, apellidos, identificacion, fechaSeleccionada, genero, telefono, direccion,ubicacion);
     
     String mUsuario= registro.nUsuarioR.getText();
    Formulario.nUsuario.setText(mUsuario);
    
    String mCorreo= registro.correoElectronicoR.getText();   
    Formulario.correoElectronico.setText(mCorreo);
    
     String mContraseña= registro.contraseñaMR.getText();   
    Formulario.contraseñaR.setText(mContraseña);
    
   String mNombre= registro.nombreDiR.getText();
           datosUsuario.nombreDi.setText(mNombre);
      String mApellidos= registro.apellidosDiR.getText();
           datosUsuario.apellidosDi.setText(mApellidos);
           
            long mIdentificacion = Long.parseLong(registro.identificacionDiR.getText());
           datosUsuario.identificacionDi.setText(String.valueOf(mIdentificacion));
            
           String mFecha = registro.FechaDiR.getText();
           SimpleDateFormat fechaC = new SimpleDateFormat("dd/MM/yyyy");
            try {
                Date fechaTri = fechaC.parse(mFecha);
                datosUsuario.calendario.setDate(fechaTri); 
            } catch (ParseException ex) {
                ex.printStackTrace();

            }
            
             String mGenero = registro.generoDiR2.getText();
             datosUsuario.cgenero.setSelectedItem(mGenero);
    
    v4.setVisible(true);
        this.setVisible(false);
        
        
            
    }//GEN-LAST:event_siguiente3ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed

        JComboBox cb = (JComboBox) evt.getSource();
        String selectedValue = (String) cb.getSelectedItem();

        if (selectedValue == null) {
            return;
        }

        textoSeleccionado += selectedValue + ", ";

        if (selectedValue.equals("Colombia")) {
            seleccion.setText("Seleccione departamento: ");
            jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(datos[0][0]));
            jComboBox1.setSelectedIndex(-1);
        } else if (selectedValue.equals("España")) {
            seleccion.setText("Seleccione provincia: ");
            jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(datos[1][0]));
            jComboBox1.setSelectedIndex(-1);
        } else if (selectedValue.equals("Mexico")) {
            seleccion.setText("Seleccione estado: ");
            jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(datos[2][0]));
            jComboBox1.setSelectedIndex(-1);
        } else if (selectedValue.equals("Italia")) {
            seleccion.setText("Seleccione región: ");
            jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(datos[3][0]));
            jComboBox1.setSelectedIndex(-1);
        } else {
            for (int i = 0; i < datos.length; i++) {
                String[][] subArray = datos[i];
                for (int j = 0; j < subArray[0].length; j++) {
                    if (subArray[0][j].equals(selectedValue)) {
                        String[] ciudades = subArray[1][j].split(",");
                        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(ciudades));
                        seleccion.setText("Seleccione ciudad: ");
                        jComboBox1.setSelectedIndex(-1);
                        break;
                    }
                }
            }
        }

        informacion.setText(textoSeleccionado);

    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void informacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_informacionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_informacionActionPerformed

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
    private javax.swing.JButton atras2;
    private javax.swing.JLabel d;
    public static javax.swing.JTextField direccionDi;
    public static javax.swing.JTextField informacion;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel paiss;
    public static javax.swing.JLabel seleccion;
    private javax.swing.JButton siguiente3;
    private javax.swing.JLabel t;
    public static javax.swing.JTextField telefonoDi;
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
//             Para escalar ancho alto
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
