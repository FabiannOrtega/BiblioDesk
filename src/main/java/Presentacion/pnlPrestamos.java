package Presentacion;

import Model.Sesion;
import Datos.ClienteDAO;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import com.toedter.calendar.JDateChooser;
import Service.PrestamoService;
import Service.LibroService;
import Model.Prestamo;
import Model.Libro;
import Model.Cliente;
import java.awt.Color;

public class pnlPrestamos extends javax.swing.JPanel {

    private JDateChooser fechaPrestamo;
    private JDateChooser fechaLimite;
    private PrestamoService prestamoService;
    private LibroService libroService;
    private String isbnSeleccionado;
    private ClienteDAO clienteDAO;

    public pnlPrestamos() {
        initComponents();
        tblPrestamos.getTableHeader().setBackground(new Color(80, 67, 158));
        tblPrestamos.getTableHeader().setForeground(new Color(245, 247, 250));
        tblLibros.getTableHeader().setBackground(new Color(80, 67, 158));
        tblLibros.getTableHeader().setForeground(new Color(245, 247, 250));
        prestamoService = new PrestamoService();
        libroService = new LibroService();
        clienteDAO = new ClienteDAO();
        crearCalendarios();
        cargarLibros();
        cargarPrestamos();
    }

    private void cargarLibros() {

        try {

            DefaultTableModel modelo
              = new DefaultTableModel();

            modelo.addColumn("ISBN");
            modelo.addColumn("Título");
            modelo.addColumn("Autor");
            modelo.addColumn("Existencias");
            modelo.addColumn("Disponibles");

            List<Libro> lista
              = libroService.listarLibros();

            for (Libro libro : lista) {

                Object[] fila = {
                    libro.getIsbn(),
                    libro.getTitulo(),
                    libro.getAutorNombre(),
                    libro.getExistencias(),
                    libro.getDisponibles()
                };

                modelo.addRow(fila);
            }
            tblLibros.setModel(modelo);
        } catch (Exception ex) {

            Util.ErrorHandler.manejar(
              this,
              ex
            );
        }
    }

