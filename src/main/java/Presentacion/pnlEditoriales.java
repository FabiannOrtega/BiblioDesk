package Presentacion;

import Model.Editorial;
import Service.EditorialService;
import java.awt.Color;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class pnlEditoriales extends javax.swing.JPanel {

    private EditorialService editorialService = new EditorialService();

    public pnlEditoriales() {
        initComponents();

        tblEditorial.getTableHeader().setBackground(
          new Color(80, 67, 158)
        );

        tblEditorial.getTableHeader().setForeground(
          new Color(245, 247, 250)
        );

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
        tblEditorial = new javax.swing.JTable();
        lblMantenimiento = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtPais = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        lblPais = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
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

        tblEditorial.setBackground(new java.awt.Color(38, 41, 56));
        tblEditorial.setForeground(new java.awt.Color(255, 255, 255));
        tblEditorial.setModel(new javax.swing.table.DefaultTableModel(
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
        tblEditorial.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblEditorial.setGridColor(new java.awt.Color(48, 51, 70));
        tblEditorial.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblEditorial.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblEditorial.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblEditorialMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblEditorial);

        pnlBackground.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 610, 420));

        lblMantenimiento.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMantenimiento.setForeground(new java.awt.Color(255, 255, 255));
        lblMantenimiento.setText("Mantenimiento editoriales");
        pnlBackground.add(lblMantenimiento, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 250, -1));

        txtNombre.setBackground(new java.awt.Color(48, 51, 70));
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(null);
        txtNombre.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 160, 160, -1));

        txtPais.setBackground(new java.awt.Color(48, 51, 70));
        txtPais.setForeground(new java.awt.Color(255, 255, 255));
        txtPais.setBorder(null);
        txtPais.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtPais, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 210, 160, -1));

        txtTelefono.setBackground(new java.awt.Color(48, 51, 70));
        txtTelefono.setForeground(new java.awt.Color(255, 255, 255));
        txtTelefono.setBorder(null);
        txtTelefono.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 260, 160, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Nombre:");
        pnlBackground.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 140, 60, -1));

        lblPais.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPais.setForeground(new java.awt.Color(255, 255, 255));
        lblPais.setText("Pais:");
        pnlBackground.add(lblPais, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 190, 60, -1));

        lblTelefono.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTelefono.setForeground(new java.awt.Color(255, 255, 255));
        lblTelefono.setText("Teléfono:");
        pnlBackground.add(lblTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 240, 110, -1));

        txtCorreo.setBackground(new java.awt.Color(48, 51, 70));
        txtCorreo.setForeground(new java.awt.Color(255, 255, 255));
        txtCorreo.setBorder(null);
        txtCorreo.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 310, 160, -1));

        lblCorreo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCorreo.setForeground(new java.awt.Color(255, 255, 255));
        lblCorreo.setText("Correo:");
        pnlBackground.add(lblCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 290, 130, -1));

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
                .addComponent(pnlBackground, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 585, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void filtrarEditoriales() {
        try {
            String nombre = txtNombreFilter.getText().trim();

            List<Editorial> lista= editorialService.filtrarEditoriales(nombre);

            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Id");
            modelo.addColumn("Nombre");
            modelo.addColumn("Pais");
            modelo.addColumn("Telefono");
            modelo.addColumn("Correo");

            for (Editorial e : lista) {
                modelo.addRow(new Object[]{
                    e.getId(),
                    e.getNombre(),
                    e.getPais(),
                    e.getTelefono(),
                    e.getCorreo()
                });
            }

            tblEditorial.setModel(modelo);
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }
    
    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        try {
            int fila = tblEditorial.getSelectedRow();

            if (fila < 0) {
                throw new IllegalArgumentException(
                  "Seleccione una editorial de la tabla para editar."
                );
            }

            int id = Integer.parseInt(
              tblEditorial.getValueAt(fila, 0).toString()
            );

            Editorial editorial = new Editorial();

            editorial.setId(id);
            editorial.setNombre(txtNombre.getText().trim());
            editorial.setPais(txtPais.getText().trim());
            editorial.setTelefono(txtTelefono.getText().trim());
            editorial.setCorreo(txtCorreo.getText().trim());

            boolean actualizado
              = editorialService.actualizarEditorial(editorial);

            if (actualizado) {
                JOptionPane.showMessageDialog(
                  this,
                  "Editorial actualizada correctamente.",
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

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            int fila = tblEditorial.getSelectedRow();

            if (fila < 0) {
                throw new IllegalArgumentException(
                  "Seleccione una editorial de la tabla para eliminar."
                );
            }

            int id = Integer.parseInt(
              tblEditorial.getValueAt(fila, 0).toString()
            );

            String nombre = tblEditorial.getValueAt(fila, 1).toString();

            int respuesta = JOptionPane.showConfirmDialog(
              this,
              "¿Realmente desea eliminar la editorial \""
              + nombre + "\"?",
              "Confirmar eliminación",
              JOptionPane.YES_NO_OPTION,
              JOptionPane.WARNING_MESSAGE
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                boolean eliminado
                  = editorialService.eliminarEditorial(id);

                if (eliminado) {
                    JOptionPane.showMessageDialog(
                      this,
                      "Editorial eliminada correctamente.",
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
    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {
            Editorial editorial = new Editorial();

            editorial.setNombre(txtNombre.getText().trim());
            editorial.setPais(txtPais.getText().trim());
            editorial.setTelefono(txtTelefono.getText().trim());
            editorial.setCorreo(txtCorreo.getText().trim());

            editorialService.registrarEditorial(editorial);

            JOptionPane.showMessageDialog(
              this,
              "Editorial registrada correctamente.",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();
            cargarTabla();
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void tblEditorialMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEditorialMouseClicked
        try {
            int fila = tblEditorial.getSelectedRow();

            if (fila < 0) {
                return;
            }

            int id = Integer.parseInt(
              tblEditorial.getValueAt(fila, 0).toString()
            );

            Editorial editorial = editorialService.buscarEditorial(id);

            if (editorial != null) {
                txtNombre.setText(editorial.getNombre());
                txtPais.setText(editorial.getPais());
                txtTelefono.setText(editorial.getTelefono());
                txtCorreo.setText(editorial.getCorreo());
            }
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_tblEditorialMouseClicked

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
       filtrarEditoriales();
    }//GEN-LAST:event_btnFiltrarActionPerformed
    private void cargarTabla() {
        try {
            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Id");
            modelo.addColumn("Nombre");
            modelo.addColumn("Pais");
            modelo.addColumn("Telefono");
            modelo.addColumn("Correo");

            for (Editorial e : editorialService.listarEditoriales()) {

                modelo.addRow(new Object[]{
                    e.getId(),
                    e.getNombre(),
                    e.getPais(),
                    e.getTelefono(),
                    e.getCorreo()
                });
            }
            tblEditorial.setModel(modelo);
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtPais.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtNombreFilter.setText("");
        cargarTabla();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblMantenimiento;
    private javax.swing.JLabel lblNombreFiltro;
    private javax.swing.JLabel lblPais;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JTable tblEditorial;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreFilter;
    private javax.swing.JTextField txtPais;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
