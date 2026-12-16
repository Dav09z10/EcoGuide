/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Jframe;

/**
 *
 * @author BF
 */
import java.io.IOException;
import java.awt.Robot;
import java.awt.AWTException;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

//public class Videos extends javax.swing.JFrame {
public class Videos extends javax.swing.JFrame implements ObservadorNotificacion {
   private ImageIcon imagen1;
    private Icon icono; 
    /**
     * Creates new form Videos
     */
     
    public Videos() {
        initComponents();
         // Suscribir este observer al sujeto compartido
        Notificaciones.getSujeto().suscribir(this);
         this.pintarImagen(this.jLabel1,"src/imagenes/image.png");  
          this.pintarImagen(this.jLabel2,"src/imagenes/r2.png");  
           this.pintarImagen(this.jLabel3,"src/imagenes/r3.png");  
          setNeonColorsForButtonsAndLabels();
    }
    private void setNeonColorsForButtonsAndLabels() {
        Color ecoGreen = new Color(34, 139, 34);  // Color verde neón
        Color white = Color.WHITE;  // Color blanco para el texto
        jLabel4.setBackground(ecoGreen);      
        video1.setBackground(ecoGreen);
        video1.setForeground(white);
        video2.setBackground(ecoGreen);
        video2.setForeground(white);
        video3.setBackground(ecoGreen);
        video3.setForeground(white);
        jButton4.setBackground(ecoGreen);
        jButton4.setForeground(white);
        jButton3.setBackground(ecoGreen);
        jButton3.setForeground(white);
        jButton2.setBackground(ecoGreen);
        jButton2.setForeground(white);
        informacion.setBackground(ecoGreen);
        informacion.setForeground(white);
        reciclaje.setBackground(ecoGreen);
        reciclaje.setForeground(white);
    } 
     @Override
    public void dispose() {
        // Desuscribir al cerrar para evitar fugas
        Notificaciones.getSujeto().desuscribir(this);
        super.dispose();
    }

    @Override
    public void actualizarNoticia(String titulo, String url) {
        // Reaccion del observador ante nuevas noticias
        JOptionPane.showMessageDialog(this,
            "Nueva noticia publicada:\n" + titulo + "\n" + url,
            "Actualizacion", JOptionPane.INFORMATION_MESSAGE);
        // Podrias almacenar la ultima URL para acceso rapido, o actualizar un label.
        jLabel4.setText("Nueva noticia: " + titulo);
    }
          public static void abrir(String url) {
               
                // cmd.exe /c start url` ejecuta un comando en la consola de Windows para abrir la URL.                
                // /c permite que cmd ejecute el siguiente comando y luego se cierre.
                // `start` abre una nueva ventana en el navegador predeterminado con la URL indicada.
                String[] command = {
                    "cmd.exe", "/c",
                    "start", url
                };
                try {
                    //ProcessBuilder es una clase de Java que facilita la ejecución de procesos externos.                
                    // new ProcessBuilder(command).start() inicia el proceso que abre la URL en el navegador.
                    new ProcessBuilder(command).start();
                    System.out.println("El video se abrirá en una ventana pequeña en el navegador predeterminado.");

                    // `Thread.sleep(1000);` pausa la ejecución del programa durante 1 segundo
                    // Esto le da tiempo al navegador para abrirse completamente antes de ejecutar el resto del código.
                    Thread.sleep(2000);

                    //Robot es una clase que simula entradas de teclado y ratón.                  
                    Robot robot = new Robot();                
                    // Esta combinación (Alt + Espacio) abre el menú de control de ventana 
                    robot.keyPress(KeyEvent.VK_ALT);   // Hace que se presione la tecla Alt automaticamente
                    robot.keyPress(KeyEvent.VK_SPACE); // Hace que se presione la tecla Espacio automaticamente

                    // VK sueltan las teclas presionadas.               
                    robot.keyRelease(KeyEvent.VK_SPACE);
                    robot.keyRelease(KeyEvent.VK_ALT);

                    Thread.sleep(100);
                 
                    // En el menú de control de ventana, presionar R selecciona la opción Restaurar, que asegura que la ventana esté visible y no minimizada.
                    robot.keyPress(KeyEvent.VK_R);
                    robot.keyRelease(KeyEvent.VK_R);

                } catch (IOException | AWTException | InterruptedException e) {
                    // `IOException` maneja errores al iniciar el comando `cmd`.
                    // `AWTException` se lanza si hay problemas al crear el `Robot`.
                    // `InterruptedException` se lanza si `Thread.sleep` es interrumpido.
                    e.printStackTrace();
                    System.out.println("No se pudo abrir el navegador o ajustar la ventana.");
                }
          }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
     
     
         @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new FondoPanel()
        ;
        video2 = new javax.swing.JButton();
        video1 = new javax.swing.JButton();
        video3 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        informacion = new javax.swing.JButton();
        reciclaje = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Videos");

        video2.setText("Video 2");
        video2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                video2ActionPerformed(evt);
            }
        });

        video1.setText("Video 1");
        video1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                video1ActionPerformed(evt);
            }
        });

        video3.setText("Video 3");
        video3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                video3ActionPerformed(evt);
            }
        });

        jButton3.setText("Menu Principal");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        informacion.setText("Información");
        informacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                informacionActionPerformed(evt);
            }
        });

        reciclaje.setText("Reciclaje");
        reciclaje.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reciclajeActionPerformed(evt);
            }
        });

        jButton2.setText("Tipos de ODS");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton4.setText("Notificaciones");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jLabel1.setText("jLabel1");

        jLabel2.setText("jLabel2");

        jLabel3.setText("jLabel3");

        jLabel4.setText("Videos Interactivos ");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(informacion, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(video2)
                                .addGap(67, 67, 67)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(video3)
                            .addComponent(video1))))
                .addGap(42, 42, 42)
                .addComponent(reciclaje)
                .addContainerGap(105, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(256, 256, 256)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(video2)
                                .addGap(106, 106, 106)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(informacion, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(reciclaje, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(video1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 79, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(video3)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(94, 94, 94))))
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

    private void video2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_video2ActionPerformed
    abrir("https://www.youtube.com/watch?v=NQ9uiS_LNso&t=6s");
    }//GEN-LAST:event_video2ActionPerformed

    private void video1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_video1ActionPerformed
    abrir("https://www.youtube.com/watch?v=mO5tesXHVh8");
    }//GEN-LAST:event_video1ActionPerformed

    private void video3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_video3ActionPerformed
    abrir("https://youtu.be/nQ_1pnpzIhU?si=g6c3vvdYI033rFCB");
    }//GEN-LAST:event_video3ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        Menu menu = new  Menu();
        menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void informacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_informacionActionPerformed
        Informacion informacion= new  Informacion();
        informacion.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_informacionActionPerformed

    private void reciclajeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reciclajeActionPerformed
            Reciclaje reciclaje= new Reciclaje();
              reciclaje.setVisible(true);
                 this.dispose();
    }//GEN-LAST:event_reciclajeActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        TiposODS ods = new  TiposODS();
        ods.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        Notificaciones notificaciones= new  Notificaciones();
        notificaciones.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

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
            java.util.logging.Logger.getLogger(Videos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Videos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Videos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Videos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Videos().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton informacion;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton reciclaje;
    private javax.swing.JButton video1;
    private javax.swing.JButton video2;
    private javax.swing.JButton video3;
    // End of variables declaration//GEN-END:variables

    class FondoPanel extends JPanel  {
            private Image imagenFondo;

            @Override
            public void paint (Graphics g) {
             imagenFondo= new ImageIcon(getClass().getResource("/imagenes/rf.png")).getImage();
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
