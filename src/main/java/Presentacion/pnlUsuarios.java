package Presentacion;

import Model.Usuario;
import Service.UsuarioService;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class pnlUsuarios extends javax.swing.JPanel {

    private UsuarioService usuarioService = new UsuarioService();

    public pnlUsuarios() {
        initComponents();
        cargarTabla();
        tblUsuarios.getTableHeader().setBackground(new Color(80, 67, 158));
        tblUsuarios.getTableHeader().setForeground(new Color(245, 247, 250));
    }

    private void buscarUsuarios() {

        try {

            String cedula = txtCedulaFilter.getText().trim();
            String nombre = txtNombreFilter.getText().trim();

            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Cédula");
            modelo.addColumn("Nombre");
            modelo.addColumn("Primer apellido");
            modelo.addColumn("Segundo apellido");
            modelo.addColumn("Usuario");
            modelo.addColumn("Estado");

            // Ambos campos vacíos
            if (cedula.isEmpty() && nombre.isEmpty()) {

                cargarTabla();
                return;
            }

            // Buscar por cédula
            if (!cedula.isEmpty() && nombre.isEmpty()) {

                for (Usuario u : usuarioService.filtrarPorCedula(cedula)) {

                    agregarFila(modelo, u);
                }
            } // Buscar por nombre
            else if (cedula.isEmpty() && !nombre.isEmpty()) {

                for (Usuario u : usuarioService.filtrarPorNombre(nombre)) {

                    agregarFila(modelo, u);
                }
            } // Buscar por ambos
            else {

                for (Usuario u : usuarioService.filtrarPorCedula(cedula)) {

                    if (u.getNombre()
                      .toLowerCase()
                      .contains(nombre.toLowerCase())) {

                        agregarFila(modelo, u);
                    }
                }
            }

            tblUsuarios.setModel(modelo);

        } catch (Exception ex) {

            Util.ErrorHandler.manejar(this, ex);
        }
    }

    private void agregarFila(DefaultTableModel modelo, Usuario u) {

        modelo.addRow(new Object[]{
            u.getCedula(),
            u.getNombre(),
            u.getPrimerApellido(),
            u.getSegundoApellido(),
            u.getUsuario(),
            u.getEstado()
        });
    }

    @SuppressWarnings("unchecked")


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlPrincipal = new javax.swing.JPanel();
        btnEditar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        lblUsuarios = new javax.swing.JLabel();
        txtSegundoApellido = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtPrimerApellido = new javax.swing.JTextField();
        lblSegundoApellido = new javax.swing.JLabel();
        lblCedula = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblPrimerApellido = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        lblUsuario = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JPasswordField();
        cmbEstado = new javax.swing.JComboBox<>();
        lblContrasena1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblNombreFiltro = new javax.swing.JLabel();
        txtCedulaFilter = new javax.swing.JTextField();
        txtNombreFilter = new javax.swing.JTextField();
        lblCedulaFiltro1 = new javax.swing.JLabel();
        btnFiltrar = new javax.swing.JButton();
        txtCedula = new javax.swing.JTextField();
        lblCedula1 = new javax.swing.JLabel();

        pnlPrincipal.setBackground(new java.awt.Color(23, 25, 40));
        pnlPrincipal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnEditar.setBackground(new java.awt.Color(58, 39, 154));
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setText("Editar");
        btnEditar.setBorder(null);
        btnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEditar.setFocusPainted(false);
        btnEditar.setFocusable(false);
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });
        pnlPrincipal.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 530, 70, 30));

        btnLimpiar.setBackground(new java.awt.Color(114, 93, 214));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setBorder(null);
        btnLimpiar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setFocusable(false);
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        pnlPrincipal.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 90, 170, 50));

        btnEliminar.setBackground(new java.awt.Color(153, 0, 51));
        btnEliminar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.setBorder(null);
        btnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEliminar.setFocusPainted(false);
        btnEliminar.setFocusable(false);
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        pnlPrincipal.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 530, 70, 30));

        btnAgregar.setBackground(new java.awt.Color(114, 93, 214));
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Agregar");
        btnAgregar.setBorder(null);
        btnAgregar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnAgregar.setFocusPainted(false);
        btnAgregar.setFocusable(false);
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        pnlPrincipal.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 490, 160, 30));

        tblUsuarios.setBackground(new java.awt.Color(38, 41, 56));
        tblUsuarios.setForeground(new java.awt.Color(255, 255, 255));
        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblUsuarios.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblUsuarios.setGridColor(new java.awt.Color(48, 51, 70));
        tblUsuarios.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblUsuarios.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblUsuariosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblUsuarios);

        pnlPrincipal.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 610, 420));

        lblUsuarios.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblUsuarios.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuarios.setText("Mantenimiento usuarios");
        pnlPrincipal.add(lblUsuarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 210, -1));

        txtSegundoApellido.setBackground(new java.awt.Color(48, 51, 70));
        txtSegundoApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtSegundoApellido.setBorder(null);
        txtSegundoApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtSegundoApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 310, 160, -1));

        txtNombre.setBackground(new java.awt.Color(48, 51, 70));
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(null);
        txtNombre.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 210, 160, -1));

        txtPrimerApellido.setBackground(new java.awt.Color(48, 51, 70));
        txtPrimerApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtPrimerApellido.setBorder(null);
        txtPrimerApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtPrimerApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 260, 160, -1));

        lblSegundoApellido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSegundoApellido.setForeground(new java.awt.Color(255, 255, 255));
        lblSegundoApellido.setText("Segundo apellido:");
        pnlPrincipal.add(lblSegundoApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 290, 130, -1));

        lblCedula.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCedula.setForeground(new java.awt.Color(255, 255, 255));
        lblCedula.setText("Cedula:");
        pnlPrincipal.add(lblCedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 140, 60, -1));

        lblNombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre:");
        pnlPrincipal.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 190, 60, -1));

        lblPrimerApellido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPrimerApellido.setForeground(new java.awt.Color(255, 255, 255));
        lblPrimerApellido.setText("Primer apellido:");
        pnlPrincipal.add(lblPrimerApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 240, 110, -1));

        txtUsuario.setBackground(new java.awt.Color(48, 51, 70));
        txtUsuario.setForeground(new java.awt.Color(255, 255, 255));
        txtUsuario.setBorder(null);
        txtUsuario.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 360, 160, -1));

        lblEstado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEstado.setForeground(new java.awt.Color(255, 255, 255));
        lblEstado.setText("Estado:");
        pnlPrincipal.add(lblEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 440, 130, -1));

        lblUsuario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblUsuario.setForeground(new java.awt.Color(255, 255, 255));
        lblUsuario.setText("Usuario:");
        pnlPrincipal.add(lblUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 340, 130, -1));

        txtContrasena.setBackground(new java.awt.Color(48, 51, 70));
        txtContrasena.setForeground(new java.awt.Color(255, 255, 255));
        txtContrasena.setBorder(null);
        txtContrasena.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 410, 160, -1));

        cmbEstado.setBackground(new java.awt.Color(48, 51, 70));
        cmbEstado.setForeground(new java.awt.Color(255, 255, 255));
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));
        cmbEstado.setBorder(null);
        pnlPrincipal.add(cmbEstado, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 460, 160, -1));

        lblContrasena1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblContrasena1.setForeground(new java.awt.Color(255, 255, 255));
        lblContrasena1.setText("Contraseña:");
        pnlPrincipal.add(lblContrasena1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 390, 130, -1));

        jPanel1.setBackground(new java.awt.Color(59, 64, 91));

        lblNombreFiltro.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombreFiltro.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreFiltro.setText("Nombre:");

        txtCedulaFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtCedulaFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtCedulaFilter.setBorder(null);
        txtCedulaFilter.setCaretColor(new java.awt.Color(255, 255, 255));

        txtNombreFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtNombreFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtNombreFilter.setBorder(null);
        txtNombreFilter.setCaretColor(new java.awt.Color(255, 255, 255));

        lblCedulaFiltro1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCedulaFiltro1.setForeground(new java.awt.Color(255, 255, 255));
        lblCedulaFiltro1.setText("Cedula:");

        btnFiltrar.setBackground(new java.awt.Color(114, 93, 214));
        btnFiltrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnFiltrar.setForeground(new java.awt.Color(255, 255, 255));
        btnFiltrar.setText("Filtrar");
        btnFiltrar.setBorder(null);
        btnFiltrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnFiltrar.setFocusPainted(false);
        btnFiltrar.setFocusable(false);
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCedulaFiltro1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCedulaFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblNombreFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombreFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(183, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreFiltro)
                    .addComponent(txtCedulaFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombreFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar)
                    .addComponent(lblCedulaFiltro1))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pnlPrincipal.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 610, 50));

        txtCedula.setBackground(new java.awt.Color(48, 51, 70));
        txtCedula.setForeground(new java.awt.Color(255, 255, 255));
        txtCedula.setBorder(null);
        txtCedula.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtCedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 160, 160, -1));

        lblCedula1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCedula1.setForeground(new java.awt.Color(255, 255, 255));
        lblCedula1.setText("Cedula:");
        pnlPrincipal.add(lblCedula1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 140, 60, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void limpiarCampos() {
        // Limpiar campos del formulario
        txtCedula.setText("");
        txtNombre.setText("");
        txtPrimerApellido.setText("");
        txtSegundoApellido.setText("");
        txtUsuario.setText("");
        txtContrasena.setText("");

        txtCedulaFilter.setText("");
        txtNombreFilter.setText("");

        cmbEstado.setSelectedIndex(0);

        cargarTabla();

        txtCedulaFilter.requestFocus();
    }

    private void cargarTabla() {

        try {

            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Cédula");
            modelo.addColumn("Nombre");
            modelo.addColumn("Primer apellido");
            modelo.addColumn("Segundo apellido");
            modelo.addColumn("Usuario");
            modelo.addColumn("Estado");

            for (Usuario u : usuarioService.listarUsuarios()) {

                modelo.addRow(new Object[]{
                    u.getCedula(),
                    u.getNombre(),
                    u.getPrimerApellido(),
                    u.getSegundoApellido(),
                    u.getUsuario(),
                    u.getEstado()
                });
            }

            tblUsuarios.setModel(modelo);
        } catch (Exception ex) {

            Util.ErrorHandler.manejar(this, ex);
        }
    }
    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {
            Usuario usuario = new Usuario();

            String cedula = txtCedula.getText().trim();

            if (cedula.isEmpty()) {
                JOptionPane.showMessageDialog(
                  this,
                  "La cédula es obligatoria.",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                txtCedula.requestFocus();
                return;
            }

            usuario.setCedula(cedula);
            usuario.setNombre(txtNombre.getText().trim());
            usuario.setPrimerApellido(txtPrimerApellido.getText().trim());
            usuario.setSegundoApellido(txtSegundoApellido.getText().trim());
            usuario.setUsuario(txtUsuario.getText().trim());
            usuario.setContrasena(String.valueOf(txtContrasena.getPassword()));
            usuario.setEstado(cmbEstado.getSelectedItem().toString());

            usuarioService.registrarUsuario(usuario);

            JOptionPane.showMessageDialog(
              this,
              "Usuario registrado correctamente.",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();
            cargarTabla();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
              this,
              ex.getMessage(),
              "Advertencia",
              JOptionPane.WARNING_MESSAGE
            );
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        try {
            String cedula = txtCedula.getText().trim();

            if (cedula.isEmpty()) {
                JOptionPane.showMessageDialog(
                  this,
                  "Seleccione un usuario de la tabla para editar.",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            String nombre = txtNombre.getText().trim();
            String primerApellido = txtPrimerApellido.getText().trim();
            String segundoApellido = txtSegundoApellido.getText().trim();
            String nombreUsuario = txtUsuario.getText().trim();

            if (nombre.isEmpty() || primerApellido.isEmpty() || nombreUsuario.isEmpty()) {
                JOptionPane.showMessageDialog(
                  this,
                  "Los campos Nombre, Primer Apellido y Usuario son obligatorios.",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Buscar el usuario actual
            Usuario usuarioOriginal = usuarioService.buscarUsuario(cedula);

            if (usuarioOriginal == null) {
                JOptionPane.showMessageDialog(
                  this,
                  "No se encontró el usuario.",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            Usuario usuario = new Usuario();

            usuario.setCedula(cedula);
            usuario.setNombre(nombre);
            usuario.setPrimerApellido(primerApellido);
            usuario.setSegundoApellido(segundoApellido);
            usuario.setUsuario(nombreUsuario);
            usuario.setEstado(cmbEstado.getSelectedItem().toString());

            // Si no escribe una contraseña nueva,
            // conserva la contraseña existente.
            String contrasena = String.valueOf(txtContrasena.getPassword()).trim();

            if (contrasena.isEmpty()) {
                usuario.setContrasena(usuarioOriginal.getContrasena());
            } else {
                usuario.setContrasena(contrasena);
            }

            usuarioService.actualizarUsuario(usuario);

            JOptionPane.showMessageDialog(
              this,
              "Usuario actualizado correctamente.",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();
            cargarTabla();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
              this,
              "Ocurrió un error al actualizar: " + ex.getMessage(),
              "Error",
              JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            int fila = tblUsuarios.getSelectedRow();

            if (fila < 0) {
                JOptionPane.showMessageDialog(
                  this,
                  "Seleccione un usuario de la tabla para eliminar.",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            String cedula = tblUsuarios.getValueAt(fila, 0).toString();
            String nombre = tblUsuarios.getValueAt(fila, 1).toString();

            int respuesta = JOptionPane.showConfirmDialog(
              this,
              "¿Realmente desea eliminar al usuario \"" + nombre + "\"?",
              "Confirmar eliminación",
              JOptionPane.YES_NO_OPTION,
              JOptionPane.WARNING_MESSAGE
            );

            if (respuesta == JOptionPane.YES_OPTION) {
                usuarioService.eliminarUsuario(cedula);

                JOptionPane.showMessageDialog(
                  this,
                  "Usuario eliminado correctamente.",
                  "Éxito",
                  JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
                cargarTabla();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void tblUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblUsuariosMouseClicked
        try {
            int fila = tblUsuarios.getSelectedRow();

            if (fila < 0) {
                return;
            }

            String cedula = tblUsuarios.getValueAt(fila, 0).toString();

            Usuario usuario = usuarioService.buscarUsuario(cedula);

            if (usuario != null) {
                txtCedula.setText(usuario.getCedula());
                txtNombre.setText(usuario.getNombre());
                txtPrimerApellido.setText(usuario.getPrimerApellido());
                txtSegundoApellido.setText(usuario.getSegundoApellido());
                txtUsuario.setText(usuario.getUsuario());

                txtContrasena.setText(usuario.getContrasena());

                cmbEstado.setSelectedItem(usuario.getEstado());
            }

        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_tblUsuariosMouseClicked

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        buscarUsuarios();
    }//GEN-LAST:event_btnFiltrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCedula;
    private javax.swing.JLabel lblCedula1;
    private javax.swing.JLabel lblCedulaFiltro1;
    private javax.swing.JLabel lblContrasena1;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNombreFiltro;
    private javax.swing.JLabel lblPrimerApellido;
    private javax.swing.JLabel lblSegundoApellido;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblUsuarios;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtCedulaFilter;
    private javax.swing.JPasswordField txtContrasena;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreFilter;
    private javax.swing.JTextField txtPrimerApellido;
    private javax.swing.JTextField txtSegundoApellido;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
