import java.sql.Connection;
import java.sql.DriverManager;

public class conexion {

    public static Connection conectar() {

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

           con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/Codigodebarras_tienda",
    "root",
    "Kathy2026!"
);
           

            System.out.println("Conectado");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }

        return con;
    }
}

