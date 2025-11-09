package DAO;

import Conexion.Conexion;
import Entidades.DetalleFactura;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleFacturaDAO {

    //  INSERTAR nuevo detalle de factura
    public boolean insertar(DetalleFactura d) {
        String sql = "INSERT INTO DetalleFactura (idFactura, idProducto, cantidad, subtotal) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, d.getIdFactura());
            stmt.setInt(2, d.getIdProducto());
            stmt.setInt(3, d.getCantidad());
            stmt.setDouble(4, d.getSubtotal());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println(" Error al insertar detalle: " + e.getMessage());
            return false;
        }
    }

    //  LISTAR detalles por factura
    public List<DetalleFactura> listarPorFactura(int idFactura) {
        List<DetalleFactura> lista = new ArrayList<>();
        String sql = "SELECT * FROM DetalleFactura WHERE idFactura = ?";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idFactura);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                DetalleFactura d = new DetalleFactura();
                d.setId(rs.getInt("id"));
                d.setIdFactura(rs.getInt("idFactura"));
                d.setIdProducto(rs.getInt("idProducto"));
                d.setCantidad(rs.getInt("cantidad"));
                d.setSubtotal(rs.getDouble("subtotal"));
                lista.add(d);
            }

        } catch (SQLException e) {
            System.err.println(" Error al listar detalles: " + e.getMessage());
        }

        return lista;
    }

    //  ELIMINAR todos los detalles de una factura (si se anula)
    public boolean eliminarPorFactura(int idFactura) {
        String sql = "DELETE FROM DetalleFactura WHERE idFactura = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idFactura);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println(" Error al eliminar detalles: " + e.getMessage());
            return false;
        }
    }
}
