package Presentacion;

import Model.Autor;
import Service.AutorService;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class pnlAutores extends javax.swing.JPanel {

    AutorService autorService = new AutorService();

    public pnlAutores() {
        initComponents();
        autorService = new AutorService();
        tblAutores.getTableHeader().setBackground(new Color(80, 67, 158));
        tblAutores.getTableHeader().setForeground(new Color(245, 247, 250));
        cargarTabla();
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
        tblAutores = new javax.swing.JTable();
        lblMantenimiento = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtPrimerApellido = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        lblPrimerApellido = new javax.swing.JLabel();
        txtSegundoApellido = new javax.swing.JTextField();
        lblSegundoApellido = new javax.swing.JLabel();
        txtFechaNac = new javax.swing.JTextField();
        lblFechaNacimiento = new javax.swing.JLabel();
        lblNacionalidad = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        lblNombreFiltro = new javax.swing.JLabel();
        txtNombreFilter = new javax.swing.JTextField();
        btnFiltrar = new javax.swing.JButton();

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

        tblAutores.setAutoCreateRowSorter(true);
        tblAutores.setBackground(new java.awt.Color(37, 40, 55));
        tblAutores.setForeground(new java.awt.Color(255, 255, 255));
        tblAutores.setModel(new javax.swing.table.DefaultTableModel(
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
        tblAutores.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblAutores.setGridColor(new java.awt.Color(48, 51, 70));
        tblAutores.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblAutores.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblAutores.setShowGrid(true);
        tblAutores.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAutoresMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblAutores);

        pnlBackground.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 610, 420));

        lblMantenimiento.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMantenimiento.setForeground(new java.awt.Color(255, 255, 255));
        lblMantenimiento.setText("Mantenimiento autores");
        pnlBackground.add(lblMantenimiento, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 210, -1));

        txtNombre.setBackground(new java.awt.Color(48, 51, 70));
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(null);
        txtNombre.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 160, 160, -1));

        txtPrimerApellido.setBackground(new java.awt.Color(48, 51, 70));
        txtPrimerApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtPrimerApellido.setBorder(null);
        txtPrimerApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtPrimerApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 210, 160, -1));

        lblNombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre:");
        pnlBackground.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 140, 60, -1));

        lblPrimerApellido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPrimerApellido.setForeground(new java.awt.Color(255, 255, 255));
        lblPrimerApellido.setText("Primer apellido:");
        pnlBackground.add(lblPrimerApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 190, 110, -1));

        txtSegundoApellido.setBackground(new java.awt.Color(48, 51, 70));
        txtSegundoApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtSegundoApellido.setBorder(null);
        txtSegundoApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtSegundoApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 260, 160, -1));

        lblSegundoApellido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSegundoApellido.setForeground(new java.awt.Color(255, 255, 255));
        lblSegundoApellido.setText("Segundo apellido:");
        pnlBackground.add(lblSegundoApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 240, 130, -1));

        txtFechaNac.setBackground(new java.awt.Color(48, 51, 70));
        txtFechaNac.setForeground(new java.awt.Color(255, 255, 255));
        txtFechaNac.setBorder(null);
        txtFechaNac.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtFechaNac, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 360, 160, -1));

        lblFechaNacimiento.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFechaNacimiento.setForeground(new java.awt.Color(255, 255, 255));
        lblFechaNacimiento.setText("Fecha de nacimiento:");
        pnlBackground.add(lblFechaNacimiento, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 340, 150, -1));

        lblNacionalidad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNacionalidad.setForeground(new java.awt.Color(255, 255, 255));
        lblNacionalidad.setText("Nacionalidad:");
        pnlBackground.add(lblNacionalidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 290, 130, -1));

        txtTelefono.setBackground(new java.awt.Color(48, 51, 70));
        txtTelefono.setForeground(new java.awt.Color(255, 255, 255));
        txtTelefono.setBorder(null);
        txtTelefono.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 310, 160, -1));

        jPanel1.setBackground(new java.awt.Color(59, 64, 91));

        lblNombreFiltro.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombreFiltro.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreFiltro.setText("Nombre:");

        txtNombreFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtNombreFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtNombreFilter.setBorder(null);
        txtNombreFilter.setCaretColor(new java.awt.Color(255, 255, 255));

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
                .addComponent(lblNombreFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombreFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(335, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreFiltro)
                    .addComponent(txtNombreFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pnlBackground.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 610, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlBackground, javax.swing.GroupLayout.PREFERRED_SIZE, 820, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 577, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        try {
            int fila = tblAutores.getSelectedRow();
            if (fila < 0) {
                throw new IllegalArgumentException("Seleccione un autor de la tabla para editar.");
            }
            Autor autor = new Autor();
            autor.setId(Integer.parseInt(tblAutores.getValueAt(fila, 0).toString()));
            autor.setNombre(txtNombre.getText().trim());
            autor.setPrimerApellido(txtPrimerApellido.getText().trim());
            autor.setSegundoApellido(txtSegundoApellido.getText().trim());
            autor.setNacionalidad(txtTelefono.getText().trim());
            autor.setFechaNacimiento(txtFechaNac.getText().trim());
            boolean actualizado = autorService.actualizarAutor(autor);
            if (actualizado) {
                JOptionPane.showMessageDialog(this, "Autor actualizado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                cargarTabla();
            } else {
                throw new RuntimeException("No se encontró el autor que se desea actualizar.");
            }
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {

            int fila = tblAutores.getSelectedRow();

            if (fila < 0) {
                throw new IllegalArgumentException(
                  "Seleccione un autor de la tabla para eliminar."
                );
            }

            int id = Integer.parseInt(
              tblAutores.getValueAt(fila, 0).toString()
            );

            String nombreCompleto
              = tblAutores.getValueAt(fila, 1).toString() + " "
              + tblAutores.getValueAt(fila, 2).toString() + " "
              + tblAutores.getValueAt(fila, 3).toString();

            int respuesta = JOptionPane.showConfirmDialog(
              this,
              "¿Realmente desea eliminar al autor \"" + nombreCompleto.trim() + "\"?",
              "Confirmar eliminación",
              JOptionPane.YES_NO_OPTION,
              JOptionPane.WARNING_MESSAGE
            );

            // Si selecciona NO, cancelamos la operación
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }

            // Si selecciona SÍ, procedemos a eliminar
            boolean eliminado = autorService.eliminarAutor(id);

            if (!eliminado) {
                throw new RuntimeException(
                  "No se encontró el autor que se desea eliminar."
                );
            }

            JOptionPane.showMessageDialog(
              this,
              "Autor eliminado correctamente.",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();
            cargarTabla();
        } catch (Exception ex) {

            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {
            Autor autor = new Autor();
            autor.setNombre(txtNombre.getText().trim());
            autor.setPrimerApellido(txtPrimerApellido.getText().trim());
            autor.setSegundoApellido(txtSegundoApellido.getText().trim());
            autor.setNacionalidad(txtTelefono.getText().trim());
            autor.setFechaNacimiento(txtFechaNac.getText().trim());

            autorService.registrarAutor(autor);

            JOptionPane.showMessageDialog(this, "Autor registrado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
            cargarTabla();
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void tblAutoresMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAutoresMouseClicked
        try {
            int fila = tblAutores.getSelectedRow();
            if (fila >= 0) {
                int id = Integer.parseInt(tblAutores.getValueAt(fila, 0).toString());
                Autor autor = autorService.buscarAutor(id);
                txtNombre.setText(autor.getNombre());
                txtPrimerApellido.setText(autor.getPrimerApellido());
                txtSegundoApellido.setText(autor.getSegundoApellido());
                txtTelefono.setText(autor.getNacionalidad());
                txtFechaNac.setText(autor.getFechaNacimiento());
            }
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_tblAutoresMouseClicked

    private void filtrarAutores() {

        try {

            String nombre = txtNombreFilter.getText().trim();

            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Id");
            modelo.addColumn("Nombre");
            modelo.addColumn("Primer apellido");
            modelo.addColumn("Segundo apellido");
            modelo.addColumn("Nacionalidad");
            modelo.addColumn("Fecha nacimiento");

            for (Autor a : autorService.filtrarPorNombre(nombre)) {

                modelo.addRow(new Object[]{
                    a.getId(),
                    a.getNombre(),
                    a.getPrimerApellido(),
                    a.getSegundoApellido(),
                    a.getNacionalidad(),
                    a.getFechaNacimiento()
                });
            }

            tblAutores.setModel(modelo);

        } catch (Exception ex) {

            Util.ErrorHandler.manejar(this, ex);
        }
    }


    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        filtrarAutores();
    }//GEN-LAST:event_btnFiltrarActionPerformed
    private void cargarTabla() {
        try {
            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Id");
            modelo.addColumn("Nombre");
            modelo.addColumn("Primer apellido");
            modelo.addColumn("Segundo apellido");
            modelo.addColumn("Nacionalidad");
            modelo.addColumn("Fecha nacimiento");

            for (Autor a : autorService.listarAutores()) {
                modelo.addRow(new Object[]{
                    a.getId(),
                    a.getNombre(),
                    a.getPrimerApellido(),
                    a.getSegundoApellido(),
                    a.getNacionalidad(),
                    a.getFechaNacimiento()
                });
            }
            tblAutores.setModel(modelo);
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }

    private void limpiarCampos() {

        txtNombre.setText("");
        txtPrimerApellido.setText("");
        txtSegundoApellido.setText("");
        txtTelefono.setText("");
        txtFechaNac.setText("");
        txtNombreFilter.setText("");
        cargarTabla();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFechaNacimiento;
    private javax.swing.JLabel lblMantenimiento;
    private javax.swing.JLabel lblNacionalidad;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNombreFiltro;
    private javax.swing.JLabel lblPrimerApellido;
    private javax.swing.JLabel lblSegundoApellido;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JTable tblAutores;
    private javax.swing.JTextField txtFechaNac;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreFilter;
    private javax.swing.JTextField txtPrimerApellido;
    private javax.swing.JTextField txtSegundoApellido;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
