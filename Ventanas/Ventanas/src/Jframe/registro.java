/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package Jframe;

import java.sql.Connection;
import java.awt.Color;
import java.util.Date;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.table.DefaultTableModel;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author BF
 */
public class registro extends javax.swing.JFrame {
      
     private ImageIcon imagen1;
     private Icon icono;
    
     ArrayList <Registros> lista;  // Arraylist que almacenará objetos de la clase 'Registros'.
     DefaultTableModel modelo;  //Tabla para manejar los datos 

     String url = "jdbc:sqlite:C:/Users/ticor/OneDrive/Documentos/BaseD/registros.db";
     Connection connect;
       private Formulario v3;
       private Login v5;
      
        public registro() {
            
              initComponents();
              setNeonColorsForButtonsAndLabels();        
                conectar();
               
                 v5= new Login();
                 //Asignar los valores llenados en los campos de las ventanas anteriores en los campos correspondientes
                 String mUsuario="";
                 mUsuario=Datos.getNombreUsuario();
                 nUsuario.setText(" "+mUsuario);  

                String mContraseña="";
                 mUsuario=Datos.getContraseña();
                 contraseñaR.setText(" "+mContraseña);

                String mNombre="";
                 mNombre=Datos.getNombre();
                 nombreDi.setText(" "+mNombre);

                String mApellido="";
                  mApellido=Datos.getApellidos();
                  apellidosDi.setText(" "+ mApellido); 

                long identificacion = Datos.getIdentificacion();
                 identificacionDi.setText(" " + identificacion);
             
                Date fechaSeleccionada = Datos.getFechaSeleccionada();
                //objeto SimpleDateFormat con el formato (día/mes/año)
                SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
                // Si la fechaSeleccionada no es null, la convierte a Strimg; si es null, asigna una cadena vacía
                String fechaFormateada = (fechaSeleccionada != null) ? fecha.format(fechaSeleccionada) : "";
                // Establece el texto del componente calendario con la fecha formateada
                calendario.setText(fechaFormateada);

                String mGenero="";
                 mGenero=Datos.getGenero();
                 cgenero.setText(" "+mGenero);

                 int eda = Datos.getEdad();
                 edadDi.setText(" " + eda);

                long telefono = Datos.getTelefono();
                 telefonoDi.setText(" " + telefono);

                 String nCorreo="";
                 nCorreo=Datos.getCorreo();
                 correoDi.setText("" +nCorreo); 

                  lista= new ArrayList(); 
                    modelo= new DefaultTableModel();
                    //Agrear los nombres que llevara cada columna de la tabla
                    modelo.addColumn("Nombre");
                    modelo.addColumn("Apellido");
                    modelo.addColumn("Id");
                    modelo.addColumn("Genero");
                    modelo.addColumn("Edad");
                    modelo.addColumn("Telefono");
                    modelo.addColumn("NombreUsuario");
                    modelo.addColumn("Contraseña");
                    modelo.addColumn("Correo");

        }
        // Método estático perteneciente a la clase que será usado para guardar el valor y ser utilizado más adelante en otras ventanas para obtener el nombre de usuario.
        public static void setnUsuario(JTextField nUsuario) {
            registro.nUsuario = nUsuario;
        }

        public void setV3(Formulario v3) {
            this.v3 = v3;
 
        }
        