    // ==========================================
// FILTRAR LIBROS
// ==========================================
    private void filtrarLibros() {
        try {
            String isbn = txtIsbnFilter.getText().trim();
            String nombre = txtNombreLibroFilter.getText().trim();

            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("ISBN");
            modelo.addColumn("Título");
            modelo.addColumn("Autor");
            modelo.addColumn("Existencias");
            modelo.addColumn("Disponibles");

            List<Libro> lista = libroService.listarLibros();

            for (Libro libro : lista) {
                boolean coincideIsbn = isbn.isEmpty()
                  || libro.getIsbn().toLowerCase().contains(isbn.toLowerCase());

                boolean coincideNombre = nombre.isEmpty()
                  || libro.getTitulo().toLowerCase().contains(nombre.toLowerCase());

                if (coincideIsbn && coincideNombre) {
                    Object[] fila = {
                        libro.getIsbn(),
                        libro.getTitulo(),
                        libro.getAutorNombre(),
                        libro.getExistencias(),
                        libro.getDisponibles()
                    };

                    modelo.addRow(fila);
                }
            }

            tblLibros.setModel(modelo);

        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }

// ==========================================
// FILTRAR CLIENTE / PRÉSTAMOS
// ==========================================
    private void filtrarPrestamosPorCliente() {
        try {
            String cedula = txtCedulaFilter.getText().trim();

            if (cedula.isEmpty()) {
                cargarPrestamos();
                return;
            }

            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("Id préstamo");
            modelo.addColumn("Cliente");
            modelo.addColumn("ISBN");
            modelo.addColumn("Fecha préstamo");
            modelo.addColumn("Fecha límite");
            modelo.addColumn("Estado");

            List<Prestamo> lista = prestamoService.listarPrestamos();

            for (Prestamo p : lista) {
                if (p.getClienteCedula() != null
                  && p.getClienteCedula().toLowerCase().contains(cedula.toLowerCase())) {

                    Object[] fila = {
                        p.getId(),
                        p.getClienteCedula(),
                        p.getLibroIsbn(),
                        p.getFechaPrestamo(),
                        p.getFechaLimite(),
                        p.getEstado()
                    };

                    modelo.addRow(fila);
                }
            }

            tblPrestamos.setModel(modelo);

        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }

// ==========================================
// LIMPIAR FILTRO DE LIBROS
// ==========================================
    private void limpiarFiltroLibro() {
        txtIsbnFilter.setText("");
        txtNombreLibroFilter.setText("");

        isbnSeleccionado = null;

        cargarLibros();
    }

// ==========================================
// LIMPIAR DATOS DEL CLIENTE
// ==========================================
    private void limpiarCliente() {
        txtCedula.setText("");
        txtNombre.setText("");
        txtPrimerApellido.setText("");
        txtSegundoApellido.setText("");
        txtCedulaFilter.setText("");
        
        cargarPrestamos();
    }

// ==========================================
// LIMPIAR TODO EL FORMULARIO DE PRÉSTAMO
// ==========================================
    private void limpiarFormularioPrestamo() {
        isbnSeleccionado = null;

        txtCedula.setText("");
        txtNombre.setText("");
        txtPrimerApellido.setText("");
        txtSegundoApellido.setText("");

        fechaPrestamo.setDate(null);
        fechaLimite.setDate(null);

        tblLibros.clearSelection();
        tblPrestamos.clearSelection();
    }

    private void crearCalendarios() {

        fechaPrestamo = new JDateChooser();
        fechaLimite = new JDateChooser();

        fechaPrestamo.setDateFormatString("dd/MM/yyyy");
        fechaLimite.setDateFormatString("dd/MM/yyyy");

        pnlBackground.add(
          fechaPrestamo,
          new org.netbeans.lib.awtextra.AbsoluteConstraints(
            630, 430, 160, 25
          )
        );

        pnlBackground.add(
          fechaLimite,
          new org.netbeans.lib.awtextra.AbsoluteConstraints(
            630, 480, 160, 25
          )
        );
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBackground = new javax.swing.JPanel();
        btnPrestar = new javax.swing.JButton();
        lblPrestamo = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        lblPrimerApellido = new javax.swing.JLabel();
        txtPrimerApellido = new javax.swing.JTextField();
        btnLimpiarCliente = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblLibros = new javax.swing.JTable();
        lblNombre = new javax.swing.JLabel();
        lblSegundoApellido = new javax.swing.JLabel();
        txtSegundoApellido = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblPrestamos = new javax.swing.JTable();
        lblCliente = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblSegundoApellido1 = new javax.swing.JLabel();
        lblFechaPrestamo = new javax.swing.JLabel();
        btnDevolver = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        txtCedulaFilter = new javax.swing.JTextField();
        lblIsbnFilter1 = new javax.swing.JLabel();
        btnFiltrarCliente = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        lblNombreFiltro2 = new javax.swing.JLabel();
        txtIsbnFilter = new javax.swing.JTextField();
        txtNombreLibroFilter = new javax.swing.JTextField();
        lblIsbnFilter2 = new javax.swing.JLabel();
        btnFiltrarLibro = new javax.swing.JButton();
        btnLimpiarLibro = new javax.swing.JButton();

        pnlBackground.setBackground(new java.awt.Color(23, 25, 40));
        pnlBackground.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnPrestar.setBackground(new java.awt.Color(67, 54, 132));
        btnPrestar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnPrestar.setForeground(new java.awt.Color(255, 255, 255));
        btnPrestar.setText("Prestar");
        btnPrestar.setBorder(null);
        btnPrestar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPrestar.setFocusPainted(false);
        btnPrestar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrestarActionPerformed(evt);
            }
        });
        pnlBackground.add(btnPrestar, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 550, 160, 20));

        lblPrestamo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblPrestamo.setForeground(new java.awt.Color(255, 255, 255));
        lblPrestamo.setText("Préstamos de libros");
        pnlBackground.add(lblPrestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 230, -1));

        txtCedula.setBackground(new java.awt.Color(48, 51, 70));
        txtCedula.setForeground(new java.awt.Color(255, 255, 255));
        txtCedula.setBorder(null);
        txtCedula.setCaretColor(new java.awt.Color(255, 255, 255));
        txtCedula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCedulaActionPerformed(evt);
            }
        });
        pnlBackground.add(txtCedula, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 270, 160, -1));

        lblPrimerApellido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblPrimerApellido.setForeground(new java.awt.Color(255, 255, 255));
        lblPrimerApellido.setText("Primer apellido:");
        pnlBackground.add(lblPrimerApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 330, 110, -1));

        txtPrimerApellido.setBackground(new java.awt.Color(48, 51, 70));
        txtPrimerApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtPrimerApellido.setBorder(null);
        txtPrimerApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        txtPrimerApellido.setEnabled(false);
        pnlBackground.add(txtPrimerApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 350, 160, -1));

        btnLimpiarCliente.setBackground(new java.awt.Color(114, 93, 214));
        btnLimpiarCliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLimpiarCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarCliente.setText("Limpiar");
        btnLimpiarCliente.setBorder(null);
        btnLimpiarCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiarCliente.setFocusPainted(false);
        btnLimpiarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarClienteActionPerformed(evt);
            }
        });
        pnlBackground.add(btnLimpiarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 210, 170, 40));

        tblLibros.setAutoCreateRowSorter(true);
        tblLibros.setBackground(new java.awt.Color(37, 40, 55));
        tblLibros.setForeground(new java.awt.Color(255, 255, 255));
        tblLibros.setModel(new javax.swing.table.DefaultTableModel(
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
        tblLibros.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblLibros.setGridColor(new java.awt.Color(48, 51, 70));
        tblLibros.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblLibros.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblLibros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblLibrosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblLibros);

        pnlBackground.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 610, 100));

        lblNombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre:");
        pnlBackground.add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 290, 110, -1));

        lblSegundoApellido.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSegundoApellido.setForeground(new java.awt.Color(255, 255, 255));
        lblSegundoApellido.setText("Fecha entrega:");
        pnlBackground.add(lblSegundoApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 460, 120, -1));

        txtSegundoApellido.setBackground(new java.awt.Color(48, 51, 70));
        txtSegundoApellido.setForeground(new java.awt.Color(255, 255, 255));
        txtSegundoApellido.setBorder(null);
        txtSegundoApellido.setCaretColor(new java.awt.Color(255, 255, 255));
        txtSegundoApellido.setEnabled(false);
        pnlBackground.add(txtSegundoApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 390, 160, -1));

        tblPrestamos.setAutoCreateRowSorter(true);
        tblPrestamos.setBackground(new java.awt.Color(37, 40, 55));
        tblPrestamos.setForeground(new java.awt.Color(255, 255, 255));
        tblPrestamos.setModel(new javax.swing.table.DefaultTableModel(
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
        tblPrestamos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tblPrestamos.setGridColor(new java.awt.Color(48, 51, 70));
        tblPrestamos.setSelectionBackground(new java.awt.Color(82, 72, 135));
        tblPrestamos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblPrestamos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPrestamosMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblPrestamos);

        pnlBackground.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 610, 330));

        lblCliente.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCliente.setForeground(new java.awt.Color(255, 255, 255));
        lblCliente.setText("Cédula cliente:");
        pnlBackground.add(lblCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 250, 110, -1));

        txtNombre.setBackground(new java.awt.Color(48, 51, 70));
        txtNombre.setForeground(new java.awt.Color(255, 255, 255));
        txtNombre.setBorder(null);
        txtNombre.setCaretColor(new java.awt.Color(255, 255, 255));
        txtNombre.setEnabled(false);
        pnlBackground.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 310, 160, -1));

        lblSegundoApellido1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSegundoApellido1.setForeground(new java.awt.Color(255, 255, 255));
        lblSegundoApellido1.setText("Segundo apellido:");
        pnlBackground.add(lblSegundoApellido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 370, 120, -1));

        lblFechaPrestamo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblFechaPrestamo.setForeground(new java.awt.Color(255, 255, 255));
        lblFechaPrestamo.setText("Fecha prestramo:");
        pnlBackground.add(lblFechaPrestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 410, 120, -1));

        btnDevolver.setBackground(new java.awt.Color(114, 93, 214));
        btnDevolver.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnDevolver.setForeground(new java.awt.Color(255, 255, 255));
        btnDevolver.setText("Devolver");
        btnDevolver.setBorder(null);
        btnDevolver.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDevolver.setFocusPainted(false);
        btnDevolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDevolverActionPerformed(evt);
            }
        });
        pnlBackground.add(btnDevolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 520, 160, 20));

        jPanel2.setBackground(new java.awt.Color(59, 64, 91));

        txtCedulaFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtCedulaFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtCedulaFilter.setBorder(null);
        txtCedulaFilter.setCaretColor(new java.awt.Color(255, 255, 255));

        lblIsbnFilter1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblIsbnFilter1.setForeground(new java.awt.Color(255, 255, 255));
        lblIsbnFilter1.setText("Cedula:");

        btnFiltrarCliente.setBackground(new java.awt.Color(114, 93, 214));
        btnFiltrarCliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnFiltrarCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnFiltrarCliente.setText("Filtrar");
        btnFiltrarCliente.setBorder(null);
        btnFiltrarCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnFiltrarCliente.setFocusPainted(false);
        btnFiltrarCliente.setFocusable(false);
        btnFiltrarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarClienteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblIsbnFilter1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCedulaFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnFiltrarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(353, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCedulaFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrarCliente)
                    .addComponent(lblIsbnFilter1))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlBackground.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 610, 40));

        jPanel3.setBackground(new java.awt.Color(59, 64, 91));

        lblNombreFiltro2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblNombreFiltro2.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreFiltro2.setText("Nombre:");

        txtIsbnFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtIsbnFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtIsbnFilter.setBorder(null);
        txtIsbnFilter.setCaretColor(new java.awt.Color(255, 255, 255));

        txtNombreLibroFilter.setBackground(new java.awt.Color(48, 51, 70));
        txtNombreLibroFilter.setForeground(new java.awt.Color(255, 255, 255));
        txtNombreLibroFilter.setBorder(null);
        txtNombreLibroFilter.setCaretColor(new java.awt.Color(255, 255, 255));

        lblIsbnFilter2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblIsbnFilter2.setForeground(new java.awt.Color(255, 255, 255));
        lblIsbnFilter2.setText("Isbn:");

        btnFiltrarLibro.setBackground(new java.awt.Color(114, 93, 214));
        btnFiltrarLibro.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnFiltrarLibro.setForeground(new java.awt.Color(255, 255, 255));
        btnFiltrarLibro.setText("Filtrar");
        btnFiltrarLibro.setBorder(null);
        btnFiltrarLibro.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnFiltrarLibro.setFocusPainted(false);
        btnFiltrarLibro.setFocusable(false);
        btnFiltrarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarLibroActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblIsbnFilter2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtIsbnFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(lblNombreFiltro2, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombreLibroFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnFiltrarLibro, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(158, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreFiltro2)
                    .addComponent(txtIsbnFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombreLibroFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrarLibro)
                    .addComponent(lblIsbnFilter2))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pnlBackground.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 610, 40));

        btnLimpiarLibro.setBackground(new java.awt.Color(114, 93, 214));
        btnLimpiarLibro.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnLimpiarLibro.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarLibro.setText("Limpiar");
        btnLimpiarLibro.setBorder(null);
        btnLimpiarLibro.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLimpiarLibro.setFocusPainted(false);
        btnLimpiarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarLibroActionPerformed(evt);
            }
        });
        pnlBackground.add(btnLimpiarLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 50, 170, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlBackground, javax.swing.GroupLayout.PREFERRED_SIZE, 809, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrestarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrestarActionPerformed
        try {

            if (isbnSeleccionado == null) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Seleccione un libro",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (txtCedula.getText().trim().isEmpty()) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Ingrese la cédula del cliente",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (fechaPrestamo.getDate() == null
              || fechaLimite.getDate() == null) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Seleccione las fechas",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            Cliente cliente = clienteDAO.buscar(
              txtCedula.getText().trim()
            );

            if (cliente == null) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "El cliente no existe",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (fechaLimite.getDate().before(
              fechaPrestamo.getDate())) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "La fecha de entrega no puede ser anterior a la fecha del préstamo",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            Prestamo prestamo = new Prestamo();

            prestamo.setClienteCedula(
              txtCedula.getText().trim()
            );

            prestamo.setLibroIsbn(
              isbnSeleccionado
            );

            java.text.SimpleDateFormat formato
              = new java.text.SimpleDateFormat("dd/MM/yyyy");

            prestamo.setFechaPrestamo(
              formato.format(
                fechaPrestamo.getDate()
              )
            );

            prestamo.setFechaLimite(
              formato.format(
                fechaLimite.getDate()
              )
            );

            prestamo.setEstado(
              "PRESTADO"
            );

            prestamo.setUsuarioCedula(
              Sesion.usuarioActual.getCedula()
            );

            boolean resultado
              = prestamoService.registrarPrestamo(
                prestamo
              );

            if (resultado) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Préstamo registrado correctamente",
                  "Éxito",
                  javax.swing.JOptionPane.INFORMATION_MESSAGE
                );

                cargarPrestamos();
                cargarLibros();
                limpiarCliente();
            } else {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "No fue posible registrar el préstamo",
                  "Error",
                  javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {

            Util.ErrorHandler.manejar(
              this,
              ex
            );
        }
    }//GEN-LAST:event_btnPrestarActionPerformed
    private void cargarPrestamos() {

        try {

            DefaultTableModel modelo
              = new DefaultTableModel();

            modelo.addColumn("Id préstamo");
            modelo.addColumn("Cliente");
            modelo.addColumn("ISBN");
            modelo.addColumn("Fecha préstamo");
            modelo.addColumn("Fecha límite");
            modelo.addColumn("Estado");

            List<Prestamo> lista
              = prestamoService.listarPrestamos();

            for (Prestamo p : lista) {

                Object[] fila = {
                    p.getId(),
                    p.getClienteCedula(),
                    p.getLibroIsbn(),
                    p.getFechaPrestamo(),
                    p.getFechaLimite(),
                    p.getEstado()
                };

                modelo.addRow(fila);
            }

            tblPrestamos.setModel(modelo);

        } catch (Exception ex) {

            Util.ErrorHandler.manejar(
              this,
              ex
            );
        }
    }
    private void btnLimpiarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarClienteActionPerformed
      limpiarCliente();
    }//GEN-LAST:event_btnLimpiarClienteActionPerformed

    private void tblLibrosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblLibrosMouseClicked
        int filaVista = tblLibros.getSelectedRow();

        if (filaVista >= 0) {

            int filaModelo = tblLibros.convertRowIndexToModel(filaVista);

            isbnSeleccionado = tblLibros
              .getModel()
              .getValueAt(filaModelo, 0)
              .toString();

            System.out.println(
              "Libro seleccionado: " + isbnSeleccionado
            );
        }
    }//GEN-LAST:event_tblLibrosMouseClicked

    private void tblPrestamosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPrestamosMouseClicked
        int filaVista = tblPrestamos.getSelectedRow();

        if (filaVista >= 0) {

            int filaModelo = tblPrestamos.convertRowIndexToModel(filaVista);

            int id = Integer.parseInt(
              tblPrestamos
                .getModel()
                .getValueAt(filaModelo, 0)
                .toString()
            );

            System.out.println(
              "Préstamo seleccionado: " + id
            );
        }
    }//GEN-LAST:event_tblPrestamosMouseClicked

    private void txtCedulaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCedulaActionPerformed
        try {

            String cedula
              = txtCedula.getText().trim();

            if (cedula.isEmpty()) {

                limpiarCliente();

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Ingrese la cédula del cliente",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            Cliente cliente
              = clienteDAO.buscar(cedula);

            if (cliente != null) {

                txtNombre.setText(
                  cliente.getNombre()
                );

                txtPrimerApellido.setText(
                  cliente.getPrimerApellido()
                );

                txtSegundoApellido.setText(
                  cliente.getSegundoApellido()
                );

            } else {

                limpiarCliente();

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Cliente no encontrado",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );
            }
        } catch (Exception ex) {

            Util.ErrorHandler.manejar(
              this,
              ex
            );
        }
    }//GEN-LAST:event_txtCedulaActionPerformed

    private void btnDevolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDevolverActionPerformed

        try {

            // ==========================================
            // 1. VERIFICAR QUE HAYA UN PRÉSTAMO SELECCIONADO
            // ==========================================
            int filaVista = tblPrestamos.getSelectedRow();

            if (filaVista == -1) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Seleccione un préstamo.",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // Convertir fila visual a fila del modelo
            int filaModelo
              = tblPrestamos.convertRowIndexToModel(filaVista);

            int id = Integer.parseInt(
              tblPrestamos
                .getModel()
                .getValueAt(filaModelo, 0)
                .toString()
            );

            // ==========================================
            // 2. BUSCAR EL PRÉSTAMO
            // ==========================================
            Prestamo prestamo
              = prestamoService.buscarPrestamo(id);

            if (prestamo == null) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "No se encontró el préstamo.",
                  "Error",
                  javax.swing.JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // ==========================================
            // 3. VERIFICAR ESTADO
            // ==========================================
            if (!"PRESTADO".equalsIgnoreCase(
              prestamo.getEstado())) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Este préstamo ya fue devuelto.",
                  "Advertencia",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // ==========================================
            // 4. FECHA DE DEVOLUCIÓN
            // ==========================================
            String fechaDevolucion
              = new java.text.SimpleDateFormat("dd/MM/yyyy")
                .format(new java.util.Date());

            // ==========================================
            // 5. CALCULAR SI ESTÁ ATRASADO
            // ==========================================
            java.text.SimpleDateFormat formato
              = new java.text.SimpleDateFormat("dd/MM/yyyy");

            java.util.Date fechaLimite
              = formato.parse(prestamo.getFechaLimite());

            java.util.Date fechaActual
              = formato.parse(fechaDevolucion);

            boolean atrasado
              = fechaActual.after(fechaLimite);

            // ==========================================
            // 6. SI ESTÁ ATRASADO, GENERAR MULTA
            //    Y BLOQUEAR DEVOLUCIÓN
            // ==========================================
            if (atrasado) {

                Service.MultaService multaService
                  = new Service.MultaService();

                multaService.generarMultaPorAtraso(
                  prestamo,
                  fechaDevolucion
                );

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "No se puede devolver el libro todavía.\n\n"
                  + "El préstamo está atrasado y se ha generado "
                  + "una multa por atraso.\n\n"
                  + "El cliente debe pagar la multa antes de "
                  + "poder devolver el libro.",
                  "Multa pendiente",
                  javax.swing.JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // ==========================================
            // 7. CONFIRMAR DEVOLUCIÓN
            // ==========================================
            int confirmar
              = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de devolver este libro?",
                "Confirmar devolución",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.QUESTION_MESSAGE
              );

            if (confirmar != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }

            // ==========================================
            // 8. DEVOLVER EL LIBRO
            // ==========================================
            boolean resultado
              = prestamoService.devolverLibro(
                id,
                fechaDevolucion
              );
            if (resultado) {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "Libro devuelto correctamente.",
                  "Éxito",
                  javax.swing.JOptionPane.INFORMATION_MESSAGE
                );

                cargarPrestamos();
                cargarLibros();
            } else {

                javax.swing.JOptionPane.showMessageDialog(
                  this,
                  "No fue posible devolver el libro.",
                  "Error",
                  javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }
        } catch (Exception ex) {

            Util.ErrorHandler.manejar(
              this,
              ex
            );
        }
    }//GEN-LAST:event_btnDevolverActionPerformed

    private void btnFiltrarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarLibroActionPerformed
        filtrarLibros();
    }//GEN-LAST:event_btnFiltrarLibroActionPerformed

    private void btnFiltrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarClienteActionPerformed
        filtrarPrestamosPorCliente();
    }//GEN-LAST:event_btnFiltrarClienteActionPerformed

    private void btnLimpiarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarLibroActionPerformed
        limpiarFiltroLibro();
    }//GEN-LAST:event_btnLimpiarLibroActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDevolver;
    private javax.swing.JButton btnFiltrarCliente;
    private javax.swing.JButton btnFiltrarLibro;
    private javax.swing.JButton btnLimpiarCliente;
    private javax.swing.JButton btnLimpiarLibro;
    private javax.swing.JButton btnPrestar;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblFechaPrestamo;
    private javax.swing.JLabel lblIsbnFilter1;
    private javax.swing.JLabel lblIsbnFilter2;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNombreFiltro2;
    private javax.swing.JLabel lblPrestamo;
    private javax.swing.JLabel lblPrimerApellido;
    private javax.swing.JLabel lblSegundoApellido;
    private javax.swing.JLabel lblSegundoApellido1;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JTable tblLibros;
    private javax.swing.JTable tblPrestamos;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextField txtCedulaFilter;
    private javax.swing.JTextField txtIsbnFilter;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreLibroFilter;
    private javax.swing.JTextField txtPrimerApellido;
    private javax.swing.JTextField txtSegundoApellido;
    // End of variables declaration//GEN-END:variables
}
