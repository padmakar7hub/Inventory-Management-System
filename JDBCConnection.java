import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {
    public static void main(String[] args) {
        String url = "jdbc:mariadb://localhost:3306/inventory_db";
        String user = "inventory_user";
        String password = "Kumar inventory@123";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Database Connected Successfully!");
            con.close();
        } catch (SQLException e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }
    }
}
