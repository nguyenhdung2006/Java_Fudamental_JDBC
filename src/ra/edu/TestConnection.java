package ra.edu;

import ra.edu.config.DBConnection;

import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        Connection conn = DBConnection.openConnection();

        if (conn != null) {
            System.out.println("Kết nối PostgreSQL thành công!");
        } else {
            System.out.println("Kết nối PostgreSQL thất bại!");
        }
    }
}