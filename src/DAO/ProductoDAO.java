package DAO;

import Conexion.Conexion;
import Entidades.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ProductoDAO {
    

    //  INSERTAR
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO Producto (nombre, tipo, precio, cantidad, descripcion, estado) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getTipo());
            stmt.setDouble(3, p.getPrecio());
            stmt.setInt(4, p.getCantidad());
            stmt.setString(5, p.getDescripcion());
            stmt.setString(6, p.getEstado());
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            if (e.getMessage().contains("UNIQUE constraint failed")) {
                JOptionPane.showMessageDialog(null, " El producto ya existe.", "Duplicado", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, " Error al insertar producto: " + e.getMessage());
            }
            return false;
        }
    }

    //  MODIFICAR
    public boolean modificar(Producto p) {
        String sql = "UPDATE Producto SET nombre=?, tipo=?, precio=?, cantidad=?, descripcion=?, estado=? WHERE id=?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNombre());
            stmt.setString(2, p.getTipo());
            stmt.setDouble(3, p.getPrecio());
            stmt.setInt(4, p.getCantidad());
            stmt.setString(5, p.getDescripcion());
            stmt.setString(6, p.getEstado());
            stmt.setInt(7, p.getId());
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, " Error al modificar producto: " + e.getMessage());
            return false;
        }
    }

    //  BORRADO LÓGICO
    public boolean eliminar(int id) {
        String sql = "UPDATE Producto SET estado='INACTIVO' WHERE id=?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, " Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }

    //  LISTAR ACTIVOS
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Producto WHERE estado='ACTIVO' ORDER BY nombre";
        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad"),
                        rs.getString("descripcion")
                );
                p.setEstado(rs.getString("estado"));
                lista.add(p);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, " Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    //  BUSCAR
    public List<Producto> buscar(String texto) {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Producto WHERE estado='ACTIVO' AND nombre LIKE ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + texto + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad"),
                        rs.getString("descripcion")
                );
                p.setEstado(rs.getString("estado"));
                lista.add(p);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, " Error al buscar producto: " + e.getMessage());
        }
        return lista;
    }

    //  OBTENER POR ID
    public Producto obtenerPorID(int id) {
    String sql = "SELECT * FROM Producto WHERE id = ?";
    Producto p = null;

    try (Connection conn = Conexion.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            p = new Producto(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("tipo"),
                rs.getDouble("precio"),
                rs.getInt("cantidad"),
                rs.getString("descripcion")
            );
            p.setEstado(rs.getString("estado"));
        }

    } catch (SQLException e) {
        System.err.println(" Error al obtener producto por ID: " + e.getMessage());
    }

    return p;
}
}
