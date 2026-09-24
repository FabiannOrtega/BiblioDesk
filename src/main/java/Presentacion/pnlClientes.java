package Presentacion;

import Model.Cliente;
import Service.ClienteService;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class pnlClientes extends javax.swing.JPanel {

    private ClienteService clienteService = new ClienteService();

    public pnlClientes() {
        initComponents();

        tblClientes.getTableHeader().setBackground(
          new Color(80, 67, 158)
        );

        tblClientes.getTableHeader().setForeground(
          new Color(245, 247, 250)
        );

        cargarTabla();
    }

    private void limpiarCampos() {
        // Campos del cliente
        txtCedula.setText("");
        txtNombre.setText("");
        txtPrimerApellido.setText("");
        txtSegundoApellido.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");

        // Campos del filtro
        txtCedulaFilter.setText("");
        txtNombreFilter.setText("");

        // Volver a mostrar todos los clientes
        cargarTabla();

        // Enfocar el primer campo
        txtCedula.requestFocus();
    }

    private void cargarTabla() {
        try {
            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Cédula");
            modelo.addColumn("Nombre");
            modelo.addColumn("1er apellido");
            modelo.addColumn("2do apellido");
            modelo.addColumn("Teléfono");
            modelo.addColumn("Correo");
            modelo.addColumn("Dirección");
            modelo.addColumn("Estado");

            for (Cliente c : clienteService.listarClientes()) {

                modelo.addRow(new Object[]{
                    c.getCedula(),
                    c.getNombre(),
                    c.getPrimerApellido(),
                    c.getSegundoApellido(),
                    c.getTelefono(),
                    c.getCorreo(),
                    c.getDireccion(),
                    c.getEstado()
                });
            }
            tblClientes.setModel(modelo);
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBackground = new javax.swing.JPanel();
        btnEditar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        lblMantenimiento = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        txtCedula = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtPrimerApellido = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblPrimerApellido = new javax.swing.JLabel();
        txtSegundoApellido = new javax.swing.JTextField();
        lblSegundoApellido = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblDireccion = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblNombreFiltro = new javax.swing.JLabel();
        txtCedulaFilter = new javax.swing.JTextField();
        txtNombreFilter = new javax.swing.JTextField();
        lblCedulaFiltro1 = new javax.swing.JLabel();
        btnFiltrar = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();

        pnlBackground.setBackground(new java.awt.Color(23, 25, 40));
        pnlBackground.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        pnlBackground.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 530, 70, 30));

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
        pnlBackground.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 90, 170, 50));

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
        pnlBackground.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 530, 70, 30));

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
        pnlBackground.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 490, 160, 30));

        tblClientes.setAutoCreateRowSorter(true);
        tblClientes.setBackground(new java.awt.Color(37, 40, 55));
        tblClientes.setFont(new java.awt.Font("Lucida Sans Unicode", 0, 12)); // NOI18N
        tblClientes.setForeground(new java.awt.Color(255, 255, 255));
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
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
        tblClientes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblClientes.setGridColor(new java.awt.Color(48, 51, 70));
        tblClientes.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblClientes.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblClientesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblClientes);

        pnlBackground.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 610, 420));

        lblMantenimiento.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMantenimiento.setForeground(new java.awt.Color(255, 255, 255));
        lblMantenimiento.setText("Mantenimiento clientes");
        pnlBackground.add(lblMantenimiento, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 210, -1));

        txtDireccion.setBackground(new java.awt.Color(48, 51, 70));
        txtDireccion.setForeground(new java.awt.Color(255, 255, 255));
        txtDireccion.setBorder(null);
        txtDireccion.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 460, 160, -1));

        txtCedula.setBackground(new java.awt.Color(48, 51, 70));
        txtCedula.setForeground(new java.awt.Color(255, 255, 255));
        txtCedula.setBorder(null);
        txtCedula.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtCedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 160, 160, -1));

        txtNombre.setBackground(new java.awt.Color(48, 51, 70));
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(null);
        txtNombre.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 210, 160, -1));

        txtPrimerApellido.setBackground(new java.awt.Color(48, 51, 70));
        txtPrimerApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtPrimerApellido.setBorder(null);
        txtPrimerApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtPrimerApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 260, 160, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Cedula:");
        pnlBackground.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 140, 60, -1));

        lblNombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre:");
        pnlBackground.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 190, 60, -1));

        lblPrimerApellido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPrimerApellido.setForeground(new java.awt.Color(255, 255, 255));
        lblPrimerApellido.setText("Primer apellido:");
        pnlBackground.add(lblPrimerApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 240, 110, -1));

        txtSegundoApellido.setBackground(new java.awt.Color(48, 51, 70));
        txtSegundoApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtSegundoApellido.setBorder(null);
        txtSegundoApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtSegundoApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 310, 160, -1));

        lblSegundoApellido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSegundoApellido.setForeground(new java.awt.Color(255, 255, 255));
        lblSegundoApellido.setText("Segundo apellido:");
        pnlBackground.add(lblSegundoApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 290, 130, -1));

        txtCorreo.setBackground(new java.awt.Color(48, 51, 70));
        txtCorreo.setForeground(new java.awt.Color(255, 255, 255));
        txtCorreo.setBorder(null);
        txtCorreo.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 410, 160, -1));

        lblCorreo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCorreo.setForeground(new java.awt.Color(255, 255, 255));
        lblCorreo.setText("Correo:");
        pnlBackground.add(lblCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 390, 130, -1));

        lblTelefono.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTelefono.setForeground(new java.awt.Color(255, 255, 255));
        lblTelefono.setText("Telefono:");
        pnlBackground.add(lblTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 340, 130, -1));

        txtTelefono.setBackground(new java.awt.Color(48, 51, 70));
        txtTelefono.setForeground(new java.awt.Color(255, 255, 255));
        txtTelefono.setBorder(null);
        txtTelefono.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 360, 160, -1));

        lblDireccion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblDireccion.setForeground(new java.awt.Color(255, 255, 255));
        lblDireccion.setText("Dirección:");
        pnlBackground.add(lblDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 440, 130, -1));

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

        pnlBackground.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 610, 50));

        btnExportar.setBackground(new java.awt.Color(114, 93, 214));
        btnExportar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnExportar.setForeground(new java.awt.Color(255, 255, 255));
        btnExportar.setText("Exportar a csv");
        btnExportar.setBorder(null);
        btnExportar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExportar.setFocusPainted(false);
        btnExportar.setFocusable(false);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        pnlBackground.add(btnExportar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 20, 160, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {
            Cliente cliente = new Cliente();

            cliente.setCedula(txtCedula.getText().trim());
            cliente.setNombre(txtNombre.getText().trim());
            cliente.setPrimerApellido(txtPrimerApellido.getText().trim());
            cliente.setSegundoApellido(txtSegundoApellido.getText().trim());
            cliente.setTelefono(txtTelefono.getText().trim());
            cliente.setCorreo(txtCorreo.getText().trim());
            cliente.setDireccion(txtDireccion.getText().trim());
            cliente.setEstado("Al día");

            clienteService.registrarCliente(cliente);

            JOptionPane.showMessageDialog(
              this,
              "Cliente registrado correctamente.",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();
            cargarTabla();
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        try {
            Cliente cliente = new Cliente();

            cliente.setCedula(txtCedula.getText().trim());
            cliente.setNombre(txtNombre.getText().trim());
            cliente.setPrimerApellido(txtPrimerApellido.getText().trim());
            cliente.setSegundoApellido(txtSegundoApellido.getText().trim());
            cliente.setTelefono(txtTelefono.getText().trim());
            cliente.setCorreo(txtCorreo.getText().trim());
            cliente.setDireccion(txtDireccion.getText().trim());

            boolean actualizado
              = clienteService.actualizarCliente(cliente);
            if (actualizado) {
                JOptionPane.showMessageDialog(
                  this,
                  "Cliente actualizado correctamente.",
                  "Éxito",
                  JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
                cargarTabla();
            }
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            int fila = tblClientes.getSelectedRow();

            if (fila < 0) {
                throw new IllegalArgumentException(
                  "Seleccione un cliente de la tabla para eliminar."
                );
            }

            String cedula
              = tblClientes.getValueAt(fila, 0).toString();

            String nombre
              = tblClientes.getValueAt(fila, 1).toString();

            int respuesta = JOptionPane.showConfirmDialog(
              this,
              "¿Realmente desea eliminar al cliente \""
              + nombre
              + "\" con cédula "
              + cedula
              + "?",
              "Confirmar eliminación",
              JOptionPane.YES_NO_OPTION,
              JOptionPane.WARNING_MESSAGE
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                boolean eliminado
                  = clienteService.eliminarCliente(cedula);

                if (eliminado) {
                    JOptionPane.showMessageDialog(
                      this,
                      "Cliente eliminado correctamente.",
                      "Éxito",
                      JOptionPane.INFORMATION_MESSAGE
                    );

                    limpiarCampos();
                    cargarTabla();
                }
            }
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void buscarClientes() {
        try {
            String cedula = txtCedulaFilter.getText().trim();
            String nombre = txtNombreFilter.getText().trim();

            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Cédula");
            modelo.addColumn("Nombre");
            modelo.addColumn("1er apellido");
            modelo.addColumn("2do apellido");
            modelo.addColumn("Teléfono");
            modelo.addColumn("Correo");
            modelo.addColumn("Dirección");
            modelo.addColumn("Estado");

            // Ambos filtros vacíos
            if (cedula.isEmpty() && nombre.isEmpty()) {
                cargarTabla();
                return;
            }

            // Buscar solamente por cédula
            if (!cedula.isEmpty() && nombre.isEmpty()) {
                for (Cliente c : clienteService.filtrarPorCedula(cedula)) {
                    agregarFila(modelo, c);
                }
            } // Buscar solamente por nombre
            else if (cedula.isEmpty() && !nombre.isEmpty()) {
                for (Cliente c : clienteService.filtrarPorNombre(nombre)) {
                    agregarFila(modelo, c);
                }
            } // Buscar por cédula y nombre
            else {
                for (Cliente c : clienteService.filtrarPorCedula(cedula)) {
                    if (c.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                        agregarFila(modelo, c);
                    }
                }
            }

            tblClientes.setModel(modelo);
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }

    private void agregarFila(DefaultTableModel modelo, Cliente c) {
        modelo.addRow(new Object[]{
            c.getCedula(),
            c.getNombre(),
            c.getPrimerApellido(),
            c.getSegundoApellido(),
            c.getTelefono(),
            c.getCorreo(),
            c.getDireccion(),
            c.getEstado()
        });
    }
    private void tblClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblClientesMouseClicked
        try {
            int fila = tblClientes.getSelectedRow();

            if (fila < 0) {
                return;
            }

            String cedula
              = tblClientes.getValueAt(fila, 0).toString();

            Cliente cliente
              = clienteService.buscarCliente(cedula);

            txtCedula.setText(cliente.getCedula());
            txtNombre.setText(cliente.getNombre());
            txtPrimerApellido.setText(cliente.getPrimerApellido());
            txtSegundoApellido.setText(cliente.getSegundoApellido());
            txtTelefono.setText(cliente.getTelefono());
            txtCorreo.setText(cliente.getCorreo());
            txtDireccion.setText(cliente.getDireccion());
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_tblClientesMouseClicked

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        buscarClientes();
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
        fileChooser.setDialogTitle("Guardar archivo CSV");
        fileChooser.setSelectedFile(new java.io.File("Reporte_Clientes.csv"));
        fileChooser.setFileFilter(
          new javax.swing.filechooser.FileNameExtensionFilter(
            "Archivos CSV (*.csv)",
            "csv"
          )
        );

        int seleccion = fileChooser.showSaveDialog(this);

        if (seleccion != javax.swing.JFileChooser.APPROVE_OPTION) {
            return;
        }

        java.io.File archivo = fileChooser.getSelectedFile();

        if (!archivo.getName().toLowerCase().endsWith(".csv")) {
            archivo = new java.io.File(archivo.getAbsolutePath() + ".csv");
        }

        try {
            // El Service genera el contenido
            String contenidoCsv = clienteService.generarCsvClientes();

            // La interfaz solamente guarda el archivo
            try (
              java.io.BufferedWriter bw = new java.io.BufferedWriter(
                new java.io.OutputStreamWriter(
                  new java.io.FileOutputStream(archivo),
                  "UTF-8"
                )
              )) {
                bw.write(contenidoCsv);
            }

            javax.swing.JOptionPane.showMessageDialog(
              this,
              "¡Clientes exportados exitosamente a CSV!",
              "Éxito",
              javax.swing.JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(
              this,
              "Error al exportar clientes:\n" + ex.getMessage(),
              "Error",
              javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnExportarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCedulaFiltro1;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblMantenimiento;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNombreFiltro;
    private javax.swing.JLabel lblPrimerApellido;
    private javax.swing.JLabel lblSegundoApellido;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JTable tblClientes;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtCedulaFilter;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreFilter;
    private javax.swing.JTextField txtPrimerApellido;
    private javax.swing.JTextField txtSegundoApellido;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
