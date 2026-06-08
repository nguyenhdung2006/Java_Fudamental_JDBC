package ra.edu.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/productmanagement";
    private static final String USER = "postgres";
    private static final String PASSWORD = "@Mph13nhd";

    public static Connection openConnection() {
        Connection conn = null;
        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("Không tìm thấy Driver PostgreSQL");
        } catch (SQLException e) {
            System.out.println("Kết nối database thất bại");
        }
        return conn;
    }
}