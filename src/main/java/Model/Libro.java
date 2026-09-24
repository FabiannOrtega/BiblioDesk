package Model;

public class Libro {

    private String isbn;
    private String titulo;

    private int autorId;
    private String autorNombre;

    private int editorialId;
    private int categoriaId;

    private int anioPublicacion;
    private String edicion;
    private String idioma;
    private int paginas;

    private int existencias;
    private int disponibles;

    private String ubicacion;
    private String estado;


    public Libro() {
    }


    public Libro(
            String isbn,
            String titulo,
            int autorId,
            String autorNombre,
            int editorialId,
            int categoriaId,
            int anioPublicacion,
            String edicion,
            String idioma,
            int paginas,
            int existencias,
            int disponibles,
            String ubicacion,
            String estado) {

        this.isbn = isbn;
        this.titulo = titulo;
        this.autorId = autorId;
        this.autorNombre = autorNombre;
        this.editorialId = editorialId;
        this.categoriaId = categoriaId;
        this.anioPublicacion = anioPublicacion;
        this.edicion = edicion;
        this.idioma = idioma;
        this.paginas = paginas;
        this.existencias = existencias;
        this.disponibles = disponibles;
        this.ubicacion = ubicacion;
        this.estado = estado;
    }


    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }


    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }


    public int getAutorId() {
        return autorId;
    }

    public void setAutorId(int autorId) {
        this.autorId = autorId;
    }


    public String getAutorNombre() {
        return autorNombre;
    }

    public void setAutorNombre(String autorNombre) {
        this.autorNombre = autorNombre;
    }


    public int getEditorialId() {
        return editorialId;
    }

    public void setEditorialId(int editorialId) {
        this.editorialId = editorialId;
    }


    public int getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }


    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }


    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }


    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }


    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        this.paginas = paginas;
    }


    public int getExistencias() {
        return existencias;
    }

    public void setExistencias(int existencias) {
        this.existencias = existencias;
    }


    public int getDisponibles() {
        return disponibles;
    }

    public void setDisponibles(int disponibles) {
        this.disponibles = disponibles;
    }


    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }


    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }


    @Override
    public String toString() {
        return titulo;
    }
}