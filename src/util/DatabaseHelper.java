package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Class DatabaseHelper
 * Digunakan untuk mengatur koneksi ke database MySQL
 */
public class DatabaseHelper {

    // Konfigurasi koneksi database
    private static final String URL =
            "jdbc:mysql://localhost:3306/uks_pbo?useSSL=false&serverTimezone=Asia/Jakarta";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * Method untuk mendapatkan koneksi database
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Method untuk mengetes koneksi database
     */
    public static void testConnection() {
        try (Connection conn = getConnection()) {
            System.out.println("Koneksi ke database BERHASIL.");
        } catch (SQLException e) {
            System.out.println("Koneksi ke database GAGAL: " + e.getMessage());
        }
    }
}