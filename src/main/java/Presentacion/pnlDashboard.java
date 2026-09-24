package Presentacion;
import Service.DashboardService;
import java.util.Map;

public class pnlDashboard extends javax.swing.JPanel {

    private final DashboardService dashboardService;

    public pnlDashboard() {
        initComponents();

        dashboardService = new DashboardService();

        cargarMetricas();
    }

    private void cargarMetricas() {

        try {

            Map<String, Integer> metricas
              = dashboardService.obtenerMetricas();

            lblCantLibros.setText(
              String.valueOf(metricas.get("total_libros"))
            );

            lblTotalPrestamos.setText(
              String.valueOf(metricas.get("total_prestamos"))
            );

            lblCantClientes.setText(
              String.valueOf(metricas.get("total_clientes"))
            );
            
            lblTotalAutores.setText(
              String.valueOf(metricas.get("total_autores"))
            );

            lblCantEditoriales.setText(
              String.valueOf(metricas.get("total_editoriales"))
            );
            
            lblMorosos.setText(
              String.valueOf(metricas.get("total_morosos"))
            );
            
            lblTotalLibrosPrestados.setText(
              String.valueOf(metricas.get("libros_prestados"))
            );
        } catch (RuntimeException e) {

            javax.swing.JOptionPane.showMessageDialog(
              this,
              e.getMessage(),
              "Error",
              javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelContenedor = new javax.swing.JPanel();
        panelContenedor1 = new javax.swing.JPanel();
        panelContenedor2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        pnlInferior8 = new javax.swing.JPanel();
        lblInicio7 = new javax.swing.JLabel();
        lblInicio8 = new javax.swing.JLabel();
        pnl1 = new javax.swing.JPanel();
        lblTotalLibros = new javax.swing.JLabel();
        pnl4 = new javax.swing.JPanel();
        lblTotalClientes = new javax.swing.JLabel();
        pnl8 = new javax.swing.JPanel();
        lblCantClientes = new javax.swing.JLabel();
        pnlInferior18 = new javax.swing.JPanel();
        lblInicio18 = new javax.swing.JLabel();
        pnlInferior19 = new javax.swing.JPanel();
        lblCantidadAutores = new javax.swing.JLabel();
        pnlInferior22 = new javax.swing.JPanel();
        lblCantLibros = new javax.swing.JLabel();
        pnlInferior23 = new javax.swing.JPanel();
        lblTotalPrestamos = new javax.swing.JLabel();
        pnlInferior24 = new javax.swing.JPanel();
        lblTotalAutores = new javax.swing.JLabel();
        pnl5 = new javax.swing.JPanel();
        lblEditoriales = new javax.swing.JLabel();
        pnl9 = new javax.swing.JPanel();
        lblCantEditoriales = new javax.swing.JLabel();
        pnl10 = new javax.swing.JPanel();
        lblMorosos = new javax.swing.JLabel();
        lblTotalLibros1 = new javax.swing.JLabel();
        pnlInferior26 = new javax.swing.JPanel();
        lblTotalLibrosPrestados = new javax.swing.JLabel();
        lblTotalLibros2 = new javax.swing.JLabel();

        panelContenedor.setBackground(new java.awt.Color(23, 25, 40));
        panelContenedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelContenedor1.setBackground(new java.awt.Color(23, 25, 40));
        panelContenedor1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelContenedor2.setBackground(new java.awt.Color(23, 25, 40));
        panelContenedor2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(48, 51, 70));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 800, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 20, Short.MAX_VALUE)
        );

