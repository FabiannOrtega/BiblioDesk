package Presentacion;

import Model.Categoria;
import Service.CategoriaService;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class pnlCategorias extends javax.swing.JPanel {

    private CategoriaService categoriaService = new CategoriaService();

    public pnlCategorias() {
        initComponents();

        tblCategorias.getTableHeader().setBackground(
          new Color(80, 67, 158)
        );

        tblCategorias.getTableHeader().setForeground(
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
        tblCategorias = new javax.swing.JTable();
        lblCategorias = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtDescripcion = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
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
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });
        pnlBackground.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 490, 160, 30));

        tblCategorias.setBackground(new java.awt.Color(37, 40, 55));
        tblCategorias.setForeground(new java.awt.Color(255, 255, 255));
        tblCategorias.setModel(new javax.swing.table.DefaultTableModel(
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
        tblCategorias.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblCategorias.setGridColor(new java.awt.Color(48, 51, 70));
        tblCategorias.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblCategorias.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblCategorias.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCategoriasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCategorias);

        pnlBackground.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 610, 420));

        lblCategorias.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCategorias.setForeground(new java.awt.Color(255, 255, 255));
        lblCategorias.setText("Mantenimiento categorías");
        pnlBackground.add(lblCategorias, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 230, -1));

        txtNombre.setBackground(new java.awt.Color(48, 51, 70));
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(null);
        txtNombre.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 160, 160, -1));

        txtDescripcion.setBackground(new java.awt.Color(48, 51, 70));
        txtDescripcion.setForeground(new java.awt.Color(255, 255, 255));
        txtDescripcion.setBorder(null);
        txtDescripcion.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtDescripcion, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 210, 160, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Nombre:");
        pnlBackground.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 140, 60, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Descripción:");
        pnlBackground.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 190, 100, -1));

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
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        filtrarCategorias();
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void filtrarCategorias() {
        try {

            String nombre = txtNombreFilter
              .getText()
              .trim();

            DefaultTableModel modelo
              = new DefaultTableModel();

            modelo.addColumn("Id");
            modelo.addColumn("Nombre");
            modelo.addColumn("Descripción");

            for (Categoria c
              : categoriaService.filtrarPorNombre(nombre)) {

                modelo.addRow(new Object[]{
                    c.getId(),
                    c.getNombre(),
                    c.getDescripcion()
                });
            }
            tblCategorias.setModel(modelo);
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }
    private void tblCategoriasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCategoriasMouseClicked
        try {
            int fila = tblCategorias.getSelectedRow();

            if (fila >= 0) {

                int id = Integer.parseInt(
                  tblCategorias.getValueAt(fila, 0).toString()
                );

                Categoria categoria
                  = categoriaService.buscarCategoria(id);

                if (categoria != null) {

                    txtNombre.setText(
                      categoria.getNombre()
                    );

                    txtDescripcion.setText(
                      categoria.getDescripcion()
                    );
                }
            }
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_tblCategoriasMouseClicked

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {
            Categoria categoria = new Categoria();

            categoria.setNombre(
              txtNombre.getText().trim()
            );

            categoria.setDescripcion(
              txtDescripcion.getText().trim()
            );

            categoriaService.registrarCategoria(categoria);

            JOptionPane.showMessageDialog(
              this,
              "Categoría registrada correctamente",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );

            limpiarCampos();
            cargarTabla();
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {
            int fila = tblCategorias.getSelectedRow();

            if (fila < 0) {
                throw new IllegalArgumentException(
                  "Seleccione una categoría de la tabla para eliminar."
                );
            }

            int id = Integer.parseInt(
              tblCategorias.getValueAt(fila, 0).toString()
            );

            String nombre = tblCategorias.getValueAt(fila, 1).toString();

            int respuesta = JOptionPane.showConfirmDialog(
              this,
              "¿Realmente desea eliminar la categoría \""
              + nombre + "\"?",
              "Confirmar eliminación",
              JOptionPane.YES_NO_OPTION,
              JOptionPane.WARNING_MESSAGE
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                boolean eliminado
                  = categoriaService.eliminarCategoria(id);

                if (eliminado) {

                    JOptionPane.showMessageDialog(
                      this,
                      "Categoría eliminada correctamente",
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

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtNombreFilter.setText("");
        cargarTabla();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        try {
            int fila = tblCategorias.getSelectedRow();

            if (fila < 0) {
                throw new IllegalArgumentException(
                  "Seleccione una categoría de la tabla para editar."
                );
            }

            int id = Integer.parseInt(
              tblCategorias.getValueAt(fila, 0).toString()
            );

            Categoria categoria = new Categoria();

            categoria.setId(id);

            categoria.setNombre(
              txtNombre.getText().trim()
            );

            categoria.setDescripcion(
              txtDescripcion.getText().trim()
            );

            boolean actualizado
              = categoriaService.actualizarCategoria(categoria);
            if (actualizado) {

                JOptionPane.showMessageDialog(
                  this,
                  "Categoría actualizada correctamente",
                  "Éxito",
                  JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
                cargarTabla();
            } else {

                throw new RuntimeException(
                  "No se encontró la categoría que se desea actualizar."
                );
            }
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void limpiarCampos() {
        txtNombre.setText("");
        txtDescripcion.setText("");
    }

    private void cargarTabla() {
        try {
            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Id");
            modelo.addColumn("Nombre");
            modelo.addColumn("Descripción");

            for (Categoria c : categoriaService.listarCategorias()) {

                modelo.addRow(new Object[]{
                    c.getId(),
                    c.getNombre(),
                    c.getDescripcion()
                });
            }

            tblCategorias.setModel(modelo);
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCategorias;
    private javax.swing.JLabel lblNombreFiltro;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JTable tblCategorias;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreFilter;
    // End of variables declaration//GEN-END:variables
}