        private void setNeonColorsForButtonsAndLabels() {
                Color ecoGreen = new Color(34, 139, 34);  // Color verde neón
                Color white = Color.WHITE;  // Color blanco para el texto
                   jLabel1.setBackground(ecoGreen);
                    jLabel1.setForeground(white);
                    nombreUR.setBackground(ecoGreen);
                   nombreUR.setForeground(white);
                   contraseña.setBackground(ecoGreen);
                   contraseña.setForeground(white);
                   nombreIZ.setBackground(ecoGreen);
                   nombreIZ.setForeground(white);
                   apellidosS.setBackground(ecoGreen);
                   apellidosS.setForeground(white);
                   I.setBackground(ecoGreen);
                   I.setForeground(white);
                   nUsuario.setBackground(ecoGreen);
                   nUsuario.setForeground(white);
                    contraseñaR.setBackground(ecoGreen);
                    contraseñaR.setForeground(white);
                    nombreDi.setBackground(ecoGreen);
                   nombreDi.setForeground(white);
                   apellidosDi.setBackground(ecoGreen);
                   apellidosDi.setForeground(white);
                   identificacionDi.setBackground(ecoGreen);
                   identificacionDi.setForeground(white);
                   UsuarioR.setBackground(ecoGreen);
                   UsuarioR.setForeground(white);
                  CorreoR.setBackground(ecoGreen);
                   CorreoR.setForeground(white);
                   ContraseñaR.setBackground(ecoGreen);
                   ContraseñaR.setForeground(white);
                    NombreR.setBackground(ecoGreen);
                   NombreR.setForeground(white);
                   ApellidoR.setBackground(ecoGreen);
                   ApellidoR.setForeground(white);
                   fecha.setBackground(ecoGreen);
                   fecha.setForeground(white);
                   generoo.setBackground(ecoGreen);
                   generoo.setForeground(white);
                   telefonoS.setBackground(ecoGreen);
                   telefonoS.setForeground(white);
                  direccionN.setBackground(ecoGreen);
                   direccionN.setForeground(white);
                   nombreIZ1.setBackground(ecoGreen);
                   nombreIZ1.setForeground(white);
                    calendario.setBackground(ecoGreen);
                    calendario.setForeground(white);
                    cgenero.setBackground(ecoGreen);
                   cgenero.setForeground(white);
                   telefonoDi.setBackground(ecoGreen);
                   telefonoDi.setForeground(white);
                   correoDi.setBackground(ecoGreen);
                   correoDi.setForeground(white);
                   edadDi.setBackground(ecoGreen);
                   edadDi.setForeground(white);
                  NacimientoR.setBackground(ecoGreen);
                   NacimientoR.setForeground(white);
                   GeneroR.setBackground(ecoGreen);
                   GeneroR.setForeground(white);
                    TelefonoR.setBackground(ecoGreen);
                   TelefonoR.setForeground(white);
                   DireccionR.setBackground(ecoGreen);
                  DireccionR.setForeground(white);
                   IdentificacionR.setBackground(ecoGreen);
                   IdentificacionR.setForeground(white);
                   mensajeA.setBackground(ecoGreen);
                   mensajeA.setForeground(white);
                  atras4.setBackground(ecoGreen);
                   atras4.setForeground(white);
                   btnRegistrar.setBackground(ecoGreen);
                   btnRegistrar.setForeground(white);
                   guardar.setBackground(ecoGreen);
                  guardar.setForeground(white);      
        }
        
         public void refrescar(){
            nUsuario.setText("");
        } 

        public void refrescar2(){
           contraseñaR.setText("");
        }
        
        public void refrescar3(){
           nombreDi.setText("");
        } 

        public void refrescar4(){
           apellidosDi.setText("");
        }
        
        public void refresca5(){
           identificacionDi.setText("");
        } 

        public void refrescar6(){
           edadDi.setText("");
        }

        public void refrescar7(){
           calendario.setText("");
        } 

        public void refrescar8(){
           cgenero.setText("");
        }
         
        public void refrescar10(){
           telefonoDi.setText("");
        }
        