        panelContenedor2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 570, 800, 20));

        pnlInferior8.setBackground(new java.awt.Color(37, 40, 55));

        lblInicio7.setFont(new java.awt.Font("Segoe UI", 3, 36)); // NOI18N
        lblInicio7.setForeground(new java.awt.Color(255, 255, 255));
        lblInicio7.setText("BiblioDesk");

        lblInicio8.setFont(new java.awt.Font("Segoe UI", 3, 24)); // NOI18N
        lblInicio8.setForeground(new java.awt.Color(255, 255, 255));
        lblInicio8.setText("Dashboard");

        javax.swing.GroupLayout pnlInferior8Layout = new javax.swing.GroupLayout(pnlInferior8);
        pnlInferior8.setLayout(pnlInferior8Layout);
        pnlInferior8Layout.setHorizontalGroup(
            pnlInferior8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior8Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lblInicio7, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 118, Short.MAX_VALUE)
                .addComponent(lblInicio8)
                .addGap(37, 37, 37))
        );
        pnlInferior8Layout.setVerticalGroup(
            pnlInferior8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlInferior8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblInicio7)
                    .addComponent(lblInicio8))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnlInferior8, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 20, 500, 60));

        pnl1.setBackground(new java.awt.Color(37, 40, 55));

        lblTotalLibros.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTotalLibros.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalLibros.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalLibros.setText("Cant. Total Libros:");

        javax.swing.GroupLayout pnl1Layout = new javax.swing.GroupLayout(pnl1);
        pnl1.setLayout(pnl1Layout);
        pnl1Layout.setHorizontalGroup(
            pnl1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl1Layout.createSequentialGroup()
                .addContainerGap(44, Short.MAX_VALUE)
                .addComponent(lblTotalLibros, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnl1Layout.setVerticalGroup(
            pnl1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalLibros)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnl1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 140, 320, 50));

        pnl4.setBackground(new java.awt.Color(37, 40, 55));

        lblTotalClientes.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTotalClientes.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalClientes.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalClientes.setText("Cant. Total Clientes:");

        javax.swing.GroupLayout pnl4Layout = new javax.swing.GroupLayout(pnl4);
        pnl4.setLayout(pnl4Layout);
        pnl4Layout.setHorizontalGroup(
            pnl4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl4Layout.createSequentialGroup()
                .addContainerGap(88, Short.MAX_VALUE)
                .addComponent(lblTotalClientes)
                .addContainerGap())
        );
        pnl4Layout.setVerticalGroup(
            pnl4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalClientes)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnl4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 320, 50));

        pnl8.setBackground(new java.awt.Color(37, 40, 55));

        lblCantClientes.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        lblCantClientes.setForeground(new java.awt.Color(58, 39, 154));
        lblCantClientes.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCantClientes.setText("BiblioDesk");

        javax.swing.GroupLayout pnl8Layout = new javax.swing.GroupLayout(pnl8);
        pnl8.setLayout(pnl8Layout);
        pnl8Layout.setHorizontalGroup(
            pnl8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl8Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblCantClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
        );
        pnl8Layout.setVerticalGroup(
            pnl8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblCantClientes, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        panelContenedor2.add(pnl8, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 410, 210, 50));

        pnlInferior18.setBackground(new java.awt.Color(37, 40, 55));

        lblInicio18.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblInicio18.setForeground(new java.awt.Color(255, 255, 255));
        lblInicio18.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblInicio18.setText("Cant. Total Préstamos:");

        javax.swing.GroupLayout pnlInferior18Layout = new javax.swing.GroupLayout(pnlInferior18);
        pnlInferior18.setLayout(pnlInferior18Layout);
        pnlInferior18Layout.setHorizontalGroup(
            pnlInferior18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInferior18Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(lblInicio18, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlInferior18Layout.setVerticalGroup(
            pnlInferior18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior18Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblInicio18)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnlInferior18, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 320, 50));

        pnlInferior19.setBackground(new java.awt.Color(37, 40, 55));

        lblCantidadAutores.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblCantidadAutores.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidadAutores.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblCantidadAutores.setText("Cant.  Total Autores:");

        javax.swing.GroupLayout pnlInferior19Layout = new javax.swing.GroupLayout(pnlInferior19);
        pnlInferior19.setLayout(pnlInferior19Layout);
        pnlInferior19Layout.setHorizontalGroup(
            pnlInferior19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInferior19Layout.createSequentialGroup()
                .addContainerGap(29, Short.MAX_VALUE)
                .addComponent(lblCantidadAutores, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlInferior19Layout.setVerticalGroup(
            pnlInferior19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior19Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCantidadAutores)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnlInferior19, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 320, 50));

        pnlInferior22.setBackground(new java.awt.Color(37, 40, 55));

        lblCantLibros.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        lblCantLibros.setForeground(new java.awt.Color(58, 39, 154));
        lblCantLibros.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCantLibros.setText("BiblioDesk");

        javax.swing.GroupLayout pnlInferior22Layout = new javax.swing.GroupLayout(pnlInferior22);
        pnlInferior22.setLayout(pnlInferior22Layout);
        pnlInferior22Layout.setHorizontalGroup(
            pnlInferior22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInferior22Layout.createSequentialGroup()
                .addContainerGap(29, Short.MAX_VALUE)
                .addComponent(lblCantLibros, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );
        pnlInferior22Layout.setVerticalGroup(
            pnlInferior22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior22Layout.createSequentialGroup()
                .addComponent(lblCantLibros, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnlInferior22, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 140, 210, 50));

        pnlInferior23.setBackground(new java.awt.Color(37, 40, 55));

        lblTotalPrestamos.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        lblTotalPrestamos.setForeground(new java.awt.Color(58, 39, 154));
        lblTotalPrestamos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalPrestamos.setText("BiblioDesk");

        javax.swing.GroupLayout pnlInferior23Layout = new javax.swing.GroupLayout(pnlInferior23);
        pnlInferior23.setLayout(pnlInferior23Layout);
        pnlInferior23Layout.setHorizontalGroup(
            pnlInferior23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior23Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblTotalPrestamos, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
        );
        pnlInferior23Layout.setVerticalGroup(
            pnlInferior23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblTotalPrestamos, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        panelContenedor2.add(pnlInferior23, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 230, 210, 50));

        pnlInferior24.setBackground(new java.awt.Color(37, 40, 55));

        lblTotalAutores.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        lblTotalAutores.setForeground(new java.awt.Color(58, 39, 154));
        lblTotalAutores.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalAutores.setText("BiblioDesk");

        javax.swing.GroupLayout pnlInferior24Layout = new javax.swing.GroupLayout(pnlInferior24);
        pnlInferior24.setLayout(pnlInferior24Layout);
        pnlInferior24Layout.setHorizontalGroup(
            pnlInferior24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior24Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblTotalAutores, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
        );
        pnlInferior24Layout.setVerticalGroup(
            pnlInferior24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblTotalAutores, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        panelContenedor2.add(pnlInferior24, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 320, 210, 50));

        pnl5.setBackground(new java.awt.Color(37, 40, 55));

        lblEditoriales.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblEditoriales.setForeground(new java.awt.Color(255, 255, 255));
        lblEditoriales.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblEditoriales.setText("Cant. Editoriales:");
        lblEditoriales.setToolTipText("");

        javax.swing.GroupLayout pnl5Layout = new javax.swing.GroupLayout(pnl5);
        pnl5.setLayout(pnl5Layout);
        pnl5Layout.setHorizontalGroup(
            pnl5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl5Layout.createSequentialGroup()
                .addContainerGap(124, Short.MAX_VALUE)
                .addComponent(lblEditoriales)
                .addContainerGap())
        );
        pnl5Layout.setVerticalGroup(
            pnl5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblEditoriales)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnl5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 500, 320, 50));

        pnl9.setBackground(new java.awt.Color(37, 40, 55));

        lblCantEditoriales.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        lblCantEditoriales.setForeground(new java.awt.Color(58, 39, 154));
        lblCantEditoriales.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCantEditoriales.setText("BiblioDesk");

        javax.swing.GroupLayout pnl9Layout = new javax.swing.GroupLayout(pnl9);
        pnl9.setLayout(pnl9Layout);
        pnl9Layout.setHorizontalGroup(
            pnl9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl9Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblCantEditoriales, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
        );
        pnl9Layout.setVerticalGroup(
            pnl9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblCantEditoriales, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
        );

        panelContenedor2.add(pnl9, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 500, -1, 50));

        pnl10.setBackground(new java.awt.Color(37, 40, 55));

        lblMorosos.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        lblMorosos.setForeground(new java.awt.Color(58, 39, 154));
        lblMorosos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMorosos.setText("BiblioDesk");

        lblTotalLibros1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotalLibros1.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalLibros1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalLibros1.setText("Total clientes morosos:");

        javax.swing.GroupLayout pnl10Layout = new javax.swing.GroupLayout(pnl10);
        pnl10.setLayout(pnl10Layout);
        pnl10Layout.setHorizontalGroup(
            pnl10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnl10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalLibros1, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl10Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblMorosos, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        pnl10Layout.setVerticalGroup(
            pnl10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnl10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalLibros1)
                .addGap(45, 45, 45)
                .addComponent(lblMorosos)
                .addContainerGap(61, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnl10, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 140, 210, 180));

        pnlInferior26.setBackground(new java.awt.Color(37, 40, 55));

        lblTotalLibrosPrestados.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        lblTotalLibrosPrestados.setForeground(new java.awt.Color(58, 39, 154));
        lblTotalLibrosPrestados.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalLibrosPrestados.setText("BiblioDesk");

        lblTotalLibros2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotalLibros2.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalLibros2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalLibros2.setText("Total libros prestados:");

        javax.swing.GroupLayout pnlInferior26Layout = new javax.swing.GroupLayout(pnlInferior26);
        pnlInferior26.setLayout(pnlInferior26Layout);
        pnlInferior26Layout.setHorizontalGroup(
            pnlInferior26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior26Layout.createSequentialGroup()
                .addGroup(pnlInferior26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblTotalLibrosPrestados, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTotalLibros2, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 25, Short.MAX_VALUE))
        );
        pnlInferior26Layout.setVerticalGroup(
            pnlInferior26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior26Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalLibros2)
                .addGap(45, 45, 45)
                .addComponent(lblTotalLibrosPrestados, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(72, Short.MAX_VALUE))
        );

        panelContenedor2.add(pnlInferior26, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 360, 210, 190));

        panelContenedor1.add(panelContenedor2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        panelContenedor.add(panelContenedor1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelContenedor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelContenedor, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel lblCantClientes;
    private javax.swing.JLabel lblCantEditoriales;
    private javax.swing.JLabel lblCantLibros;
    private javax.swing.JLabel lblCantidadAutores;
    private javax.swing.JLabel lblEditoriales;
    private javax.swing.JLabel lblInicio18;
    private javax.swing.JLabel lblInicio7;
    private javax.swing.JLabel lblInicio8;
    private javax.swing.JLabel lblMorosos;
    private javax.swing.JLabel lblTotalAutores;
    private javax.swing.JLabel lblTotalClientes;
    private javax.swing.JLabel lblTotalLibros;
    private javax.swing.JLabel lblTotalLibros1;
    private javax.swing.JLabel lblTotalLibros2;
    private javax.swing.JLabel lblTotalLibrosPrestados;
    private javax.swing.JLabel lblTotalPrestamos;
    private javax.swing.JPanel panelContenedor;
    private javax.swing.JPanel panelContenedor1;
    private javax.swing.JPanel panelContenedor2;
    private javax.swing.JPanel pnl1;
    private javax.swing.JPanel pnl10;
    private javax.swing.JPanel pnl4;
    private javax.swing.JPanel pnl5;
    private javax.swing.JPanel pnl8;
    private javax.swing.JPanel pnl9;
    private javax.swing.JPanel pnlInferior18;
    private javax.swing.JPanel pnlInferior19;
    private javax.swing.JPanel pnlInferior22;
    private javax.swing.JPanel pnlInferior23;
    private javax.swing.JPanel pnlInferior24;
    private javax.swing.JPanel pnlInferior26;
    private javax.swing.JPanel pnlInferior8;
    // End of variables declaration//GEN-END:variables
}
