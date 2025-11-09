package DAO;

import Conexion.Conexion;
import Entidades.Factura;
import Entidades.DetalleFactura;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FacturaDAO {

    //  Insertar factura con sus detalles
    public boolean insertar(Factura factura) {
        String sqlFactura = "INSERT INTO Factura (idCliente, idEmpleado, total, estado) VALUES (?, ?, ?, 'ACTIVO')";
        String sqlDetalle = "INSERT INTO DetalleFactura (idFactura, idProducto, cantidad, subtotal) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexion.conectar()) {
            conn.setAutoCommit(false);

            // Insertar factura
            PreparedStatement stmtFactura = conn.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS);
            stmtFactura.setInt(1, factura.getIdCliente());
            stmtFactura.setInt(2, factura.getIdEmpleado());
            stmtFactura.setDouble(3, factura.getTotal());
            stmtFactura.executeUpdate();

            // Obtener ID generado
            ResultSet rs = stmtFactura.getGeneratedKeys();
            int idFactura = 0;
            if (rs.next()) idFactura = rs.getInt(1);

            // Insertar detalles
            PreparedStatement stmtDetalle = conn.prepareStatement(sqlDetalle);
            for (DetalleFactura d : factura.getDetalles()) {
                stmtDetalle.setInt(1, idFactura);
                stmtDetalle.setInt(2, d.getIdProducto());
                stmtDetalle.setInt(3, d.getCantidad());
                stmtDetalle.setDouble(4, d.getSubtotal());
                stmtDetalle.executeUpdate();
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            System.err.println(" Error al insertar factura: " + e.getMessage());
            return false;
        }
    }

    //  Listar facturas activas
    public List<Factura> listar() {
        List<Factura> lista = new ArrayList<>();
        String sql = "SELECT * FROM Factura WHERE estado = 'ACTIVO' ORDER BY fecha DESC";

        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Factura f = new Factura(
                        rs.getInt("id"),
                        rs.getInt("idCliente"),
                        rs.getInt("idEmpleado"),
                        rs.getString("fecha"),
                        rs.getDouble("total"),
                        rs.getString("estado")
                );
                lista.add(f);
            }

        } catch (SQLException e) {
            System.err.println(" Error al listar facturas: " + e.getMessage());
        }
        return lista;
    }

    //  Borrado lógico
    public boolean eliminar(int id) {
        String sql = "UPDATE Factura SET estado = 'ANULADA' WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(" Error al anular factura: " + e.getMessage());
            return false;
        }
    }
    public Factura obtenerPorID(int id) {
    String sql = "SELECT * FROM Factura WHERE id = ?";
    Factura f = null;

    try (Connection conn = Conexion.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            f = new Factura(
                rs.getInt("id"),
                rs.getInt("idCliente"),
                rs.getInt("idEmpleado"),
                rs.getString("fecha"),
                rs.getDouble("total"),
                rs.getString("estado")
            );
        }

    } catch (SQLException e) {
        System.err.println(" Error al obtener factura por ID: " + e.getMessage());
    }

    return f;
}
}
