package Presentacion;

import Datos.MultaDAO;
import Datos.PrestamoDAO;
import Model.Multa;
import Model.Prestamo;
import Service.MultaService;
import java.awt.Color;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class pnlMorosos extends javax.swing.JPanel {

    private final MultaDAO multaDAO;
    private final MultaService multaService;
    private final PrestamoDAO prestamoDAO;
    private final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public pnlMorosos() {
        initComponents();
        multaDAO = new MultaDAO();
        multaService = new MultaService();
        prestamoDAO = new PrestamoDAO();
        tblMorosidad.getTableHeader().setBackground(new Color(80, 67, 158));
        tblMorosidad.getTableHeader().setForeground(new Color(245, 247, 250));
        cargarMorosos();
    }

    private void filtrarPorCedula() {
        try {
            String cedula = txtCedulaFilter.getText().trim();

            if (cedula.isEmpty()) {
                cargarMorosos();
                return;
            }

            List<Multa> multas = multaDAO.listarPendientesPorCliente(cedula);

            DefaultTableModel modelo = new DefaultTableModel(
              new Object[][]{},
              new String[]{
                  "ID Multa",
                  "Préstamo",
                  "Cédula",
                  "Fecha inicio",
                  "Fecha límite",
                  "Días atraso",
                  "Monto",
                  "Motivo",
                  "Estado"
              }
            ) {
                @Override
                public boolean isCellEditable(int fila, int columna) {
                    return false;
                }
            };

            for (Multa multa : multas) {

                Prestamo prestamo
                  = prestamoDAO.buscar(multa.getPrestamoId());

                if (prestamo == null) {
                    continue;
                }

                String diasAtraso
                  = calcularDiasAtraso(prestamo.getFechaLimite());

                modelo.addRow(new Object[]{
                    multa.getId(),
                    multa.getPrestamoId(),
                    prestamo.getClienteCedula(),
                    prestamo.getFechaPrestamo(),
                    prestamo.getFechaLimite(),
                    diasAtraso,
                    multa.getMonto(),
                    multa.getMotivo(),
                    multa.getEstado()
                });
            }

            tblMorosidad.setModel(modelo);

            if (tblMorosidad.getColumnCount() > 0) {
                tblMorosidad.getColumnModel().getColumn(0).setMinWidth(0);
                tblMorosidad.getColumnModel().getColumn(0).setMaxWidth(0);
                tblMorosidad.getColumnModel().getColumn(0).setWidth(0);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
              this,
              "Error al filtrar por cédula:\n" + e.getMessage(),
              "Error",
              JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cargarMorosos() {
        DefaultTableModel modelo = new DefaultTableModel(
          new Object[][]{},
          new String[]{
              "ID Multa",
              "Préstamo",
              "Cédula",
              "Fecha inicio",
              "Fecha límite",
              "Días atraso",
              "Monto",
              "Motivo",
              "Estado"
          }
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        try {
            List<Multa> multas = multaDAO.listarTodasPendientes();

            for (Multa multa : multas) {
                // ==========================================
                // BUSCAR PRÉSTAMO
                // ==========================================
                Prestamo prestamo = prestamoDAO.buscar(multa.getPrestamoId());

                if (prestamo == null) {
                    continue;
                }

                // ==========================================
                // OBTENER CÉDULA DEL CLIENTE
                // ==========================================
                String cedula = prestamo.getClienteCedula();

                // ==========================================
                // CALCULAR DÍAS DE ATRASO
                // ==========================================
                String diasAtraso = "0";

                try {
                    String fechaStr = prestamo.getFechaLimite();

                    if (fechaStr != null && !fechaStr.trim().isEmpty()) {
                        fechaStr = fechaStr.trim();

                        // Limpiar hora si la trae
                        if (fechaStr.contains(" ")) {
                            fechaStr = fechaStr.split(" ")[0];
                        }
                        if (fechaStr.contains("T")) {
                            fechaStr = fechaStr.split("T")[0];
                        }

                        LocalDate fechaLimite = null;

                        // Probar automáticamente los formatos de fecha más comunes
                        String[] formatosPrueba = {"yyyy-MM-dd", "dd/MM/yyyy", "yyyy/MM/dd", "dd-MM-yyyy"};

                        for (String patron : formatosPrueba) {
                            try {
                                DateTimeFormatter formatoTemp = DateTimeFormatter.ofPattern(patron);
                                fechaLimite = LocalDate.parse(fechaStr, formatoTemp);
                                break; // Si encaja con uno, sale del ciclo con éxito
                            } catch (Exception ex) {
                                // Intenta con el siguiente formato
                            }
                        }

                        // Si encontró un formato válido, calcula los días
                        if (fechaLimite != null) {
                            LocalDate fechaActual = LocalDate.now();
                            long dias = ChronoUnit.DAYS.between(fechaLimite, fechaActual);

                            if (dias > 0) {
                                diasAtraso = String.valueOf(dias);
                            }
                        } else {
                            diasAtraso = "N/D";
                        }
                    }
                } catch (Exception e) {
                    diasAtraso = "N/D";
                }

                // ==========================================
                // AGREGAR FILA A LA TABLA
                // ==========================================
                modelo.addRow(
                  new Object[]{
                      multa.getId(),
                      multa.getPrestamoId(),
                      cedula,
                      prestamo.getFechaPrestamo(),
                      prestamo.getFechaLimite(),
                      diasAtraso,
                      multa.getMonto(),
                      multa.getMotivo(),
                      multa.getEstado()
                  }
                );
            }

            tblMorosidad.setModel(modelo);

            // ==========================================
            // OCULTAR ID DE MULTA
            // ==========================================
            if (tblMorosidad.getColumnCount() > 0) {
                tblMorosidad.getColumnModel().getColumn(0).setMinWidth(0);
                tblMorosidad.getColumnModel().getColumn(0).setMaxWidth(0);
                tblMorosidad.getColumnModel().getColumn(0).setWidth(0);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
              this,
              "Error al cargar los morosos:\n" + e.getMessage(),
              "Error",
              JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String calcularDiasAtraso(String fechaStr) {

        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            return "0";
        }

        try {
            fechaStr = fechaStr.trim();

            // Quitar hora si viene incluida
            if (fechaStr.contains(" ")) {
                fechaStr = fechaStr.split(" ")[0];
            }

            if (fechaStr.contains("T")) {
                fechaStr = fechaStr.split("T")[0];
            }

            LocalDate fechaLimite = null;

            String[] formatosPrueba = {
                "yyyy-MM-dd",
                "dd/MM/yyyy",
                "yyyy/MM/dd",
                "dd-MM-yyyy"
            };

            for (String patron : formatosPrueba) {

                try {
                    DateTimeFormatter formato
                      = DateTimeFormatter.ofPattern(patron);

                    fechaLimite = LocalDate.parse(fechaStr, formato);

                    break;

                } catch (Exception e) {
                    // Intentar siguiente formato
                }
            }

            if (fechaLimite == null) {
                return "N/D";
            }

            long dias = ChronoUnit.DAYS.between(
              fechaLimite,
              LocalDate.now()
            );

            return dias > 0 ? String.valueOf(dias) : "0";

        } catch (Exception e) {
            return "N/D";
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlPrincipal = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMorosidad = new javax.swing.JTable();
        lblMorosos = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        txtCedulaFilter = new javax.swing.JTextField();
        lblCedulaFiltro1 = new javax.swing.JLabel();
        btnFiltrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();

        pnlPrincipal.setBackground(new java.awt.Color(23, 25, 40));
        pnlPrincipal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblMorosidad.setBackground(new java.awt.Color(37, 40, 55));
        tblMorosidad.setForeground(new java.awt.Color(255, 255, 255));
        tblMorosidad.setModel(new javax.swing.table.DefaultTableModel(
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
        tblMorosidad.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblMorosidad.setGridColor(new java.awt.Color(48, 51, 70));
        tblMorosidad.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblMorosidad.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblMorosidad.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMorosidadMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblMorosidad);

        pnlPrincipal.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 780, 410));

        lblMorosos.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMorosos.setForeground(new java.awt.Color(255, 255, 255));
        lblMorosos.setText("Consulta de morosidad");
        pnlPrincipal.add(lblMorosos, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 20, 210, -1));

        jPanel1.setBackground(new java.awt.Color(59, 64, 91));

        txtCedulaFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtCedulaFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtCedulaFilter.setBorder(null);
        txtCedulaFilter.setCaretColor(new java.awt.Color(255, 255, 255));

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(363, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCedulaFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar)
                    .addComponent(lblCedulaFiltro1))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pnlPrincipal.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 610, 50));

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(pnlPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 800, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(pnlPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tblMorosidadMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMorosidadMouseClicked
        int fila = tblMorosidad.getSelectedRow();

        if (fila < 0) {
            return;
        }

        // ID de la multa - columna 0
        int idMulta = Integer.parseInt(tblMorosidad.getValueAt(fila, 0).toString());

        // Cédula - columna 2
        String cedula = tblMorosidad.getValueAt(fila, 2).toString();

        // Fecha inicio - columna 3
        String fechaInicio = tblMorosidad.getValueAt(fila, 3).toString();

        // Fecha límite - columna 4
        String fechaLimite = tblMorosidad.getValueAt(fila, 4).toString();

        // Días atraso - columna 5
        String diasAtraso = tblMorosidad.getValueAt(fila, 5).toString();

        // Monto - columna 6
        String monto = tblMorosidad.getValueAt(fila, 6).toString();

        int respuesta = JOptionPane.showConfirmDialog(
          this,
          "Cliente: " + cedula + "\n\n"
          + "Fecha de inicio: " + fechaInicio + "\n"
          + "Fecha límite: " + fechaLimite + "\n"
          + "Días de atraso: " + diasAtraso + "\n\n"
          + "Multa pendiente: ?" + monto + "\n\n"
          + "¿Desea pagar la multa?",
          "Pagar multa",
          JOptionPane.YES_NO_OPTION,
          JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            boolean pagada = multaService.pagarMulta(idMulta);

            if (pagada) {
                JOptionPane.showMessageDialog(
                  this,
                  "La multa fue pagada correctamente.",
                  "Multa pagada",
                  JOptionPane.INFORMATION_MESSAGE
                );

                cargarMorosos();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(
              this,
              "No se pudo pagar la multa:\n" + e.getMessage(),
              "Error",
              JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_tblMorosidadMouseClicked

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        filtrarPorCedula();
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        txtCedulaFilter.setText("");
        cargarMorosos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        javax.swing.JFileChooser fileChooser
          = new javax.swing.JFileChooser();

        fileChooser.setDialogTitle(
          "Guardar reporte de morosidad"
        );

        fileChooser.setSelectedFile(
          new java.io.File(
            "Reporte_Morosos.csv"
          )
        );

        fileChooser.setFileFilter(
          new javax.swing.filechooser.FileNameExtensionFilter(
            "Archivos CSV (*.csv)",
            "csv"
          )
        );

        int seleccion
          = fileChooser.showSaveDialog(this);

        if (seleccion != javax.swing.JFileChooser.APPROVE_OPTION) {
            return;
        }

        java.io.File archivo
          = fileChooser.getSelectedFile();

        if (!archivo.getName()
          .toLowerCase()
          .endsWith(".csv")) {

            archivo = new java.io.File(
              archivo.getAbsolutePath() + ".csv"
            );
        }

        try {

            String contenidoCsv
              = multaService.generarCsvMorosos();

            try (
              java.io.BufferedWriter writer
              = new java.io.BufferedWriter(
                new java.io.OutputStreamWriter(
                  new java.io.FileOutputStream(archivo),
                  java.nio.charset.StandardCharsets.UTF_8
                )
              )) {

                writer.write(contenidoCsv);
            }

            JOptionPane.showMessageDialog(
              this,
              "Reporte de morosos exportado correctamente.",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
              this,
              "Error al exportar el reporte:\n"
              + ex.getMessage(),
              "Error",
              JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnExportarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCedulaFiltro1;
    private javax.swing.JLabel lblMorosos;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JTable tblMorosidad;
    private javax.swing.JTextField txtCedulaFilter;
    // End of variables declaration//GEN-END:variables
}
