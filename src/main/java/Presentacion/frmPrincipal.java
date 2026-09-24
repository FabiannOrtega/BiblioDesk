package Presentacion;
import java.awt.BorderLayout;
import javax.swing.JOptionPane;

public class frmPrincipal extends javax.swing.JFrame {

    int xMouse, yMouse;

    public frmPrincipal() {
        setUndecorated(true);
        initComponents();
        this.setLocationRelativeTo(null);

        mnuMinimizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                setState(ICONIFIED);
            }
        });
        // -------- Listener para los Jmenu directos --------
        mnuSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mnuSalirActionPerformed(null);
            }
        });
        // ----------------------------------------

        // Esto permite arrastrar la ventana desde la barra de menÃº (mnuBar)
        mnuBar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                xMouse = evt.getX();
                yMouse = evt.getY();
            }
        });

        mnuBar.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                int x = evt.getXOnScreen();
                int y = evt.getYOnScreen();
                setLocation(x - xMouse, y - yMouse);
            }
        });
        // ----------------------------------------
    }

    private void mostrarPanel(javax.swing.JPanel panel) {
        panelContenedor.removeAll();
        panelContenedor.setLayout(new BorderLayout());
        panelContenedor.add(panel, BorderLayout.CENTER);
        panelContenedor.revalidate();
        panelContenedor.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu1 = new javax.swing.JMenu();
        panelContenedor = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        pnlInferior2 = new javax.swing.JPanel();
        lblInicio2 = new javax.swing.JLabel();
        mnuBar = new javax.swing.JMenuBar();
        mnuInicio = new javax.swing.JMenu();
        menuMantenimientos = new javax.swing.JMenu();
        mnuUsuarios = new javax.swing.JMenuItem();
        mnuLibros = new javax.swing.JMenuItem();
        mnuEditoriales = new javax.swing.JMenuItem();
        mnuClientes = new javax.swing.JMenuItem();
        mnuCategoria = new javax.swing.JMenuItem();
        mnuAutores = new javax.swing.JMenuItem();
        mnuInventario = new javax.swing.JMenu();
        mnuMovimientos = new javax.swing.JMenuItem();
        mnuConsult = new javax.swing.JMenuItem();
        mnuLib = new javax.swing.JMenu();
        mnuPrestamos = new javax.swing.JMenuItem();
        mnuConfig = new javax.swing.JMenu();
        mnuConfigMorosidad = new javax.swing.JMenuItem();
        mnuMorosidad = new javax.swing.JMenu();
        mnuConsultaClientesMorosos = new javax.swing.JMenuItem();
        mnuMinimizar = new javax.swing.JMenu();
        mnuSalir = new javax.swing.JMenu();

        jMenu1.setText("jMenu1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelContenedor.setBackground(new java.awt.Color(23, 25, 40));
        panelContenedor.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        panelContenedor.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 560, 800, 30));

        pnlInferior2.setBackground(new java.awt.Color(37, 40, 55));

        lblInicio2.setFont(new java.awt.Font("Segoe UI", 3, 36)); // NOI18N
        lblInicio2.setForeground(new java.awt.Color(255, 255, 255));
        lblInicio2.setText("Bienvenido");

        javax.swing.GroupLayout pnlInferior2Layout = new javax.swing.GroupLayout(pnlInferior2);
        pnlInferior2.setLayout(pnlInferior2Layout);
        pnlInferior2Layout.setHorizontalGroup(
            pnlInferior2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlInferior2Layout.createSequentialGroup()
                .addContainerGap(302, Short.MAX_VALUE)
                .addComponent(lblInicio2, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlInferior2Layout.setVerticalGroup(
            pnlInferior2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlInferior2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblInicio2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelContenedor.add(pnlInferior2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 500, 60));

        mnuBar.setBackground(new java.awt.Color(114, 93, 214));
        mnuBar.setBorder(null);
        mnuBar.setForeground(new java.awt.Color(255, 255, 255));

        mnuInicio.setBackground(new java.awt.Color(80, 67, 158));
        mnuInicio.setForeground(new java.awt.Color(255, 255, 255));
        mnuInicio.setText("Dashboard");
        mnuInicio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuInicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                mnuInicioMouseClicked(evt);
            }
        });
        mnuBar.add(mnuInicio);

        menuMantenimientos.setBackground(new java.awt.Color(80, 67, 158));
        menuMantenimientos.setForeground(new java.awt.Color(255, 255, 255));
        menuMantenimientos.setText("Mantenimientos");
        menuMantenimientos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        menuMantenimientos.setFocusable(false);

        mnuUsuarios.setBackground(new java.awt.Color(80, 67, 158));
        mnuUsuarios.setForeground(new java.awt.Color(255, 255, 255));
        mnuUsuarios.setText("Usuarios");
        mnuUsuarios.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuUsuariosActionPerformed(evt);
            }
        });
        menuMantenimientos.add(mnuUsuarios);

        mnuLibros.setBackground(new java.awt.Color(80, 67, 158));
        mnuLibros.setForeground(new java.awt.Color(255, 255, 255));
        mnuLibros.setText("Libros");
        mnuLibros.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuLibros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuLibrosActionPerformed(evt);
            }
        });
        menuMantenimientos.add(mnuLibros);

        mnuEditoriales.setBackground(new java.awt.Color(80, 67, 158));
        mnuEditoriales.setForeground(new java.awt.Color(255, 255, 255));
        mnuEditoriales.setText("Editoriales");
        mnuEditoriales.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuEditoriales.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuEditorialesActionPerformed(evt);
            }
        });
        menuMantenimientos.add(mnuEditoriales);

        mnuClientes.setBackground(new java.awt.Color(80, 67, 158));
        mnuClientes.setForeground(new java.awt.Color(255, 255, 255));
        mnuClientes.setText("Clientes");
        mnuClientes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuClientesActionPerformed(evt);
            }
        });
        menuMantenimientos.add(mnuClientes);

        mnuCategoria.setBackground(new java.awt.Color(80, 67, 158));
        mnuCategoria.setForeground(new java.awt.Color(255, 255, 255));
        mnuCategoria.setText("Categorías");
        mnuCategoria.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuCategoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuCategoriaActionPerformed(evt);
            }
        });
        menuMantenimientos.add(mnuCategoria);

        mnuAutores.setBackground(new java.awt.Color(80, 67, 158));
        mnuAutores.setForeground(new java.awt.Color(255, 255, 255));
        mnuAutores.setText("Autores");
        mnuAutores.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuAutores.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAutoresActionPerformed(evt);
            }
        });
        menuMantenimientos.add(mnuAutores);

        mnuBar.add(menuMantenimientos);

        mnuInventario.setBackground(new java.awt.Color(80, 67, 158));
        mnuInventario.setForeground(new java.awt.Color(255, 255, 255));
        mnuInventario.setText("Inventario");
        mnuInventario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuInventario.setFocusable(false);

        mnuMovimientos.setBackground(new java.awt.Color(80, 67, 158));
        mnuMovimientos.setForeground(java.awt.Color.white);
        mnuMovimientos.setText("Movimientos");
        mnuMovimientos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuMovimientos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMovimientosActionPerformed(evt);
            }
        });
        mnuInventario.add(mnuMovimientos);

        mnuConsult.setBackground(new java.awt.Color(80, 67, 158));
        mnuConsult.setForeground(java.awt.Color.white);
        mnuConsult.setText("Consulta");
        mnuConsult.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuConsult.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuConsultActionPerformed(evt);
            }
        });
        mnuInventario.add(mnuConsult);

        mnuBar.add(mnuInventario);

        mnuLib.setBackground(new java.awt.Color(80, 67, 158));
        mnuLib.setForeground(new java.awt.Color(255, 255, 255));
        mnuLib.setText("Libros");
        mnuLib.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        mnuPrestamos.setBackground(new java.awt.Color(80, 67, 158));
        mnuPrestamos.setForeground(new java.awt.Color(255, 255, 255));
        mnuPrestamos.setText("Prestamos y devoluciones");
        mnuPrestamos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuPrestamos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuPrestamosActionPerformed(evt);
            }
        });
        mnuLib.add(mnuPrestamos);

        mnuBar.add(mnuLib);

        mnuConfig.setBackground(new java.awt.Color(80, 67, 158));
        mnuConfig.setForeground(new java.awt.Color(255, 255, 255));
        mnuConfig.setText("Configuración");
        mnuConfig.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuConfig.setFocusable(false);

        mnuConfigMorosidad.setBackground(new java.awt.Color(80, 67, 158));
        mnuConfigMorosidad.setForeground(new java.awt.Color(255, 255, 255));
        mnuConfigMorosidad.setText("Morosidad");
        mnuConfigMorosidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuConfigMorosidadActionPerformed(evt);
            }
        });
        mnuConfig.add(mnuConfigMorosidad);

        mnuBar.add(mnuConfig);

        mnuMorosidad.setBackground(new java.awt.Color(80, 67, 158));
        mnuMorosidad.setForeground(new java.awt.Color(255, 255, 255));
        mnuMorosidad.setText("Consulta");
        mnuMorosidad.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuMorosidad.setFocusable(false);

        mnuConsultaClientesMorosos.setBackground(new java.awt.Color(80, 67, 158));
        mnuConsultaClientesMorosos.setForeground(new java.awt.Color(255, 255, 255));
        mnuConsultaClientesMorosos.setText("Morosidad");
        mnuConsultaClientesMorosos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuConsultaClientesMorososActionPerformed(evt);
            }
        });
        mnuMorosidad.add(mnuConsultaClientesMorosos);

        mnuBar.add(mnuMorosidad);

        mnuMinimizar.setBackground(new java.awt.Color(80, 67, 158));
        mnuMinimizar.setForeground(new java.awt.Color(255, 255, 255));
        mnuMinimizar.setText("-");
        mnuMinimizar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuMinimizar.setFocusable(false);
        mnuMinimizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuMinimizarActionPerformed(evt);
            }
        });
        mnuBar.add(mnuMinimizar);

        mnuSalir.setBackground(new java.awt.Color(80, 67, 158));
        mnuSalir.setForeground(new java.awt.Color(255, 255, 255));
        mnuSalir.setText("x");
        mnuSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        mnuSalir.setFocusable(false);
        mnuSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuSalirActionPerformed(evt);
            }
        });
        mnuBar.add(mnuSalir);

        setJMenuBar(mnuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelContenedor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelContenedor, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mnuUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuUsuariosActionPerformed
        mostrarPanel(new pnlUsuarios());
    }//GEN-LAST:event_mnuUsuariosActionPerformed

    private void mnuLibrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuLibrosActionPerformed
        mostrarPanel(new pnlLibros());
    }//GEN-LAST:event_mnuLibrosActionPerformed

    private void mnuEditorialesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuEditorialesActionPerformed
        mostrarPanel(new pnlEditoriales());
    }//GEN-LAST:event_mnuEditorialesActionPerformed

    private void mnuClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuClientesActionPerformed
        mostrarPanel(new pnlClientes());

    }//GEN-LAST:event_mnuClientesActionPerformed

    private void mnuCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuCategoriaActionPerformed
        mostrarPanel(new pnlCategorias());
    }//GEN-LAST:event_mnuCategoriaActionPerformed

    private void mnuSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuSalirActionPerformed
        int opcion = JOptionPane.showConfirmDialog(
          this,
          "¿Desea salir del sistema?",
          "Confirmar salida",
          JOptionPane.YES_NO_OPTION
        );

        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_mnuSalirActionPerformed

    private void mnuMinimizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMinimizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mnuMinimizarActionPerformed

    private void mnuAutoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAutoresActionPerformed
        mostrarPanel(new pnlAutores());
    }//GEN-LAST:event_mnuAutoresActionPerformed

    private void mnuMovimientosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMovimientosActionPerformed
        mostrarPanel(new pnlMovimientosInventario());
    }//GEN-LAST:event_mnuMovimientosActionPerformed

    private void mnuConsultActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuConsultActionPerformed
        mostrarPanel(new pnlInventario());
    }//GEN-LAST:event_mnuConsultActionPerformed

    private void mnuPrestamosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuPrestamosActionPerformed
        mostrarPanel(new pnlPrestamos());
    }//GEN-LAST:event_mnuPrestamosActionPerformed

    private void mnuConfigMorosidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuConfigMorosidadActionPerformed
        mostrarPanel(new pnlConfigMorosidad());
    }//GEN-LAST:event_mnuConfigMorosidadActionPerformed

    private void mnuInicioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_mnuInicioMouseClicked
       mostrarPanel(new pnlDashboard());
    }//GEN-LAST:event_mnuInicioMouseClicked

    private void mnuConsultaClientesMorososActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuConsultaClientesMorososActionPerformed
        mostrarPanel(new pnlMorosos());
    }//GEN-LAST:event_mnuConsultaClientesMorososActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu jMenu1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblInicio2;
    private javax.swing.JMenu menuMantenimientos;
    private javax.swing.JMenuItem mnuAutores;
    private javax.swing.JMenuBar mnuBar;
    private javax.swing.JMenuItem mnuCategoria;
    private javax.swing.JMenuItem mnuClientes;
    private javax.swing.JMenu mnuConfig;
    private javax.swing.JMenuItem mnuConfigMorosidad;
    private javax.swing.JMenuItem mnuConsult;
    private javax.swing.JMenuItem mnuConsultaClientesMorosos;
    private javax.swing.JMenuItem mnuEditoriales;
    private javax.swing.JMenu mnuInicio;
    private javax.swing.JMenu mnuInventario;
    private javax.swing.JMenu mnuLib;
    private javax.swing.JMenuItem mnuLibros;
    private javax.swing.JMenu mnuMinimizar;
    private javax.swing.JMenu mnuMorosidad;
    private javax.swing.JMenuItem mnuMovimientos;
    private javax.swing.JMenuItem mnuPrestamos;
    private javax.swing.JMenu mnuSalir;
    private javax.swing.JMenuItem mnuUsuarios;
    private javax.swing.JPanel panelContenedor;
    private javax.swing.JPanel pnlInferior2;
    // End of variables declaration//GEN-END:variables
}
