package Presentacion;
import Model.ConfiguracionMorosidad;
import Service.ConfiguracionMorosidadService;
import javax.swing.JOptionPane;

public class pnlConfigMorosidad extends javax.swing.JPanel {

    private ConfiguracionMorosidadService configuracionService;

    public pnlConfigMorosidad() {
        initComponents();
        configuracionService = new ConfiguracionMorosidadService();
        cargarConfiguracion();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBackground = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        lblConfigMorosidad = new javax.swing.JLabel();
        txtMontoBase = new javax.swing.JTextField();
        txtMontoXDia = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtDiasGracia = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        lblMultaAcum = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        cmbAcumulativa = new javax.swing.JComboBox<>();

        pnlBackground.setBackground(new java.awt.Color(23, 25, 40));
        pnlBackground.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnGuardar.setBackground(new java.awt.Color(114, 93, 214));
        btnGuardar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.setBorder(null);
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        pnlBackground.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 290, 160, 30));

        lblConfigMorosidad.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblConfigMorosidad.setForeground(new java.awt.Color(255, 255, 255));
        lblConfigMorosidad.setText("Configuración morosidad");
        pnlBackground.add(lblConfigMorosidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 20, 230, -1));

        txtMontoBase.setBackground(new java.awt.Color(48, 51, 70));
        txtMontoBase.setForeground(new java.awt.Color(255, 255, 255));
        txtMontoBase.setBorder(null);
        txtMontoBase.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtMontoBase, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 100, 160, -1));

        txtMontoXDia.setBackground(new java.awt.Color(48, 51, 70));
        txtMontoXDia.setForeground(new java.awt.Color(255, 255, 255));
        txtMontoXDia.setBorder(null);
        txtMontoXDia.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtMontoXDia, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 150, 160, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Monto base de multa:");
        pnlBackground.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 80, 150, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Monto por día de atraso:");
        pnlBackground.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 130, 170, -1));

        txtDiasGracia.setBackground(new java.awt.Color(48, 51, 70));
        txtDiasGracia.setForeground(new java.awt.Color(255, 255, 255));
        txtDiasGracia.setBorder(null);
        txtDiasGracia.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtDiasGracia, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 200, 160, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Días de gracia:");
        pnlBackground.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, 170, -1));

        lblMultaAcum.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMultaAcum.setForeground(new java.awt.Color(255, 255, 255));
        lblMultaAcum.setText("La multa es acumulativa:");
        pnlBackground.add(lblMultaAcum, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 230, 170, -1));

        jPanel1.setBackground(new java.awt.Color(48, 51, 70));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        pnlBackground.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 550, 800, 30));

        cmbAcumulativa.setBackground(new java.awt.Color(48, 51, 70));
        cmbAcumulativa.setForeground(new java.awt.Color(255, 255, 255));
        cmbAcumulativa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sí", "No" }));
        cmbAcumulativa.setBorder(null);
        pnlBackground.add(cmbAcumulativa, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 250, 160, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        try {

            double montoBase = Double.parseDouble(
              txtMontoBase.getText().trim()
            );

            double montoPorDia = Double.parseDouble(
              txtMontoXDia.getText().trim()
            );

            int diasGracia = Integer.parseInt(
              txtDiasGracia.getText().trim()
            );

            boolean acumulativa
              = cmbAcumulativa.getSelectedItem().equals("Sí");

            ConfiguracionMorosidad config
              = new ConfiguracionMorosidad();

            config.setMontoBase(montoBase);
            config.setMontoPorDia(montoPorDia);
            config.setDiasGracia(diasGracia);
            config.setAcumulativa(acumulativa);

            configuracionService.guardarConfiguracion(config);

            JOptionPane.showMessageDialog(
              this,
              "Configuración de morosidad guardada correctamente",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );

            cargarConfiguracion();

        } catch (Exception ex) {

            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnGuardarActionPerformed
    private void cargarConfiguracion() {

        try {

            ConfiguracionMorosidad config
              = configuracionService.obtenerConfiguracion();

            if (config != null) {

                txtMontoBase.setText(
                  String.valueOf(config.getMontoBase())
                );

                txtMontoXDia.setText(
                  String.valueOf(config.getMontoPorDia())
                );

                txtDiasGracia.setText(
                  String.valueOf(config.getDiasGracia())
                );

                if (config.isAcumulativa()) {
                    cmbAcumulativa.setSelectedItem("Sí");
                } else {
                    cmbAcumulativa.setSelectedItem("No");
                }
            }
        } catch (Exception ex) {

            Util.ErrorHandler.manejar(this, ex);
        }
    }
    private void limpiarCampos() {

        txtMontoBase.setText("");
        txtMontoXDia.setText("");
        txtDiasGracia.setText("");

        txtMontoBase.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JComboBox<String> cmbAcumulativa;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblConfigMorosidad;
    private javax.swing.JLabel lblMultaAcum;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JTextField txtDiasGracia;
    private javax.swing.JTextField txtMontoBase;
    private javax.swing.JTextField txtMontoXDia;
    // End of variables declaration//GEN-END:variables
}
