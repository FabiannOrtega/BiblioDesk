package Datos;
import java.sql.Connection;
import java.sql.Statement;

public class CrearBD {

    public static void crearTablas() {

        try (
            Connection con = Conexion.conectar();
            Statement st = con.createStatement()
        ) {

            // Activar claves foráneas en SQLite
            st.execute("PRAGMA foreign_keys = ON;");

            // ==========================
            // TABLA USUARIOS
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS usuarios (
                    cedula TEXT PRIMARY KEY,
                    nombre TEXT NOT NULL,
                    primer_apellido TEXT NOT NULL,
                    segundo_apellido TEXT,
                    usuario TEXT NOT NULL UNIQUE,
                    contrasena TEXT NOT NULL,
                    rol TEXT NOT NULL,
                    estado TEXT NOT NULL DEFAULT 'ACTIVO'
                );
            """);

            // ==========================
            // TABLA CLIENTES
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS clientes (
                    cedula TEXT PRIMARY KEY,
                    nombre TEXT NOT NULL,
                    primer_apellido TEXT NOT NULL,
                    segundo_apellido TEXT,
                    telefono TEXT,
                    correo TEXT,
                    direccion TEXT,
                    estado TEXT NOT NULL DEFAULT 'ACTIVO'
                );
            """);

            // ==========================
            // TABLA CATEGORIAS
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS categorias (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL UNIQUE,
                    descripcion TEXT
                );
            """);

            // ==========================
            // TABLA AUTORES
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS autores (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    primer_apellido TEXT,
                    segundo_apellido TEXT,
                    nacionalidad TEXT,
                    fecha_nacimiento TEXT
                );
            """);

            // ==========================
            // TABLA EDITORIALES
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS editoriales (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL UNIQUE,
                    pais TEXT,
                    telefono TEXT,
                    correo TEXT
                );
            """);

            // ==========================
            // TABLA LIBROS
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS libros (
                    isbn TEXT PRIMARY KEY,
                    titulo TEXT NOT NULL,
                    autor_id INTEGER NOT NULL,
                    editorial_id INTEGER NOT NULL,
                    categoria_id INTEGER NOT NULL,
                    anio_publicacion INTEGER,
                    edicion TEXT,
                    idioma TEXT,
                    paginas INTEGER,
                    ubicacion TEXT,

                    FOREIGN KEY (autor_id)
                        REFERENCES autores(id),

                    FOREIGN KEY (editorial_id)
                        REFERENCES editoriales(id),

                    FOREIGN KEY (categoria_id)
                        REFERENCES categorias(id)
                );
            """);

            // ==========================
            // TABLA INVENTARIO
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS inventario (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    libro_isbn TEXT NOT NULL UNIQUE,
                    existencias INTEGER NOT NULL DEFAULT 0,
                    disponibles INTEGER NOT NULL DEFAULT 0,
                    estado TEXT NOT NULL DEFAULT 'DISPONIBLE',

                    FOREIGN KEY (libro_isbn)
                        REFERENCES libros(isbn)
                );
            """);

            // ==========================
            // TABLA MOVIMIENTOS INVENTARIO
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS movimientos_inventario (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    libro_isbn TEXT NOT NULL,
                    tipo TEXT NOT NULL,
                    cantidad INTEGER NOT NULL,
                    fecha TEXT NOT NULL,
                    motivo TEXT,

                    FOREIGN KEY (libro_isbn)
                        REFERENCES libros(isbn)
                );
            """);

            // ==========================
            // TABLA PRESTAMOS
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS prestamos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    cliente_cedula TEXT NOT NULL,
                    libro_isbn TEXT NOT NULL,
                    usuario_cedula TEXT NOT NULL,
                    fecha_prestamo TEXT NOT NULL,
                    fecha_limite TEXT NOT NULL,
                    fecha_devolucion TEXT,
                    estado TEXT NOT NULL,

                    FOREIGN KEY (cliente_cedula)
                        REFERENCES clientes(cedula),

                    FOREIGN KEY (libro_isbn)
                        REFERENCES libros(isbn),

                    FOREIGN KEY (usuario_cedula)
                        REFERENCES usuarios(cedula)
                );
            """);

            // ==========================
            // TABLA CONFIGURACION MOROSIDAD
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS configuracion_morosidad (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    monto_base REAL NOT NULL DEFAULT 0,
                    monto_por_dia REAL NOT NULL DEFAULT 0,
                    dias_gracia INTEGER NOT NULL DEFAULT 0,
                    acumulativa INTEGER NOT NULL DEFAULT 1
                );
            """);

            // ==========================
            // TABLA MULTAS
            // ==========================
            st.execute("""
                CREATE TABLE IF NOT EXISTS multas (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    prestamo_id INTEGER NOT NULL,
                    monto REAL NOT NULL,
                    motivo TEXT NOT NULL,
                    fecha_multa TEXT NOT NULL,
                    estado TEXT NOT NULL DEFAULT 'PENDIENTE',

                    FOREIGN KEY (prestamo_id)
                        REFERENCES prestamos(id)
                );
            """);

            System.out.println("======================================");
            System.out.println(" Base de datos creada correctamente.");
            System.out.println("======================================");
        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}