        public void refrescar11(){
           correoDi.setText("");
        }
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new FondoPanel();
        jLabel1 = new javax.swing.JLabel();
        nombreUR = new javax.swing.JLabel();
        contraseña = new javax.swing.JLabel();
        nombreIZ = new javax.swing.JLabel();
        apellidosS = new javax.swing.JLabel();
        fecha = new javax.swing.JLabel();
        generoo = new javax.swing.JLabel();
        telefonoS = new javax.swing.JLabel();
        direccionN = new javax.swing.JLabel();
        I = new javax.swing.JLabel();
        atras4 = new javax.swing.JButton();
        mensajeA = new javax.swing.JLabel();
        nUsuario = new javax.swing.JTextField();
        contraseñaR = new javax.swing.JTextField();
        nombreDi = new javax.swing.JTextField();
        apellidosDi = new javax.swing.JTextField();
        calendario = new javax.swing.JTextField();
        identificacionDi = new javax.swing.JTextField();
        cgenero = new javax.swing.JTextField();
        correoDi = new javax.swing.JTextField();
        telefonoDi = new javax.swing.JTextField();
        CorreoR = new javax.swing.JButton();
        UsuarioR = new javax.swing.JButton();
        ContraseñaR = new javax.swing.JButton();
        NombreR = new javax.swing.JButton();
        ApellidoR = new javax.swing.JButton();
        IdentificacionR = new javax.swing.JButton();
        NacimientoR = new javax.swing.JButton();
        GeneroR = new javax.swing.JButton();
        TelefonoR = new javax.swing.JButton();
        DireccionR = new javax.swing.JButton();
        nombreIZ1 = new javax.swing.JLabel();
        edadDi = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        guardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Registro\n");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel1.setMaximumSize(new java.awt.Dimension(1231, 815));
        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 850));

        jLabel1.setBackground(new java.awt.Color(51, 51, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("INFORMACION DE REGISTRO:");
        jLabel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        nombreUR.setBackground(new java.awt.Color(51, 51, 255));
        nombreUR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nombreUR.setForeground(new java.awt.Color(51, 51, 255));
        nombreUR.setText("Nombre de usuario: ");
        nombreUR.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        contraseña.setBackground(new java.awt.Color(51, 51, 255));
        contraseña.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        contraseña.setForeground(new java.awt.Color(51, 51, 255));
        contraseña.setText("Contraseña: ");
        contraseña.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        nombreIZ.setBackground(new java.awt.Color(51, 51, 255));
        nombreIZ.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nombreIZ.setForeground(new java.awt.Color(51, 51, 255));
        nombreIZ.setText("Nombre(s) : ");
        nombreIZ.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        apellidosS.setBackground(new java.awt.Color(51, 51, 255));
        apellidosS.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        apellidosS.setForeground(new java.awt.Color(51, 51, 255));
        apellidosS.setText("Apellidos: ");
        apellidosS.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        fecha.setBackground(new java.awt.Color(51, 51, 255));
        fecha.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        fecha.setForeground(new java.awt.Color(51, 51, 255));
        fecha.setText("Fecha de nacimiento: ");
        fecha.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        generoo.setBackground(new java.awt.Color(51, 51, 255));
        generoo.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        generoo.setForeground(new java.awt.Color(255, 255, 255));
        generoo.setText("Genero: ");
        generoo.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        telefonoS.setBackground(new java.awt.Color(51, 51, 255));
        telefonoS.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        telefonoS.setForeground(new java.awt.Color(255, 255, 255));
        telefonoS.setText("Numero telefonico: ");
        telefonoS.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        direccionN.setBackground(new java.awt.Color(51, 51, 255));
        direccionN.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        direccionN.setForeground(new java.awt.Color(255, 255, 255));
        direccionN.setText("Correo:");
        direccionN.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        I.setBackground(new java.awt.Color(51, 51, 255));
        I.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        I.setForeground(new java.awt.Color(255, 255, 255));
        I.setText("Identificación");
        I.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        atras4.setBackground(new java.awt.Color(51, 51, 255));
        atras4.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        atras4.setText("Atras");
        atras4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                atras4ActionPerformed(evt);
            }
        });

        mensajeA.setBackground(new java.awt.Color(51, 51, 255));
        mensajeA.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        mensajeA.setForeground(new java.awt.Color(255, 255, 255));
        mensajeA.setText("Si desea realizar un nuevo formulario presione atras ");
        mensajeA.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        nUsuario.setBackground(new java.awt.Color(51, 51, 255));
        nUsuario.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nUsuario.setForeground(new java.awt.Color(255, 255, 255));
        nUsuario.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        nUsuario.setCaretColor(new java.awt.Color(255, 255, 255));
        nUsuario.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        nUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nUsuarioActionPerformed(evt);
            }
        });

        contraseñaR.setBackground(new java.awt.Color(51, 51, 255));
        contraseñaR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        contraseñaR.setForeground(new java.awt.Color(255, 255, 255));
        contraseñaR.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        contraseñaR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contraseñaRActionPerformed(evt);
            }
        });

        nombreDi.setBackground(new java.awt.Color(51, 51, 255));
        nombreDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nombreDi.setForeground(new java.awt.Color(255, 255, 255));
        nombreDi.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        nombreDi.setCaretColor(new java.awt.Color(255, 255, 255));
        nombreDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nombreDiActionPerformed(evt);
            }
        });

        apellidosDi.setBackground(new java.awt.Color(51, 51, 255));
        apellidosDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        apellidosDi.setForeground(new java.awt.Color(255, 255, 255));
        apellidosDi.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        apellidosDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apellidosDiActionPerformed(evt);
            }
        });

        calendario.setBackground(new java.awt.Color(51, 51, 255));
        calendario.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        calendario.setForeground(new java.awt.Color(255, 255, 255));
        calendario.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        calendario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calendarioActionPerformed(evt);
            }
        });

        identificacionDi.setBackground(new java.awt.Color(51, 51, 255));
        identificacionDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        identificacionDi.setForeground(new java.awt.Color(255, 255, 255));
        identificacionDi.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        identificacionDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                identificacionDiActionPerformed(evt);
            }
        });

        cgenero.setBackground(new java.awt.Color(51, 51, 255));
        cgenero.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        cgenero.setForeground(new java.awt.Color(255, 255, 255));
        cgenero.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        cgenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cgeneroActionPerformed(evt);
            }
        });

        correoDi.setBackground(new java.awt.Color(51, 51, 255));
        correoDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        correoDi.setForeground(new java.awt.Color(255, 255, 255));
        correoDi.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        correoDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                correoDiActionPerformed(evt);
            }
        });

        telefonoDi.setBackground(new java.awt.Color(51, 51, 255));
        telefonoDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        telefonoDi.setForeground(new java.awt.Color(255, 255, 255));
        telefonoDi.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        telefonoDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                telefonoDiActionPerformed(evt);
            }
        });

        CorreoR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        CorreoR.setText("Refrescar");
        CorreoR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CorreoRActionPerformed(evt);
            }
        });

        UsuarioR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        UsuarioR.setText("Refrescar");
        UsuarioR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UsuarioRActionPerformed(evt);
            }
        });

        ContraseñaR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        ContraseñaR.setText("Refrescar");
        ContraseñaR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ContraseñaRActionPerformed(evt);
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

        NacimientoR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        NacimientoR.setText("Refrescar");
        NacimientoR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NacimientoRActionPerformed(evt);
            }
        });

        GeneroR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        GeneroR.setText("Refrescar");
        GeneroR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GeneroRActionPerformed(evt);
            }
        });

        TelefonoR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        TelefonoR.setText("Refrescar");
        TelefonoR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TelefonoRActionPerformed(evt);
            }
        });

        DireccionR.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        DireccionR.setText("Refrescar");
        DireccionR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DireccionRActionPerformed(evt);
            }
        });

        nombreIZ1.setBackground(new java.awt.Color(51, 51, 255));
        nombreIZ1.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        nombreIZ1.setForeground(new java.awt.Color(51, 51, 255));
        nombreIZ1.setText("Edad");
        nombreIZ1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        edadDi.setBackground(new java.awt.Color(51, 51, 255));
        edadDi.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        edadDi.setForeground(new java.awt.Color(255, 255, 255));
        edadDi.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 255, 255)));
        edadDi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                edadDiActionPerformed(evt);
            }
        });

        btnRegistrar.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        btnRegistrar.setText("Crear cuenta");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        guardar.setFont(new java.awt.Font("Segoe UI Black", 3, 14)); // NOI18N
        guardar.setText("Iniciar seccion");
        guardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nombreUR)
                            .addComponent(contraseña)
                            .addComponent(nombreIZ)
                            .addComponent(apellidosS)
                            .addComponent(I))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(contraseñaR, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(35, 35, 35)
                                        .addComponent(CorreoR))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(identificacionDi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                            .addComponent(apellidosDi)
                                            .addComponent(nombreDi))
                                        .addGap(35, 35, 35)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(NombreR)
                                            .addComponent(ContraseñaR)
                                            .addComponent(ApellidoR, javax.swing.GroupLayout.Alignment.TRAILING))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(generoo)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(telefonoS)
                                            .addGap(37, 37, 37)
                                            .addComponent(telefonoDi, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel1Layout.createSequentialGroup()
                                            .addComponent(direccionN)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(correoDi, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(nUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(UsuarioR)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(fecha)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(calendario, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cgenero, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(75, 75, 75)
                                .addComponent(btnRegistrar)
                                .addGap(35, 35, 35)
                                .addComponent(guardar))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(mensajeA)
                        .addGap(141, 141, 141)
                        .addComponent(nombreIZ1)
                        .addGap(58, 58, 58)
                        .addComponent(edadDi, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(63, 63, 63)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(NacimientoR)
                    .addComponent(GeneroR)
                    .addComponent(TelefonoR)
                    .addComponent(DireccionR)
                    .addComponent(IdentificacionR))
                .addGap(207, 207, 207))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(287, 287, 287)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(69, 69, 69)
                .addComponent(atras4, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(98, 98, 98)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nombreUR, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UsuarioR)
                    .addComponent(fecha, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(calendario, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NacimientoR))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CorreoR)
                    .addComponent(generoo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cgenero, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(GeneroR)
                    .addComponent(contraseñaR, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contraseña, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ContraseñaR)
                    .addComponent(nombreIZ, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nombreDi, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(NombreR)
                            .addComponent(apellidosS, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(apellidosDi, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(telefonoS, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(telefonoDi, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(TelefonoR)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ApellidoR))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(I, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(identificacionDi, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(direccionN, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(DireccionR))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(correoDi, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(mensajeA, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nombreIZ1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(edadDi, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(IdentificacionR))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 77, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(atras4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRegistrar)
                    .addComponent(guardar))
                .addGap(686, 686, 686))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1312, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1247, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    //Busqueda que compara si el usuario que esta en la lista es el mismo que esta en la clase Registros 
    public boolean buscarUsuario(Registros dato){
        boolean encontrado=false;     
        for (int i=0;i<lista.size();i++){
                 if((lista.get(i).getNombreUsuario().equals(dato.getNombreUsuario()))) {
                   encontrado=true;
                 }
             }
      return encontrado;  
    }  
    
     //Busqueda que compara si el usuario que esta como parametro es el mismo que esta en la BD
    private boolean buscarUsuarioBaseD(String nombreUsuario) {  
        try {  
             //Inicia un bloque 'try' para manejar posibles excepciones (como errores de base de datos o conexión).
            java.sql.Connection connect = DriverManager.getConnection(url);  
             //Establece una conexión con la base de datos usando el DriverManager y la URL especificada en la variable 'url'. 
            PreparedStatement st = connect.prepareStatement("SELECT nombreUsuario FROM Persona WHERE nombreUsuario = ?");  
             //Crea una consulta SQL preparada que selecciona el campo nombreUsuario de la tabla Persona donde el 'nombreUsuario' coincide con el parámetro pasado.
             //El '?' es un marcador de parámetro que será reemplazado por el valor de 'nombreUsuario'.

            st.setString(1, nombreUsuario);             
            //Se reemplaza el marcador de parámetro '?' con el valor que se pasó al método.
            ResultSet rs = st.executeQuery();  
            // Ejecuta la consulta SQL. El resultado de la consulta se almacena en el objeto 
            boolean encontrado = rs.next();  
            // Si la consulta devuelve al menos una fila (es decir, si se encontró un usuario con el 'nombreUsuario' proporcionado), 'rs.next()' devolverá true.
            rs.close();  
            // Cierra el 'ResultSet' después de que se haya procesado, liberando recursos.
            st.close();  
            // Cierra el 'PreparedStatement' después de su uso, también liberando recursos.
            connect.close();  
            // Cierra la conexión con la base de datos, liberando los recursos asociados a la conexión.
            return encontrado;  
        } catch (SQLException e) {          
            JOptionPane.showMessageDialog(null, e.getMessage().toString());         
             return false;          
        }
    }

     //Busqueda que compara si el ID que esta en la lista es el mismo que esta en la clase Registros    
    public boolean buscarDato(Registros dato) {
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == dato.getId()) {
                encontrado = true;
                break; 
            }
        }    
        return encontrado;
    }
    //Busqueda que compara si el ID que esta como parametro es el mismo que esta en la BD   
    private boolean buscarIdBaseD(long id) {
        try {
            java.sql.Connection connect = DriverManager.getConnection(url);
            PreparedStatement st = connect.prepareStatement("SELECT id FROM Persona WHERE id = ?");
            st.setLong(1, id);
            ResultSet rs = st.executeQuery();
            boolean verdadero = rs.next();
            rs.close();
            st.close();
            connect.close();
            return verdadero;
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e.getMessage().toString());
                return false; 
            }    
       }    
    
     //Búsqueda que compara si el correo que está en la lista es el mismo que está en la clase Registros
    public boolean buscarCorreo(Registros dato) {
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getCorreo().equals(dato.getCorreo())) {
                encontrado = true;
                break;  // Sale del bucle en cuanto se encuentra un match
            }
        }
        return encontrado;
    }
    
        // Búsqueda que compara si el correo que está como parámetro es el mismo que está en la BD
        private boolean buscarCorreoBaseD(String correo) {
        try {
            java.sql.Connection connect = DriverManager.getConnection(url);
            // Consulta SQL para verificar si el correo existe en la base de datos
            PreparedStatement st = connect.prepareStatement("SELECT correo FROM Persona WHERE correo = ?");
            st.setString(1, correo);
            ResultSet rs = st.executeQuery();
            boolean encontrado = rs.next();  // Si la consulta devuelve algún resultado, encontrado será true
            rs.close();
            st.close();
            connect.close();
            return encontrado;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
       }

    private void atras4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_atras4ActionPerformed
              v3.setVisible(true);
        this.setVisible(false);

    }//GEN-LAST:event_atras4ActionPerformed

    private void nUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nUsuarioActionPerformed
      refrescar();
    }//GEN-LAST:event_nUsuarioActionPerformed

    private void contraseñaRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contraseñaRActionPerformed
      refrescar2();
    }//GEN-LAST:event_contraseñaRActionPerformed

    private void nombreDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nombreDiActionPerformed
             refrescar3();
    }//GEN-LAST:event_nombreDiActionPerformed

    private void apellidosDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apellidosDiActionPerformed
          refrescar4();
    }//GEN-LAST:event_apellidosDiActionPerformed

    private void calendarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calendarioActionPerformed
       refrescar7();
    }//GEN-LAST:event_calendarioActionPerformed

    private void identificacionDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_identificacionDiActionPerformed
       refresca5();
    }//GEN-LAST:event_identificacionDiActionPerformed

    private void cgeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cgeneroActionPerformed
        refrescar8();
    }//GEN-LAST:event_cgeneroActionPerformed

    private void correoDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_correoDiActionPerformed
        refrescar11();
    }//GEN-LAST:event_correoDiActionPerformed

    private void telefonoDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_telefonoDiActionPerformed
       refrescar10();
    }//GEN-LAST:event_telefonoDiActionPerformed
   
    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
       //Evento o metodo que carga la información apenas cargue la ventana
        nUsuario.setText(Datos.getNombreUsuario());
        contraseñaR.setText(Datos.getContraseña());
        nombreDi.setText(Datos.getNombre());
        apellidosDi.setText(Datos.getApellidos());
        long identificacion = Datos.getIdentificacion();
       identificacionDi.setText(String.valueOf(identificacion));
       
      Date fechaSeleccionada = Datos.getFechaSeleccionada();
       SimpleDateFormat fecha = new SimpleDateFormat("dd/MM/yyyy");
       String fechaFormateada = (fechaSeleccionada != null) ? fecha.format(fechaSeleccionada) : "";
       calendario.setText(fechaFormateada);
       cgenero.setText(Datos.getGenero());
       long telefono= Datos.getTelefono();       
       telefonoDi.setText(String.valueOf(telefono));
       int edad= Datos.getEdad();
       edadDi.setText(String.valueOf(edad));
       correoDi.setText(Datos.getCorreo());
       
    }//GEN-LAST:event_formWindowActivated

    private void DireccionRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DireccionRActionPerformed
    refrescar11();       
    }//GEN-LAST:event_DireccionRActionPerformed

    private void edadDiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_edadDiActionPerformed
    refrescar6();
    }//GEN-LAST:event_edadDiActionPerformed

    private void CorreoRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CorreoRActionPerformed
    refrescar2();     
    }//GEN-LAST:event_CorreoRActionPerformed

    private void ContraseñaRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ContraseñaRActionPerformed
     refrescar3();   
    }//GEN-LAST:event_ContraseñaRActionPerformed

    private void NombreRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreRActionPerformed
    refrescar4();
    }//GEN-LAST:event_NombreRActionPerformed

    private void ApellidoRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ApellidoRActionPerformed
     refresca5();
    }//GEN-LAST:event_ApellidoRActionPerformed

    private void IdentificacionRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IdentificacionRActionPerformed
    refrescar6();     
    }//GEN-LAST:event_IdentificacionRActionPerformed

    private void NacimientoRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NacimientoRActionPerformed
    refrescar7();    
    }//GEN-LAST:event_NacimientoRActionPerformed

    private void GeneroRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GeneroRActionPerformed
    refrescar8();      
    }//GEN-LAST:event_GeneroRActionPerformed

    private void TelefonoRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TelefonoRActionPerformed
    refrescar10();       
    }//GEN-LAST:event_TelefonoRActionPerformed

    private void UsuarioRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UsuarioRActionPerformed
    refrescar();      
    }//GEN-LAST:event_UsuarioRActionPerformed

    private void guardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarActionPerformed
                v5.setV4(registro.this);
                v5.setVisible(true);
                this.setVisible(false);
    }//GEN-LAST:event_guardarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed

        String nombre = Validaciones.Cadena(this.nombreDi.getText(), "nombre");
            if (nombre.equals("-1")) return;

            String apellido = Validaciones.Cadena(this.apellidosDi.getText(), "apellido");
            if (apellido.equals("-1")) return;

            long identificacion = Validaciones.Identificacion(this.identificacionDi.getText(), "identificación");
            if (identificacion == -1) return;

            String genero = Validaciones.Cadena(this.cgenero.getText(), "género");
            if (genero.equals("-1")) return;

            int edad = Validaciones.Entero(this.edadDi.getText(), "edad");
            if (edad == -1) return;

            long telefono = Validaciones.Telefono(this.telefonoDi.getText(), "teléfono");
            if (telefono == -1) return;

            String correoA = Validaciones.Correo(this.correoDi.getText(), "correo");
            if (correoA.equals("-1")) return;

          String nombreUsuario = this.nUsuario.getText();
            String contraseña = this.contraseñaR.getText();

                if (connect == null) {
                    JOptionPane.showMessageDialog(null, "No estás conectado a la base de datos", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    if (connect.isClosed()) {
                        JOptionPane.showMessageDialog(null, "La conexión a la base de datos está cerrada", "Cerrar", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "Error al verificar el estado de la conexión", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }       
                
                if (buscarUsuarioBaseD(nombreUsuario)) {
                    JOptionPane.showMessageDialog(null, "El nombre de usuario ya existe en la base de datos, "
                            + "\n por favor elegir otro nombre de usuario", "Registro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
               if (buscarIdBaseD(identificacion)){
                    JOptionPane.showMessageDialog(null, "El ID ya existe en la base de datos, "
                            + "\n por favor elegir otro ID", "Registro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
               
               if (buscarCorreoBaseD(correoA)){
                    JOptionPane.showMessageDialog(null, "El correo ya existe en la base de datos, "
                            + "\n por favor elegir otro correo", "Registro", JOptionPane.ERROR_MESSAGE);
                    return;
                }


          Registros registro = new Registros(nombre, apellido,identificacion, genero, edad, telefono, nombreUsuario, contraseña, correoA);
          
            if (!lista.isEmpty()) {  
              // Verifica si la lista no está vacía antes de continuar con la validación de datos.
                if (buscarDato(registro)) {  
                    // Verifica si el ID ya existe en la lista.
                    JOptionPane.showMessageDialog(null, "El registro que desea ingresar ya existe para esa persona, "
                            + "\n por favor revisar los datos", "Registro", JOptionPane.ERROR_MESSAGE);
                    return;  
                } else if (buscarUsuario(registro)) {  
                    // Verifica si el nombre de usuario ya existe en la lista.
                    JOptionPane.showMessageDialog(null, "El nombre de usuario ya existe en la lista local, "
                            + "\n por favor elegir otro nombre de usuario", "Registro", JOptionPane.ERROR_MESSAGE);
                } else if (buscarCorreo(registro)) {  
                    // Verifica si el nombre de usuario ya existe en la lista.
                    JOptionPane.showMessageDialog(null, "El correo de usuario ya existe en la lista local, "
                            + "\n por favor elegir otro correo", "Registro", JOptionPane.ERROR_MESSAGE);
                    return;  
                } else {  
                    // Si no se encuentra ninguna coincidencia, agrega el registro a la lista.
                    lista.add(registro);
                    JOptionPane.showMessageDialog(null, "Usuario Registrado con éxito", "Registro", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {  
                // Si la lista está vacía, simplemente agrega el registro.
                lista.add(registro);
                JOptionPane.showMessageDialog(null, "Usuario registrado con éxito", "Registro", JOptionPane.INFORMATION_MESSAGE);
            }

            // Crea un array para almacenar los datos del usuario.
            String fila[] = new String[9];
            fila[0] = this.nombreDi.getText();  
            fila[1] = this.apellidosDi.getText();  
            fila[2] = this.identificacionDi.getText();  
            fila[3] = this.cgenero.getText();  
            fila[4] = this.edadDi.getText();  
            fila[5] = this.telefonoDi.getText();  
            fila[6] = this.nUsuario.getText();  
            fila[7] = this.contraseñaR.getText();  
            fila[8] = this.correoDi.getText();  

            modelo.addRow(fila);  
            // Agrega una nueva fila a la tabla con los datos del usuario.

            try {  
                PreparedStatement st = connect.prepareStatement("INSERT INTO Persona (nombre, apellido, id, genero, edad, telefono, nombreUsuario, contraseña, correo) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");           
                // Establece los valores de los parámetros en la consulta SQL.
                st.setString(1, nombre);  
                st.setString(2, apellido);  
                st.setLong(3, identificacion);  
                st.setString(4, genero);  
                st.setInt(5, edad);  
                st.setLong(6, telefono);  
                st.setString(7, nombreUsuario);  
                st.setString(8, contraseña);  
                st.setString(9, correoA);  
                // Ejecuta la sentencia SQL para insertar el nuevo registro en la base de datos.
                st.executeUpdate();  
                 // Cierra la sentencia preparada.
                st.close();             
                    } catch (SQLException e) {  
                     JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);  
                    // Muestra un mensaje de error si ocurre una excepción en la ejecución de la consulta SQL.
            }

    
    }//GEN-LAST:event_btnRegistrarActionPerformed
   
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
            java.util.logging.Logger.getLogger(registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(registro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new registro().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ApellidoR;
    private javax.swing.JButton ContraseñaR;
    private javax.swing.JButton CorreoR;
    private javax.swing.JButton DireccionR;
    private javax.swing.JButton GeneroR;
    private javax.swing.JLabel I;
    private javax.swing.JButton IdentificacionR;
    private javax.swing.JButton NacimientoR;
    private javax.swing.JButton NombreR;
    private javax.swing.JButton TelefonoR;
    private javax.swing.JButton UsuarioR;
    public static javax.swing.JTextField apellidosDi;
    private javax.swing.JLabel apellidosS;
    private javax.swing.JButton atras4;
    private javax.swing.JButton btnRegistrar;
    public static javax.swing.JTextField calendario;
    public static javax.swing.JTextField cgenero;
    private javax.swing.JLabel contraseña;
    public static javax.swing.JTextField contraseñaR;
    public static javax.swing.JTextField correoDi;
    private javax.swing.JLabel direccionN;
    public static javax.swing.JTextField edadDi;
    private javax.swing.JLabel fecha;
    private javax.swing.JLabel generoo;
    private javax.swing.JButton guardar;
    public static javax.swing.JTextField identificacionDi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel mensajeA;
    public static javax.swing.JTextField nUsuario;
    public static javax.swing.JTextField nombreDi;
    private javax.swing.JLabel nombreIZ;
    private javax.swing.JLabel nombreIZ1;
    private javax.swing.JLabel nombreUR;
    public static javax.swing.JTextField telefonoDi;
    private javax.swing.JLabel telefonoS;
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
       
       public void conectar() {
          try {
            connect=DriverManager.getConnection(url);

          } catch (Exception e) {
            JOptionPane.showMessageDialog(null,e.getMessage().toString());
           }       
       }
}
       class FondoPanel extends JPanel  {
        private Image imagenFondo;

        @Override
        public void paint (Graphics g) {
         imagenFondo= new ImageIcon(getClass().getResource("/imagenes/fr.png")).getImage();
         g.drawImage(imagenFondo, 0,0,getWidth(),getHeight(),this);
         setOpaque(false);
         super.paint(g);
        }
}


