package Presentacion;

import Model.Autor;
import Model.Libro;
import Model.MovimientoInventario;
import Service.AutorService;
import Service.LibroService;
import Service.MovimientoInventarioService;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class pnlMovimientosInventario extends javax.swing.JPanel {

    private LibroService libroService;
    private AutorService autorService;
    private MovimientoInventarioService movimientoService;
    private Libro libroSeleccionado;
    private JDateChooser fechaFiltro;

    public pnlMovimientosInventario() {
        initComponents();
        libroService = new LibroService();
        autorService = new AutorService();
        movimientoService = new MovimientoInventarioService();
        crearCalendarioFiltro();

        tblMovimientoInventario.getTableHeader().setBackground(
          new Color(80, 67, 158)
        );

        tblMovimientoInventario.getTableHeader().setForeground(
          new Color(245, 247, 250)
        );
        cargarTabla();

        // Buscar libro al presionar ENTER
        txtISBN.addActionListener(e -> cargarDatosLibro());
    }
    
    private void cargarTabla() {
        try {
            List<MovimientoInventario> lista = movimientoService.listarMovimientos();
            cargarTabla(lista);
        } catch (Exception e) {
            cargarTabla(new java.util.ArrayList<>());
        }
    }

    private void crearCalendarioFiltro() {
        fechaFiltro = new JDateChooser();
        fechaFiltro.setDateFormatString("dd/MM/yyyy");
        // Se añade dentro del panel de filtros (jPanel2)
        jPanel2.add(
          fechaFiltro,
          new org.netbeans.lib.awtextra.AbsoluteConstraints(
            415, 5, 95, 20
          )
        );
    }

    private void cargarDatosLibro() {
        String isbn = txtISBN.getText().trim();
        libroSeleccionado = null;

        if (isbn.isEmpty()) {

            txtTitulo.setText("");
            txtAutor.setText("");

            return;
        }
        Libro libro = libroService.buscarLibro(isbn);

        if (libro != null) {

            libroSeleccionado = libro;

            txtTitulo.setText(
              libro.getTitulo()
            );

            Autor autor = autorService.buscarAutor(
              libro.getAutorId()
            );

            if (autor != null) {

                txtAutor.setText(
                  autor.getNombre() + " "
                  + autor.getPrimerApellido() + " "
                  + autor.getSegundoApellido()
                );
            } else {

                txtAutor.setText("Sin autor");
            }
        } else {

            txtTitulo.setText("");
            txtAutor.setText("");

            JOptionPane.showMessageDialog(
              this,
              "No existe un libro con ese ISBN",
              "Advertencia",
              JOptionPane.WARNING_MESSAGE
            );
        }
    }

   private void cargarTabla(List<MovimientoInventario> listaMovimientos) {
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ISBN");
        modelo.addColumn("Libro");
        modelo.addColumn("Autor");
        modelo.addColumn("Tipo");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Fecha");
        modelo.addColumn("Motivo");

        if (listaMovimientos != null) {
            for (MovimientoInventario m : listaMovimientos) {
                Libro libro = libroService.buscarLibro(m.getLibroIsbn());
                String titulo = "Desconocido";
                String autorNombre = "Sin autor";

                if (libro != null) {
                    titulo = libro.getTitulo();
                    Autor autor = autorService.buscarAutor(libro.getAutorId());
                    if (autor != null) {
                        autorNombre = autor.getNombre() + " " + autor.getPrimerApellido() + " " + autor.getSegundoApellido();
                    }
                }

                modelo.addRow(new Object[]{
                    m.getLibroIsbn(),
                    titulo,
                    autorNombre,
                    m.getTipo(),
                    m.getCantidad(),
                    m.getFecha(),
                    m.getMotivo()
                });
            }
        }
        tblMovimientoInventario.setModel(modelo);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlPrincipal = new javax.swing.JPanel();
        btnLimpiar = new javax.swing.JButton();
        btnRegistrarMovimiento = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMovimientoInventario = new javax.swing.JTable();
        lblMovimientosInventario = new javax.swing.JLabel();
        txtMotivo = new javax.swing.JTextField();
        txtAutor = new javax.swing.JTextField();
        txtCantidad = new javax.swing.JTextField();
        lblMotivo = new javax.swing.JLabel();
        lblAutor = new javax.swing.JLabel();
        lblTipo = new javax.swing.JLabel();
        lblCantidad = new javax.swing.JLabel();
        txtISBN = new javax.swing.JTextField();
        lblISBN = new javax.swing.JLabel();
        txtTitulo = new javax.swing.JTextField();
        lblTitulo = new javax.swing.JLabel();
        cmbTipo = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        lblNombreFiltro = new javax.swing.JLabel();
        txtIsbnFilter = new javax.swing.JTextField();
        txtNombreFilter = new javax.swing.JTextField();
        lblIsbnFilter = new javax.swing.JLabel();
        btnFiltrar = new javax.swing.JButton();
        cmbTipo1 = new javax.swing.JComboBox<>();
        lblTipo1 = new javax.swing.JLabel();

        pnlPrincipal.setBackground(new java.awt.Color(23, 25, 40));
        pnlPrincipal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        btnRegistrarMovimiento.setBackground(new java.awt.Color(114, 93, 214));
        btnRegistrarMovimiento.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnRegistrarMovimiento.setForeground(new java.awt.Color(255, 255, 255));
        btnRegistrarMovimiento.setText("Registrar movimiento");
        btnRegistrarMovimiento.setBorder(null);
        btnRegistrarMovimiento.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRegistrarMovimiento.setFocusPainted(false);
        btnRegistrarMovimiento.setFocusable(false);
        btnRegistrarMovimiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarMovimientoActionPerformed(evt);
            }
        });
        pnlPrincipal.add(btnRegistrarMovimiento, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 520, 160, 30));

        tblMovimientoInventario.setBackground(new java.awt.Color(37, 40, 55));
        tblMovimientoInventario.setForeground(new java.awt.Color(255, 255, 255));
        tblMovimientoInventario.setModel(new javax.swing.table.DefaultTableModel(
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
        tblMovimientoInventario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblMovimientoInventario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblMovimientoInventarioMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblMovimientoInventario);

        pnlPrincipal.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 610, 410));

        lblMovimientosInventario.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblMovimientosInventario.setForeground(new java.awt.Color(255, 255, 255));
        lblMovimientosInventario.setText("Movimientos inventario");
        pnlPrincipal.add(lblMovimientosInventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 210, -1));

        txtMotivo.setBackground(new java.awt.Color(48, 51, 70));
        txtMotivo.setForeground(new java.awt.Color(255, 255, 255));
        txtMotivo.setBorder(null);
        txtMotivo.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtMotivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 390, 160, -1));

        txtAutor.setBackground(new java.awt.Color(48, 51, 70));
        txtAutor.setForeground(new java.awt.Color(255, 255, 255));
        txtAutor.setBorder(null);
        txtAutor.setEnabled(false);
        pnlPrincipal.add(txtAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 260, 160, -1));

        txtCantidad.setBackground(new java.awt.Color(48, 51, 70));
        txtCantidad.setForeground(new java.awt.Color(255, 255, 255));
        txtCantidad.setBorder(null);
        txtCantidad.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 350, 160, -1));

        lblMotivo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMotivo.setForeground(new java.awt.Color(255, 255, 255));
        lblMotivo.setText("Motivo:");
        pnlPrincipal.add(lblMotivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 370, 130, -1));

        lblAutor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAutor.setForeground(new java.awt.Color(255, 255, 255));
        lblAutor.setText("Autor:");
        pnlPrincipal.add(lblAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 240, 60, -1));

        lblTipo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTipo.setForeground(new java.awt.Color(255, 255, 255));
        lblTipo.setText("Tipo:");
        pnlPrincipal.add(lblTipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 280, 60, -1));

        lblCantidad.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCantidad.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidad.setText("Cantidad:");
        pnlPrincipal.add(lblCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 330, 110, -1));

        txtISBN.setBackground(new java.awt.Color(48, 51, 70));
        txtISBN.setForeground(new java.awt.Color(255, 255, 255));
        txtISBN.setBorder(null);
        txtISBN.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlPrincipal.add(txtISBN, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 180, 160, -1));

        lblISBN.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblISBN.setForeground(new java.awt.Color(255, 255, 255));
        lblISBN.setText("ISBN:");
        pnlPrincipal.add(lblISBN, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 160, 60, -1));

        txtTitulo.setBackground(new java.awt.Color(48, 51, 70));
        txtTitulo.setForeground(new java.awt.Color(255, 255, 255));
        txtTitulo.setBorder(null);
        txtTitulo.setEnabled(false);
        pnlPrincipal.add(txtTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 220, 160, -1));

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Titulo:");
        pnlPrincipal.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 200, 60, -1));

        cmbTipo.setBackground(new java.awt.Color(48, 51, 70));
        cmbTipo.setForeground(new java.awt.Color(255, 255, 255));
        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Entrada", "Salida" }));
        cmbTipo.setBorder(null);
        pnlPrincipal.add(cmbTipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 300, 160, -1));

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

        cmbTipo1.setBackground(new java.awt.Color(48, 51, 70));
        cmbTipo1.setForeground(new java.awt.Color(255, 255, 255));
        cmbTipo1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Entrada", "Salida" }));
        cmbTipo1.setBorder(null);

        lblTipo1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTipo1.setForeground(new java.awt.Color(255, 255, 255));
        lblTipo1.setText("Tipo:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblIsbnFilter)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtIsbnFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(lblNombreFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombreFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(lblTipo1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbTipo1, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69)
                .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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
                    .addComponent(lblIsbnFilter)
                    .addComponent(cmbTipo1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTipo1))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        pnlPrincipal.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 610, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 809, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 581, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void limpiarCampos() {
        // Limpiar formulario de registro
        txtISBN.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtCantidad.setText("");
        txtMotivo.setText("");
        cmbTipo.setSelectedIndex(0);
        libroSeleccionado = null;
        
        // Limpiar barra de filtros (jPanel2)
        txtIsbnFilter.setText("");
        txtNombreFilter.setText("");
        cmbTipo1.setSelectedIndex(0);
        if (fechaFiltro != null) {
            fechaFiltro.setDate(null); // O puedes dejar new java.util.Date() si prefieres la fecha actual
        }
        
        // Recargar la tabla completa por defecto
        cargarTabla();
    }
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnRegistrarMovimientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarMovimientoActionPerformed
        try {

            String isbn = txtISBN.getText().trim();

            if (isbn.isEmpty()) {

                JOptionPane.showMessageDialog(
                  this,
                  "Debe ingresar un ISBN",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            if (libroSeleccionado == null) {

                JOptionPane.showMessageDialog(
                  this,
                  "Debe seleccionar un libro",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            if (txtCantidad.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                  this,
                  "Ingrese una cantidad",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int cantidad = Integer.parseInt(
              txtCantidad.getText().trim()
            );

            if (cantidad <= 0) {

                JOptionPane.showMessageDialog(
                  this,
                  "La cantidad debe ser mayor que cero",
                  "Advertencia",
                  JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            MovimientoInventario movimiento
              = new MovimientoInventario();

            movimiento.setLibroIsbn(
              libroSeleccionado.getIsbn()
            );

            movimiento.setTipo(
              cmbTipo.getSelectedItem().toString()
            );

            movimiento.setCantidad(
              cantidad
            );

            movimiento.setFecha(
              LocalDate.now().toString()
            );

            movimiento.setMotivo(
              txtMotivo.getText().trim()
            );

            boolean resultado
              = movimientoService.registrarMovimiento(
                movimiento
              );
            if (resultado) {

                JOptionPane.showMessageDialog(
                  this,
                  "Movimiento registrado correctamente.",
                  "Éxito",
                  JOptionPane.INFORMATION_MESSAGE
                );
                limpiarCampos();
                cargarTabla();
            }
        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
              this,
              "La cantidad debe ser un número válido.",
              "Advertencia",
              JOptionPane.WARNING_MESSAGE
            );
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(
              this,
              ex
            );
        }
    }//GEN-LAST:event_btnRegistrarMovimientoActionPerformed

    private void tblMovimientoInventarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblMovimientoInventarioMouseClicked

    }//GEN-LAST:event_tblMovimientoInventarioMouseClicked

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
       try {
            String isbn = txtIsbnFilter.getText().trim();
            String nombre = txtNombreFilter.getText().trim();
            String tipo = cmbTipo1.getSelectedItem().toString();

            if (!isbn.isEmpty()) {
                cargarTabla(movimientoService.buscarPorIsbn(isbn));
                return;
            }

            if (!nombre.isEmpty()) {
                cargarTabla(movimientoService.buscarPorNombre(nombre));
                return;
            }

            if (!tipo.equals("Todos")) {
                cargarTabla(movimientoService.buscarPorTipo(tipo));
                return;
            }

            // Si se seleccionó una fecha en el filtro, puedes procesarla aquí:
            if (fechaFiltro.getDate() != null) {
                LocalDate fechaSeleccionada = fechaFiltro.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                // Ejemplo si tu servicio soporta filtrar por fecha:
                // cargarTabla(movimientoService.buscarPorFecha(fechaSeleccionada.toString()));
            }

            cargarTabla();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al filtrar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnFiltrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnRegistrarMovimiento;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JComboBox<String> cmbTipo1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAutor;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblISBN;
    private javax.swing.JLabel lblIsbnFilter;
    private javax.swing.JLabel lblMotivo;
    private javax.swing.JLabel lblMovimientosInventario;
    private javax.swing.JLabel lblNombreFiltro;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblTipo1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JTable tblMovimientoInventario;
    private javax.swing.JTextField txtAutor;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtISBN;
    private javax.swing.JTextField txtIsbnFilter;
    private javax.swing.JTextField txtMotivo;
    private javax.swing.JTextField txtNombreFilter;
    private javax.swing.JTextField txtTitulo;
    // End of variables declaration//GEN-END:variables
}
