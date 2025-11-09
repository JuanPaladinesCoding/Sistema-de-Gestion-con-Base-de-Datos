package DAO;

import Conexion.Conexion;
import Entidades.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ClienteDAO {

    public boolean existeCedula(String cedula) {
    String sql = "SELECT COUNT(*) FROM Cliente WHERE cedula = ?";
    try (Connection conn = Conexion.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, cedula);
        ResultSet rs = stmt.executeQuery();
        return rs.next() && rs.getInt(1) > 0;
    } catch (SQLException e) {
        System.err.println("Error al verificar cédula: " + e.getMessage());
        return false;
    }
}
    public boolean insertar(Cliente cliente) {
       if (existeCedula(cliente.getCedula())) {
    JOptionPane.showMessageDialog(null, "️ Ya existe un cliente con esta cédula.");
    return false;
}
        String sql = "INSERT INTO Cliente (nombre, apellido, cedula, edad, tipo, genero, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";
    try (Connection conn = Conexion.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, cliente.getNombre());
        stmt.setString(2, cliente.getApellido());
        stmt.setString(3, cliente.getCedula());
        stmt.setInt(4, cliente.getEdad());
        stmt.setString(5, cliente.getTipo());
        stmt.setString(6, cliente.getGenero());
        stmt.setString(7, cliente.getEstado());

        int filas = stmt.executeUpdate();
        return filas > 0;

    } catch (SQLException e) {
        if (e.getMessage().contains("UNIQUE constraint failed: Cliente.cedula")) {
            JOptionPane.showMessageDialog(null, "️ La cédula ingresada ya existe en la base de datos.", "Registro duplicado", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, " Error al insertar cliente: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        System.err.println(" Error al insertar cliente: " + e.getMessage());
        return false;
    }
    }

    // ✅ MODIFICAR cliente existente
    public boolean modificar(Cliente cliente) {
        String sql = "UPDATE Cliente SET nombre=?, apellido=?, cedula=?, edad=?, tipo=?, genero=?, estado=? WHERE id=?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNombre());
            stmt.setString(2, cliente.getApellido());
            stmt.setString(3, cliente.getCedula());
            stmt.setInt(4, cliente.getEdad());
            stmt.setString(5, cliente.getTipo());
            stmt.setString(6, cliente.getGenero());
            stmt.setString(7, cliente.getEstado());
            stmt.setInt(8, cliente.getID());

            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println(" Error al modificar cliente: " + e.getMessage());
            return false;
        }
    }

    //  BORRADO LÓGICO (desactivar cliente)
    public boolean eliminar(int id) {
        String sql = "UPDATE Cliente SET estado = 'INACTIVO' WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println(" Error al desactivar cliente: " + e.getMessage());
            return false;
        }
    }

    //  REACTIVAR cliente (opcional)
    public boolean reactivar(int id) {
        String sql = "UPDATE Cliente SET estado = 'ACTIVO' WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int filas = stmt.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println(" Error al reactivar cliente: " + e.getMessage());
            return false;
        }
    }

    //  LISTAR todos los clientes ACTIVOS
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Cliente WHERE estado = 'ACTIVO' ORDER BY nombre";

        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("cedula"),
                        rs.getInt("edad"),
                        rs.getString("genero"),
                        rs.getString("tipo")
                );
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }

        } catch (SQLException e) {
            System.err.println(" Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }

    //  LISTAR clientes INACTIVOS (para ver o reactivar)
    public List<Cliente> listarInactivos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Cliente WHERE estado = 'INACTIVO' ORDER BY nombre";

        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("cedula"),
                        rs.getInt("edad"),
                        rs.getString("genero"),
                        rs.getString("tipo")
                );
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }

        } catch (SQLException e) {
            System.err.println(" Error al listar clientes inactivos: " + e.getMessage());
        }
        return lista;
    }

    //  BUSCAR clientes activos por nombre o apellido
    public List<Cliente> buscar(String texto) {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Cliente WHERE estado = 'ACTIVO' AND (nombre LIKE ? OR apellido LIKE ?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + texto + "%");
            stmt.setString(2, "%" + texto + "%");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("cedula"),
                        rs.getInt("edad"),
                        rs.getString("genero"),
                        rs.getString("tipo")
                );
                c.setEstado(rs.getString("estado"));
                lista.add(c);
            }

        } catch (SQLException e) {
            System.err.println(" Error al buscar cliente: " + e.getMessage());
        }

        return lista;
    }

    //  OBTENER cliente por ID
    public Cliente obtenerPorID(int id) {
        String sql = "SELECT * FROM Cliente WHERE id = ?";
        Cliente c = null;

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                c = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("cedula"),
                        rs.getInt("edad"),
                        rs.getString("genero"),
                        rs.getString("tipo")
                );
                c.setEstado(rs.getString("estado"));
            }

        } catch (SQLException e) {
            System.err.println(" Error al obtener cliente por ID: " + e.getMessage());
        }

        return c;
    }
    public List<Cliente> listarOrdenado(String criterio) {
    List<Cliente> lista = new ArrayList<>();

    // Validamos el criterio
    String campo;
    switch (criterio) {
        case "Apellido":
            campo = "apellido";
            break;
        case "Edad":
            campo = "edad";
            break;
        default:
            campo = "nombre";
            break;
    }

    String sql = "SELECT * FROM Cliente WHERE estado = 'ACTIVO' ORDER BY " + campo;

    try (Connection conn = Conexion.conectar();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Cliente c = new Cliente(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("cedula"),
                    rs.getInt("edad"),
                    rs.getString("genero"),
                    rs.getString("tipo")
            );
            c.setEstado(rs.getString("estado"));
            lista.add(c);
        }

    } catch (SQLException e) {
        System.err.println(" Error al listar clientes ordenados: " + e.getMessage());
    }

    return lista;
}
}
