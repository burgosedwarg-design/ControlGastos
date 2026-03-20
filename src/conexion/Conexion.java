package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection conectar() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost/control_gastos",
                "root",
                "Aa7847645."
            );
            System.out.println("Conexión exitosa");
            return con;
        } catch (Exception e) {
            System.out.println("Error: " + e);
            return null;
        }
    }
}
