package Presentacion;

import Model.Autor;
import Model.Categoria;
import Model.Editorial;
import Model.Libro;
import Service.AutorService;
import Service.CategoriaService;
import Service.EditorialService;
import Service.LibroService;
import java.awt.Color;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.Comparator;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

public class pnlLibros extends javax.swing.JPanel {

    private LibroService libroService;
    private AutorService autorService;
    private EditorialService editorialService;
    private CategoriaService categoriaService;

    public pnlLibros() {
        initComponents();

        libroService = new LibroService();
        autorService = new AutorService();
        editorialService = new EditorialService();
        categoriaService = new CategoriaService();

        tblLibros.getTableHeader().setBackground(
          new Color(80, 67, 158)
        );

        tblLibros.getTableHeader().setForeground(
          new Color(245, 247, 250)
        );

        cargarAutores();
        cargarEditoriales();
        cargarCategorias();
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
        tblLibros = new javax.swing.JTable();
        lblLibros = new javax.swing.JLabel();
        txtIsbn = new javax.swing.JTextField();
        txtTitulo = new javax.swing.JTextField();
        lblIsbn = new javax.swing.JLabel();
        lblTitulo = new javax.swing.JLabel();
        lblAutor = new javax.swing.JLabel();
        lblCategoria = new javax.swing.JLabel();
        txtIdioma = new javax.swing.JTextField();
        lblIdioma = new javax.swing.JLabel();
        cmbCategoria = new javax.swing.JComboBox<>();
        cmbAutor = new javax.swing.JComboBox<>();
        lblEditorial = new javax.swing.JLabel();
        cmbEditorial = new javax.swing.JComboBox<>();
        txtCantPaginas = new javax.swing.JTextField();
        lblCantPaginas = new javax.swing.JLabel();
        txtAnio = new javax.swing.JTextField();
        lblAnio = new javax.swing.JLabel();
        txtUbicacion = new javax.swing.JTextField();
        lblUbicacion = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblNombreFiltro = new javax.swing.JLabel();
        txtIsbnFilter = new javax.swing.JTextField();
        txtNombreFilter = new javax.swing.JTextField();
        lblIsbnFilter = new javax.swing.JLabel();
        btnFiltrar = new javax.swing.JButton();
        btnExportar2 = new javax.swing.JButton();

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
        pnlBackground.add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 90, 170, 30));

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
        jScrollPane1.setViewportView(tblLibros);

        pnlBackground.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 610, 420));

        lblLibros.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblLibros.setForeground(new java.awt.Color(255, 255, 255));
        lblLibros.setText("Mantenimiento libros");
        pnlBackground.add(lblLibros, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 210, -1));

        txtIsbn.setBackground(new java.awt.Color(48, 51, 70));
        txtIsbn.setForeground(new java.awt.Color(255, 255, 255));
        txtIsbn.setBorder(null);
        txtIsbn.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtIsbn, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 140, 160, -1));

        txtTitulo.setBackground(new java.awt.Color(48, 51, 70));
        txtTitulo.setForeground(new java.awt.Color(255, 255, 255));
        txtTitulo.setBorder(null);
        txtTitulo.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 180, 160, -1));

        lblIsbn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblIsbn.setForeground(new java.awt.Color(255, 255, 255));
        lblIsbn.setText("Isbn:");
        pnlBackground.add(lblIsbn, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 120, 60, -1));

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Título:");
        pnlBackground.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 160, 60, -1));

        lblAutor.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAutor.setForeground(new java.awt.Color(255, 255, 255));
        lblAutor.setText("Autor:");
        pnlBackground.add(lblAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 200, 110, -1));

        lblCategoria.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCategoria.setForeground(new java.awt.Color(255, 255, 255));
        lblCategoria.setText("Categoría:");
        pnlBackground.add(lblCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 280, 130, 20));

        txtIdioma.setBackground(new java.awt.Color(48, 51, 70));
        txtIdioma.setForeground(new java.awt.Color(255, 255, 255));
        txtIdioma.setBorder(null);
        txtIdioma.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtIdioma, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 340, 160, -1));

        lblIdioma.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblIdioma.setForeground(new java.awt.Color(255, 255, 255));
        lblIdioma.setText("Idioma:");
        pnlBackground.add(lblIdioma, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 320, 130, -1));

        cmbCategoria.setBackground(new java.awt.Color(48, 51, 70));
        cmbCategoria.setForeground(new java.awt.Color(255, 255, 255));
        cmbCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbCategoria.setBorder(null);
        pnlBackground.add(cmbCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 300, 160, 20));

        cmbAutor.setBackground(new java.awt.Color(48, 51, 70));
        cmbAutor.setForeground(new java.awt.Color(255, 255, 255));
        cmbAutor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbAutor.setBorder(null);
        cmbAutor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbAutorActionPerformed(evt);
            }
        });
        pnlBackground.add(cmbAutor, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 220, 160, 20));

        lblEditorial.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEditorial.setForeground(new java.awt.Color(255, 255, 255));
        lblEditorial.setText("Editorial:");
        pnlBackground.add(lblEditorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 240, 130, 20));

        cmbEditorial.setBackground(new java.awt.Color(48, 51, 70));
        cmbEditorial.setForeground(new java.awt.Color(255, 255, 255));
        cmbEditorial.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbEditorial.setBorder(null);
        pnlBackground.add(cmbEditorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 260, 160, 20));

        txtCantPaginas.setBackground(new java.awt.Color(48, 51, 70));
        txtCantPaginas.setForeground(new java.awt.Color(255, 255, 255));
        txtCantPaginas.setBorder(null);
        txtCantPaginas.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtCantPaginas, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 380, 160, -1));

        lblCantPaginas.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblCantPaginas.setForeground(new java.awt.Color(255, 255, 255));
        lblCantPaginas.setText("Cantidad páginas");
        pnlBackground.add(lblCantPaginas, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 360, 130, -1));

        txtAnio.setBackground(new java.awt.Color(48, 51, 70));
        txtAnio.setForeground(new java.awt.Color(255, 255, 255));
        txtAnio.setBorder(null);
        txtAnio.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtAnio, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 420, 160, -1));

        lblAnio.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblAnio.setForeground(new java.awt.Color(255, 255, 255));
        lblAnio.setText("Año:");
        pnlBackground.add(lblAnio, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 400, 130, -1));

        txtUbicacion.setBackground(new java.awt.Color(48, 51, 70));
        txtUbicacion.setForeground(new java.awt.Color(255, 255, 255));
        txtUbicacion.setBorder(null);
        txtUbicacion.setCaretColor(new java.awt.Color(255, 255, 255));
        pnlBackground.add(txtUbicacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 460, 160, -1));

        lblUbicacion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblUbicacion.setForeground(new java.awt.Color(255, 255, 255));
        lblUbicacion.setText("Ubicación");
        pnlBackground.add(lblUbicacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 440, 130, -1));

        jPanel1.setBackground(new java.awt.Color(59, 64, 91));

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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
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
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombreFiltro)
                    .addComponent(txtIsbnFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombreFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar)
                    .addComponent(lblIsbnFilter))
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pnlBackground.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 610, 50));

        btnExportar2.setBackground(new java.awt.Color(114, 93, 214));
        btnExportar2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnExportar2.setForeground(new java.awt.Color(255, 255, 255));
        btnExportar2.setText("Exportar a csv");
        btnExportar2.setBorder(null);
        btnExportar2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExportar2.setFocusPainted(false);
        btnExportar2.setFocusable(false);
        btnExportar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportar2ActionPerformed(evt);
            }
        });
        pnlBackground.add(btnExportar2, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 20, 160, 30));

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

    private void cargarTabla() {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ISBN");
        modelo.addColumn("Título");
        modelo.addColumn("Autor");
        modelo.addColumn("Editorial");
        modelo.addColumn("Categoría");
        modelo.addColumn("Año");
        modelo.addColumn("Ubicación");

        for (Libro l : libroService.listarLibros()) {

            Autor autor = autorService.buscarAutor(
              l.getAutorId()
            );

            Editorial editorial = editorialService.buscarEditorial(
              l.getEditorialId()
            );

            Categoria categoria = categoriaService.buscarCategoria(
              l.getCategoriaId()
            );

            modelo.addRow(new Object[]{
                l.getIsbn(),
                l.getTitulo(),
                autor != null
                ? autor.getNombre() + " "
                + autor.getPrimerApellido() + " "
                + autor.getSegundoApellido()
                : "Sin autor",
                editorial != null
                ? editorial.getNombre()
                : "Sin editorial",
                categoria != null
                ? categoria.getNombre()
                : "Sin categoría",
                l.getAnioPublicacion(),
                l.getUbicacion()
            });
        }

        tblLibros.setModel(modelo);
    }

    private int obtenerIdCombo(javax.swing.JComboBox<String> combo) {

        if (combo.getSelectedItem() == null) {
            throw new IllegalArgumentException(
              "Debe seleccionar una opción."
            );
        }
        String item = combo.getSelectedItem().toString();

        return Integer.parseInt(
          item.split(" - ")[0].trim()
        );
    }

    private void seleccionarCombo(
      javax.swing.JComboBox<String> combo,
      int id
    ) {

        for (int i = 0; i < combo.getItemCount(); i++) {

            String item = combo.getItemAt(i);

            if (item.startsWith(id + " - ")) {

                combo.setSelectedIndex(i);
                break;
            }
        }
    }

    private void cargarAutores() {
       cmbAutor.removeAllItems();

       List<Autor> autores = autorService.listarAutores();

       autores.sort(
           Comparator.comparing(Autor::getNombre, String.CASE_INSENSITIVE_ORDER)
               .thenComparing(Autor::getPrimerApellido, String.CASE_INSENSITIVE_ORDER)
               .thenComparing(Autor::getSegundoApellido, String.CASE_INSENSITIVE_ORDER)
       );

       for (Autor a : autores) {
           cmbAutor.addItem(
               a.getId() + " - "
               + a.getNombre() + " "
               + a.getPrimerApellido() + " "
               + a.getSegundoApellido()
           );
       }
   }

    private void cargarEditoriales() {
        cmbEditorial.removeAllItems();
        for (Editorial e : editorialService.listarEditoriales()) {

            cmbEditorial.addItem(
              e.getId() + " - " + e.getNombre()
            );
        }
    }

    private Libro obtenerLibroDesdeFormulario() {

        Libro libro = new Libro();

        libro.setIsbn(
          txtIsbn.getText().trim()
        );

        libro.setTitulo(
          txtTitulo.getText().trim()
        );

        libro.setAutorId(
          obtenerIdCombo(cmbAutor)
        );

        libro.setEditorialId(
          obtenerIdCombo(cmbEditorial)
        );

        libro.setCategoriaId(
          obtenerIdCombo(cmbCategoria)
        );

        libro.setIdioma(
          txtIdioma.getText().trim()
        );

        libro.setPaginas(
          Integer.parseInt(
            txtCantPaginas.getText().trim()
          )
        );

        libro.setAnioPublicacion(
          Integer.parseInt(
            txtAnio.getText().trim()
          )
        );

        libro.setUbicacion(
          txtUbicacion.getText().trim()
        );

        return libro;
    }

    private void buscarLibros() {
        try {
            String isbn = txtIsbnFilter.getText().trim();
            String titulo = txtNombreFilter.getText().trim();

            DefaultTableModel modelo = new DefaultTableModel();

            modelo.addColumn("ISBN");
            modelo.addColumn("Título");
            modelo.addColumn("Autor");
            modelo.addColumn("Editorial");
            modelo.addColumn("Categoría");
            modelo.addColumn("Año");
            modelo.addColumn("Ubicación");

            // Ambos filtros vacíos
            if (isbn.isEmpty() && titulo.isEmpty()) {
                cargarTabla();
                return;
            }

            // Buscar solamente por ISBN
            if (!isbn.isEmpty() && titulo.isEmpty()) {
                Libro l = libroService.buscarLibro(isbn);
                if (l != null) {
                    agregarFilaLibro(modelo, l);
                }
            } // Buscar solamente por Título
            else if (isbn.isEmpty() && !titulo.isEmpty()) {
                for (Libro l : libroService.listarLibros()) {
                    if (l.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                        agregarFilaLibro(modelo, l);
                    }
                }
            } // Buscar por ISBN y Título a la vez
            else {
                Libro l = libroService.buscarLibro(isbn);
                if (l != null && l.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                    agregarFilaLibro(modelo, l);
                }
            }
            tblLibros.setModel(modelo);
        } catch (Exception ex) {
            Util.ErrorHandler.manejar(this, ex);
        }
    }

    private void agregarFilaLibro(DefaultTableModel modelo, Libro l) {

        Autor autor = autorService.buscarAutor(l.getAutorId());

        Editorial editorial = editorialService.buscarEditorial(
          l.getEditorialId()
        );

        Categoria categoria = categoriaService.buscarCategoria(
          l.getCategoriaId()
        );

        modelo.addRow(new Object[]{
            l.getIsbn(),
            l.getTitulo(),
            autor != null
            ? autor.getNombre() + " "
            + autor.getPrimerApellido() + " "
            + autor.getSegundoApellido()
            : "Sin autor",
            editorial != null
            ? editorial.getNombre()
            : "Sin editorial",
            categoria != null
            ? categoria.getNombre()
            : "Sin categoría",
            l.getAnioPublicacion(),
            l.getUbicacion()
        });
    }

    private void cargarCategorias() {

        cmbCategoria.removeAllItems();

        for (Categoria c : categoriaService.listarCategorias()) {

            cmbCategoria.addItem(
              c.getId() + " - " + c.getNombre()
            );
        }
    }
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        try {

            Libro libro = obtenerLibroDesdeFormulario();

            if (libroService.registrarLibro(libro)) {

                JOptionPane.showMessageDialog(
                  this,
                  "Libro registrado correctamente.",
                  "Éxito",
                  JOptionPane.INFORMATION_MESSAGE
                );

                limpiarCampos();
                cargarTabla();
            }
        } catch (Exception ex) {

            Util.ErrorHandler.manejar(this, ex);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        try {

            int fila = tblLibros.getSelectedRow();

            if (fila < 0) {
                throw new IllegalArgumentException(
                  "Seleccione un libro de la tabla para eliminar."
                );
            }
            
            String isbn = tblLibros
              .getValueAt(fila, 0)
              .toString();

            String titulo = tblLibros
              .getValueAt(fila, 1)
              .toString();

            int respuesta = JOptionPane.showConfirmDialog(
              this,
              "¿Realmente desea eliminar el libro \""
              + titulo
              + "\"?",
              "Confirmar eliminación",
              JOptionPane.YES_NO_OPTION,
              JOptionPane.WARNING_MESSAGE
            );

            if (respuesta == JOptionPane.YES_OPTION) {

                if (libroService.eliminarLibro(isbn)) {

                    JOptionPane.showMessageDialog(
                      this,
                      "Libro eliminado correctamente.",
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

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        try {

            Libro libro = obtenerLibroDesdeFormulario();

            if (libroService.actualizarLibro(libro)) {

                JOptionPane.showMessageDialog(
                  this,
                  "Libro actualizado correctamente.",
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

    private void tblLibrosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblLibrosMouseClicked
        int fila = tblLibros.getSelectedRow();

        if (fila >= 0) {

            String isbn = tblLibros
              .getValueAt(fila, 0)
              .toString();

            Libro libro = libroService.buscarLibro(isbn);

            if (libro != null) {

                txtIsbn.setText(libro.getIsbn());
                txtTitulo.setText(libro.getTitulo());

                txtIdioma.setText(libro.getIdioma());

                txtCantPaginas.setText(
                  String.valueOf(libro.getPaginas())
                );

                txtAnio.setText(
                  String.valueOf(libro.getAnioPublicacion())
                );

                txtUbicacion.setText(
                  libro.getUbicacion()
                );

                seleccionarCombo(
                  cmbAutor,
                  libro.getAutorId()
                );

                seleccionarCombo(
                  cmbEditorial,
                  libro.getEditorialId()
                );

                seleccionarCombo(
                  cmbCategoria,
                  libro.getCategoriaId()
                );
            }
        }
    }//GEN-LAST:event_tblLibrosMouseClicked


    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        buscarLibros();
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnExportar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportar2ActionPerformed
        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle("Guardar archivo CSV");

        fileChooser.setSelectedFile(
          new File("Reporte_Libros.csv")
        );

        fileChooser.setFileFilter(
          new FileNameExtensionFilter(
            "Archivos CSV (*.csv)",
            "csv"
          )
        );

        int seleccion = fileChooser.showSaveDialog(this);

        if (seleccion != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File archivo = fileChooser.getSelectedFile();

        if (!archivo.getName().toLowerCase().endsWith(".csv")) {
            archivo = new File(
              archivo.getAbsolutePath() + ".csv"
            );
        }

        try {

            String contenidoCsv
              = libroService.generarCsvLibros();

            try (
              BufferedWriter bw
              = new BufferedWriter(
                new OutputStreamWriter(
                  new FileOutputStream(archivo),
                  "UTF-8"
                )
              )) {
                bw.write(contenidoCsv);
            }
            JOptionPane.showMessageDialog(
              this,
              "¡Libros exportados correctamente!",
              "Éxito",
              JOptionPane.INFORMATION_MESSAGE
            );
        } catch (Exception e) {

            JOptionPane.showMessageDialog(
              this,
              "Error al exportar:\n" + e.getMessage(),
              "Error",
              JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_btnExportar2ActionPerformed

    private void cmbAutorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbAutorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbAutorActionPerformed

    private void limpiarCampos() {
        txtIsbn.setText("");
        txtTitulo.setText("");
        txtIdioma.setText("");
        txtCantPaginas.setText("");
        txtAnio.setText("");
        txtUbicacion.setText("");

        // Limpiar también los campos de filtrado
        txtIsbnFilter.setText("");
        txtNombreFilter.setText("");

        if (cmbAutor.getItemCount() > 0) {
            cmbAutor.setSelectedIndex(0);
        }

        if (cmbEditorial.getItemCount() > 0) {
            cmbEditorial.setSelectedIndex(0);
        }

        if (cmbCategoria.getItemCount() > 0) {
            cmbCategoria.setSelectedIndex(0);
        }

        // Recargar la tabla completa para que muestre todos los registros
        cargarTabla();

        txtIsbn.requestFocus();
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnExportar2;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<String> cmbAutor;
    private javax.swing.JComboBox<String> cmbCategoria;
    private javax.swing.JComboBox<String> cmbEditorial;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAnio;
    private javax.swing.JLabel lblAutor;
    private javax.swing.JLabel lblCantPaginas;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblEditorial;
    private javax.swing.JLabel lblIdioma;
    private javax.swing.JLabel lblIsbn;
    private javax.swing.JLabel lblIsbnFilter;
    private javax.swing.JLabel lblLibros;
    private javax.swing.JLabel lblNombreFiltro;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblUbicacion;
    private javax.swing.JPanel pnlBackground;
    private javax.swing.JTable tblLibros;
    private javax.swing.JTextField txtAnio;
    private javax.swing.JTextField txtCantPaginas;
    private javax.swing.JTextField txtIdioma;
    private javax.swing.JTextField txtIsbn;
    private javax.swing.JTextField txtIsbnFilter;
    private javax.swing.JTextField txtNombreFilter;
    private javax.swing.JTextField txtTitulo;
    private javax.swing.JTextField txtUbicacion;
    // End of variables declaration//GEN-END:variables
}
