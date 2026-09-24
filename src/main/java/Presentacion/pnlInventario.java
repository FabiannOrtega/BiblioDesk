package Presentacion;

import Model.Inventario;
import Service.InventarioService;
import java.awt.Color;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class pnlInventario extends javax.swing.JPanel {

    private InventarioService inventarioService;

    public pnlInventario() {
        initComponents();
        tblConsultaInventario.getTableHeader().setBackground(new Color(80, 67, 158));
        tblConsultaInventario.getTableHeader().setForeground(new Color(245, 247, 250));
        inventarioService = new InventarioService();
        cargarTabla();
    }

    private void cargarTabla(List<Inventario> lista) {
        DefaultTableModel modelo = new DefaultTableModel(
          new Object[][]{},
          new String[]{
              "ISBN",
              "Libro",
              "Autor",
              "Existencias",
              "Disponibles",
              "Prestados"
          }
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        for (Inventario i : lista) {
            modelo.addRow(new Object[]{
                i.getIsbn(),
                i.getTitulo(),
                i.getAutor(),
                i.getExistencias(),
                i.getDisponibles(),
                i.getPrestados()
            });
        }

        tblConsultaInventario.setModel(modelo);
    }

    private void cargarTabla() {
        List<Inventario> lista = inventarioService.listarInventario();
        cargarTabla(lista);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox2 = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        pnlPrincipal = new javax.swing.JPanel();
        btnExportar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblConsultaInventario = new javax.swing.JTable();
        lblInventario = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblNombreFiltro = new javax.swing.JLabel();
        txtIsbnFilter = new javax.swing.JTextField();
        txtNombreFilter = new javax.swing.JTextField();
        lblIsbnFilter = new javax.swing.JLabel();
        btnFiltrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setPreferredSize(new java.awt.Dimension(800, 600));

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlPrincipal.setBackground(new java.awt.Color(23, 25, 40));
        pnlPrincipal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        pnlPrincipal.add(btnExportar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 20, 160, 30));

        tblConsultaInventario.setBackground(new java.awt.Color(37, 40, 55));
        tblConsultaInventario.setForeground(new java.awt.Color(255, 255, 255));
        tblConsultaInventario.setModel(new javax.swing.table.DefaultTableModel(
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
        tblConsultaInventario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblConsultaInventario.setGridColor(new java.awt.Color(48, 51, 70));
        tblConsultaInventario.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblConsultaInventario.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblConsultaInventario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblConsultaInventarioMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblConsultaInventario);

        pnlPrincipal.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 780, 410));

        lblInventario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblInventario.setForeground(new java.awt.Color(255, 255, 255));
        lblInventario.setText("Consulta inventario");
        pnlPrincipal.add(lblInventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 20, 210, -1));

        jPanel2.setBackground(new java.awt.Color(59, 64, 91));

        lblNombreFiltro.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombreFiltro.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreFiltro.setText("Nombre:");

        txtIsbnFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtIsbnFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtIsbnFilter.setBorder(null);
        txtIsbnFilter.setCaretColor(new java.awt.Color(255, 255, 255));

        txtNombreFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtNombreFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtNombreFilter.setBorder(null);
        txtNombreFilter.setCaretColor(new java.awt.Color(255, 255, 255));

        lblIsbnFilter.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblIsbnFilter.setForeground(new java.awt.Color(255, 255, 255));
        lblIsbnFilter.setText("Isbn:");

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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblIsbnFilter)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtIsbnFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(lblNombreFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombreFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(158, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreFiltro)
                    .addComponent(txtIsbnFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombreFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar)
                    .addComponent(lblIsbnFilter))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pnlPrincipal.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 610, 50));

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
        pnlPrincipal.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 100, 170, 50));

        jPanel1.add(pnlPrincipal, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 800, 600));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tblConsultaInventarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblConsultaInventarioMouseClicked

    }//GEN-LAST:event_tblConsultaInventarioMouseClicked

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
        fileChooser.setDialogTitle("Guardar archivo CSV");
        fileChooser.setSelectedFile(new java.io.File("Reporte_Inventario.csv"));
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos CSV (*.csv)", "csv"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == javax.swing.JFileChooser.APPROVE_OPTION) {
            java.io.File archivoGuardar = fileChooser.getSelectedFile();
            if (!archivoGuardar.getName().toLowerCase().endsWith(".csv")) {
                archivoGuardar = new java.io.File(archivoGuardar.getAbsolutePath() + ".csv");
            }

            try {
                // 1. Pedimos el contenido CSV ya estructurado al Service
                String contenidoCsv = inventarioService.generarCsvInventario();

                // 2. Guardamos el archivo en disco
                try (java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(archivoGuardar), "UTF-8"))) {
                    bw.write(contenidoCsv);
                }

                javax.swing.JOptionPane.showMessageDialog(this, "¡Inventario exportado exitosamente a CSV!", "Éxito", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                javax.swing.JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnExportarActionPerformed

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        String isbn = txtIsbnFilter.getText().trim();
        String nombre = txtNombreFilter.getText().trim();

        // No escribió ningún filtro
        if (isbn.isEmpty() && nombre.isEmpty()) {
            cargarTabla();
            return;
        }

        // No permitir los dos filtros al mismo tiempo
        if (!isbn.isEmpty() && !nombre.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
              this,
              "Ingrese solamente ISBN o Nombre, no ambos.",
              "Aviso de Filtro",
              javax.swing.JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        List<Inventario> lista = inventarioService.filtrarInventario(isbn, nombre);
        cargarTabla(lista);
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtIsbnFilter.setText("");
        txtNombreFilter.setText("");

        cargarTabla();
    }//GEN-LAST:event_btnLimpiarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblInventario;
    private javax.swing.JLabel lblIsbnFilter;
    private javax.swing.JLabel lblNombreFiltro;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JTable tblConsultaInventario;
    private javax.swing.JTextField txtIsbnFilter;
    private javax.swing.JTextField txtNombreFilter;
    // End of variables declaration//GEN-END:variables
}
