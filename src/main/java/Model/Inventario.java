package Model;

public class Inventario {

    private String isbn;
    private String titulo;
    private String autor;
    private int existencias;
    private int disponibles;
    private int prestados;

    public Inventario() {
    }

    public Inventario(
      String isbn,
      String titulo,
      String autor,
      int existencias,
      int disponibles,
      int prestados) {

        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.existencias = existencias;
        this.disponibles = disponibles;
        this.prestados = prestados;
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

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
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

    public int getPrestados() {
        return prestados;
    }

    public void setPrestados(int prestados) {
        this.prestados = prestados;
    }

}
