package Conexion;

import Conexion.Conexion;
import java.sql.Connection;

public class TestConexion {
    public static void main(String[] args) {
        Connection conn = Conexion.conectar();
        if (conn != null) {
            System.out.println(" Base de datos lista y tablas creadas correctamente.");
        }
        //Conexion.cerrar();
    }
}
