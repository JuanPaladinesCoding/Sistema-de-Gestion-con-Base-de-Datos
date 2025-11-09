package DAO;

import Conexion.Conexion;
import Entidades.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {

    // INSERTAR nuevo empleado
    public boolean insertar(Empleado e) {
        String sql = "INSERT INTO Empleado (nombre, apellido, cedula, cargo, estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getNombre());
            stmt.setString(2, e.getApellido());
            stmt.setString(3, e.getCedula());
            stmt.setString(4, e.getCargo());
            stmt.setString(5, e.getEstado());

            return stmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println(" Error al insertar empleado: " + ex.getMessage());
            return false;
        }
    }

    //  MODIFICAR empleado existente
    public boolean modificar(Empleado e) {
        String sql = "UPDATE Empleado SET nombre=?, apellido=?, cedula=?, cargo=?, estado=? WHERE id=?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getNombre());
            stmt.setString(2, e.getApellido());
            stmt.setString(3, e.getCedula());
            stmt.setString(4, e.getCargo());
            stmt.setString(5, e.getEstado());
            stmt.setInt(6, e.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println(" Error al modificar empleado: " + ex.getMessage());
            return false;
        }
    }

    //  BORRADO LÓGICO 
    public boolean eliminar(int id) {
        String sql = "UPDATE Empleado SET estado = 'INACTIVO' WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println(" Error al desactivar empleado: " + ex.getMessage());
            return false;
        }
    }

    // REACTIVAR empleado
    public boolean reactivar(int id) {
        String sql = "UPDATE Empleado SET estado = 'ACTIVO' WHERE id = ?";
        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println(" Error al reactivar empleado: " + ex.getMessage());
            return false;
        }
    }

    // LISTAR empleados activos
    public List<Empleado> listar() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM Empleado WHERE estado = 'ACTIVO' ORDER BY nombre";

        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Empleado e = new Empleado();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setCedula(rs.getString("cedula"));
                e.setCargo(rs.getString("cargo"));
                e.setEstado(rs.getString("estado"));
                lista.add(e);
            }

        } catch (SQLException ex) {
            System.err.println(" Error al listar empleados: " + ex.getMessage());
        }
        return lista;
    }

    // LISTAR empleados inactivos
    public List<Empleado> listarInactivos() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM Empleado WHERE estado = 'INACTIVO' ORDER BY nombre";

        try (Connection conn = Conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Empleado e = new Empleado();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setCedula(rs.getString("cedula"));
                e.setCargo(rs.getString("cargo"));
                e.setEstado(rs.getString("estado"));
                lista.add(e);
            }

        } catch (SQLException ex) {
            System.err.println(" Error al listar empleados inactivos: " + ex.getMessage());
        }
        return lista;
    }

    //  BUSCAR empleados activos por nombre o apellido
    public List<Empleado> buscar(String texto) {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM Empleado WHERE estado = 'ACTIVO' AND (nombre LIKE ? OR apellido LIKE ?)";

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + texto + "%");
            stmt.setString(2, "%" + texto + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Empleado e = new Empleado();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setCedula(rs.getString("cedula"));
                e.setCargo(rs.getString("cargo"));
                e.setEstado(rs.getString("estado"));
                lista.add(e);
            }

        } catch (SQLException ex) {
            System.err.println(" Error al buscar empleados: " + ex.getMessage());
        }

        return lista;
    }

    // OBTENER empleado por ID
    public Empleado obtenerPorID(int id) {
        String sql = "SELECT * FROM Empleado WHERE id = ?";
        Empleado e = null;

        try (Connection conn = Conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                e = new Empleado();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                e.setCedula(rs.getString("cedula"));
                e.setCargo(rs.getString("cargo"));
                e.setEstado(rs.getString("estado"));
            }

        } catch (SQLException ex) {
            System.err.println(" Error al obtener empleado por ID: " + ex.getMessage());
        }

        return e;
    }
}
