package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {

    private static final String URL = "jdbc:sqlite:data/sistema.db";

    // 🔹 Siempre devuelve una conexión nueva
    public static Connection conectar() {
        try {
            Connection conn = DriverManager.getConnection(URL);
            inicializarBD(conn);
            return conn;
        } catch (SQLException e) {
            System.err.println(" Error al conectar con SQLite: " + e.getMessage());
            return null;
        }
    }

    // 🔹 Inicializa la BD si no existen las tablas
    private static void inicializarBD(Connection conn) {
        try (Statement stmt = conn.createStatement()) {
            String sql = """
                CREATE TABLE IF NOT EXISTS Cliente (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    apellido TEXT NOT NULL,
                    cedula TEXT UNIQUE NOT NULL,
                    edad INTEGER,
                    tipo TEXT,
                    genero TEXT,
                    estado TEXT DEFAULT 'ACTIVO'
                );

                CREATE TABLE IF NOT EXISTS Empleado (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    apellido TEXT NOT NULL,
                    cedula TEXT UNIQUE NOT NULL,
                    cargo TEXT NOT NULL,
                    estado TEXT DEFAULT 'ACTIVO'
                );

                CREATE TABLE IF NOT EXISTS Producto (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nombre TEXT NOT NULL,
                    tipo TEXT NOT NULL,
                    precio REAL NOT NULL,
                    cantidad INTEGER NOT NULL DEFAULT 0,
                    descripcion TEXT,
                    estado TEXT DEFAULT 'ACTIVO'
                );

                CREATE TABLE IF NOT EXISTS Factura (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    idCliente INTEGER NOT NULL,
                    idEmpleado INTEGER NOT NULL,
                    fecha TEXT DEFAULT CURRENT_TIMESTAMP,
                    total REAL NOT NULL,
                    estado TEXT DEFAULT 'ACTIVO',
                    FOREIGN KEY (idCliente) REFERENCES Cliente(id),
                    FOREIGN KEY (idEmpleado) REFERENCES Empleado(id)
                );

                CREATE TABLE IF NOT EXISTS DetalleFactura (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    idFactura INTEGER NOT NULL,
                    idProducto INTEGER NOT NULL,
                    cantidad INTEGER NOT NULL,
                    subtotal REAL NOT NULL,
                    FOREIGN KEY (idFactura) REFERENCES Factura(id),
                    FOREIGN KEY (idProducto) REFERENCES Producto(id)
                );
            """;
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            System.err.println(" Error al inicializar la base de datos: " + e.getMessage());
        }
    }
}
