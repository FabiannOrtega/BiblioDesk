package Service;

import Datos.InventarioDAO;
import Model.Inventario;
import java.util.List;

public class InventarioService {

    private InventarioDAO inventarioDAO;

    public InventarioService() {
        inventarioDAO = new InventarioDAO();
    }

    public List<Inventario> listarInventario() {
        return inventarioDAO.listarInventario();
    }

    public List<Inventario> filtrarInventario(String isbn, String nombre) {
        return inventarioDAO.filtrarInventario(isbn, nombre);
    }

    // ==========================================
    // GENERAR CSV PARA EXPORTAR A EXCEL (INVENTARIO)
    // ==========================================
    public String generarCsvInventario() {
        StringBuilder sb = new StringBuilder();
        
        // Agregar BOM (Byte Order Mark) para que Excel detecte UTF-8 y no rompa tildes/eñes
        sb.append('\ufeff');
        
        // Encabezados basados exactamente en los atributos de tu modelo Inventario
        sb.append("ISBN;Título;Autor;Existencias;Disponibles;Prestados\n");
        
        List<Inventario> lista = listarInventario();
        
        for (Inventario item : lista) {
            sb.append(escaparCsv(item.getIsbn())).append(";");
            sb.append(escaparCsv(item.getTitulo())).append(";");
            sb.append(escaparCsv(item.getAutor())).append(";");
            sb.append(item.getExistencias()).append(";");
            sb.append(item.getDisponibles()).append(";");
            sb.append(item.getPrestados()).append("\n");
        }
        
        return sb.toString();
    }

    // Método auxiliar para evitar que comillas o punto y coma rompan el formato CSV
    private String escaparCsv(String valor) {
        if (valor == null) {
            return "";
        }
        if (valor.contains(";") || valor.contains("\"") || valor.contains("\n") || valor.contains("\r")) {
            valor = valor.replace("\"", "\"\"");
            return "\"" + valor + "\"";
        }
        return valor;
    }
}