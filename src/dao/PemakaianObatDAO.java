package dao;

import util.DatabaseHelper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Class PemakaianObatDAO
 * Menyimpan data obat yang diberikan saat kunjungan (JDBC)
 */
public class PemakaianObatDAO {

    /**
     * CREATE: mencatat pemakaian obat untuk kunjungan tertentu
     */
    public void insertPemakaianObat(int kunjunganId, int obatId, int jumlah) {
        String sql = "INSERT INTO pemakaian_obat (kunjungan_id, obat_id, jumlah) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, kunjunganId);
            ps.setInt(2, obatId);
            ps.setInt(3, jumlah);

            ps.executeUpdate();
            System.out.println("Pemakaian obat berhasil dicatat.");

        } catch (SQLException e) {
            System.out.println("Gagal mencatat pemakaian obat: " + e.getMessage());
        }
    }
}