package Presentacion;

import Model.Sesion;
import Model.Usuario;
import Service.AuthService;
import javax.swing.JOptionPane;

public class frmInicioSesion extends javax.swing.JFrame {

    private AuthService authService = new AuthService();

    public frmInicioSesion() {
        setUndecorated(true);
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        lblContrasena = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        btnSalir = new javax.swing.JButton();
        txtUsuario = new javax.swing.JTextField();
        txtContrasena = new javax.swing.JPasswordField();
        btnIngresar = new javax.swing.JButton();
        pnlInferior = new javax.swing.JPanel();
        lblInicio1 = new javax.swing.JLabel();
        lblInicio = new javax.swing.JLabel();
        pnlInferior1 = new javax.swing.JPanel();
        pnlInferior2 = new javax.swing.JPanel();
        lblInicio2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlFondo.setBackground(new java.awt.Color(23, 25, 40));
        pnlFondo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblContrasena.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblContrasena.setForeground(new java.awt.Color(255, 255, 255));
        lblContrasena.setText("Contrasena:");
        pnlFondo.add(lblContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 170, -1, -1));

        lblUsuario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblUsuario.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuario.setText("Usuario:");
        pnlFondo.add(lblUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 100, -1, 30));

        btnSalir.setBackground(new java.awt.Color(204, 0, 51));
        btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(255, 255, 255));
        btnSalir.setText("X");
        btnSalir.setBorder(null);
        btnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSalir.setFocusPainted(false);
        btnSalir.setFocusable(false);
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        pnlFondo.add(btnSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 0, 30, 30));

        txtUsuario.setBackground(new java.awt.Color(59, 64, 91));
        txtUsuario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtUsuario.setForeground(new java.awt.Color(255, 255, 255));
        txtUsuario.setBorder(null);
        txtUsuario.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlFondo.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 100, 160, 30));

        txtContrasena.setBackground(new java.awt.Color(59, 64, 91));
        txtContrasena.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtContrasena.setForeground(new java.awt.Color(255, 255, 255));
        txtContrasena.setBorder(null);
        txtContrasena.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlFondo.add(txtContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 170, 160, 30));

        btnIngresar.setBackground(new java.awt.Color(114, 93, 214));
        btnIngresar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnIngresar.setForeground(new java.awt.Color(255, 255, 255));
        btnIngresar.setText("Ingresar");
        btnIngresar.setBorder(null);
        btnIngresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setFocusable(false);
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        pnlFondo.add(btnIngresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 240, 250, 40));

        pnlInferior.setBackground(new java.awt.Color(37, 40, 55));

        lblInicio1.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        lblInicio1.setForeground(new java.awt.Color(255, 255, 255));
        lblInicio1.setText("Inicio de sesión");

        javax.swing.GroupLayout pnlInferiorLayout = new javax.swing.GroupLayout(pnlInferior);
        pnlInferior.setLayout(pnlInferiorLayout);
        pnlInferiorLayout.setHorizontalGroup(
            pnlInferiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInferiorLayout.createSequentialGroup()
                .addContainerGap(183, Short.MAX_VALUE)
                .addComponent(lblInicio1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(137, 137, 137))
        );
        pnlInferiorLayout.setVerticalGroup(
            pnlInferiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblInicio1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pnlFondo.add(pnlInferior, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 450, 30));

        lblInicio.setFont(new java.awt.Font("Source Code Pro", 1, 8)); // NOI18N
        lblInicio.setForeground(new java.awt.Color(255, 255, 255));
        lblInicio.setText("Desarrollado por phoenix devs");
        pnlFondo.add(lblInicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 280, 210, 40));

        pnlInferior1.setBackground(new java.awt.Color(48, 51, 70));

        javax.swing.GroupLayout pnlInferior1Layout = new javax.swing.GroupLayout(pnlInferior1);
        pnlInferior1.setLayout(pnlInferior1Layout);
        pnlInferior1Layout.setHorizontalGroup(
            pnlInferior1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 460, Short.MAX_VALUE)
        );
        pnlInferior1Layout.setVerticalGroup(
            pnlInferior1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 20, Short.MAX_VALUE)
        );

        pnlFondo.add(pnlInferior1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 310, 460, 20));

        pnlInferior2.setBackground(new java.awt.Color(37, 40, 55));

        lblInicio2.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        lblInicio2.setForeground(new java.awt.Color(255, 255, 255));
        lblInicio2.setText("BiblioDesk");

        javax.swing.GroupLayout pnlInferior2Layout = new javax.swing.GroupLayout(pnlInferior2);
        pnlInferior2.setLayout(pnlInferior2Layout);
        pnlInferior2Layout.setHorizontalGroup(
            pnlInferior2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInferior2Layout.createSequentialGroup()
                .addContainerGap(284, Short.MAX_VALUE)
                .addComponent(lblInicio2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlInferior2Layout.setVerticalGroup(
            pnlInferior2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior2Layout.createSequentialGroup()
                .addComponent(lblInicio2)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pnlFondo.add(pnlInferior2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 420, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlFondo, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed
        try {

            String usuarioIngresado = txtUsuario.getText().trim();
            String contraIngresada
              = String.valueOf(txtContrasena.getPassword());

            if (usuarioIngresado.isEmpty() || contraIngresada.isEmpty()) {

                throw new IllegalArgumentException(
                  "Debe ingresar usuario y contraseña."
                );
            }

            // USUARIO ADMINISTRADOR FIJO - SOLO PARA PRUEBAS
            if (usuarioIngresado.equals("admin")
              && contraIngresada.equals("admin123")) {

                JOptionPane.showMessageDialog(
                  this,
                  "Bienvenido administrador"
                );

                abrirPantallaPrincipal();
                return;
            }

            // LOGIN POR BASE DE DATOS
            Usuario usuario = authService.iniciarSesion(
              usuarioIngresado,
              contraIngresada
            );

            Sesion.usuarioActual = usuario;

            JOptionPane.showMessageDialog(
              this,
              "Bienvenido " + usuario.getNombre()
            );

            abrirPantallaPrincipal();

        } catch (Exception ex) {

            Util.ErrorHandler.manejar(this, ex);
        }
    }

    {
    }//GEN-LAST:event_btnIngresarActionPerformed

    //metodo para abrir la PantallaPrincipal
    public void abrirPantallaPrincipal() {
        frmPrincipal pantallaPrincipal = new frmPrincipal();//objeto
        pantallaPrincipal.setVisible(true);//se hace visible
        pantallaPrincipal.setLocationRelativeTo(null);//la centramos
        this.hide();//ocultamos el login
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JLabel lblInicio;
    private javax.swing.JLabel lblInicio1;
    private javax.swing.JLabel lblInicio2;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JPanel pnlInferior;
    private javax.swing.JPanel pnlInferior1;
    private javax.swing.JPanel pnlInferior2;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
