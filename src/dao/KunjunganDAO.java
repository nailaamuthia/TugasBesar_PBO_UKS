package dao;

import model.Kunjungan;
import util.DatabaseHelper;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Class KunjunganDAO
 * Digunakan untuk menyimpan dan mengambil data kunjungan UKS menggunakan JDBC
 */
public class KunjunganDAO {

    /**
     * CREATE: Menyimpan data kunjungan ke database (tanpa return ID)
     */
    public void insertKunjungan(Kunjungan k) {
        String sql = "INSERT INTO kunjungan (siswa_id, tanggal, keluhan, tindak_lanjut, catatan) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, k.getSiswaId());
            ps.setTimestamp(2, Timestamp.valueOf(k.getTanggal()));
            ps.setString(3, k.getKeluhan());
            ps.setString(4, k.getTindakLanjut());
            ps.setString(5, k.getCatatan());

            ps.executeUpdate();
            System.out.println("Kunjungan berhasil dicatat.");

        } catch (SQLException e) {
            System.out.println("Gagal mencatat kunjungan: " + e.getMessage());
        }
    }

    /**
     * CREATE: Menyimpan data kunjungan dan mengembalikan ID kunjungan yang baru dibuat
     * Method ini digunakan saat pemberian obat (butuh ID kunjungan)
     */
    public int insertKunjunganReturnId(Kunjungan k) {
        String sql = "INSERT INTO kunjungan (siswa_id, tanggal, keluhan, tindak_lanjut, catatan) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     sql,
                     Statement.RETURN_GENERATED_KEYS
             )) {

            ps.setInt(1, k.getSiswaId());
            ps.setTimestamp(2, Timestamp.valueOf(k.getTanggal()));
            ps.setString(3, k.getKeluhan());
            ps.setString(4, k.getTindakLanjut());
            ps.setString(5, k.getCatatan());

            ps.executeUpdate();

            // Mengambil ID kunjungan yang baru dibuat
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int idBaru = rs.getInt(1);
                    System.out.println("Kunjungan berhasil dicatat (ID: " + idBaru + ").");
                    return idBaru;
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencatat kunjungan: " + e.getMessage());
        }

        return -1; // jika gagal
    }

    /**
     * READ: Mengambil riwayat kunjungan berdasarkan ID siswa
     */
    public List<Kunjungan> getKunjunganBySiswaId(int siswaId) {
        List<Kunjungan> list = new ArrayList<>();

        String sql = "SELECT id, siswa_id, tanggal, keluhan, tindak_lanjut, catatan " +
                     "FROM kunjungan WHERE siswa_id = ? ORDER BY tanggal DESC";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, siswaId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    int sid = rs.getInt("siswa_id");
                    Timestamp ts = rs.getTimestamp("tanggal");
                    LocalDateTime tanggal = ts.toLocalDateTime();
                    String keluhan = rs.getString("keluhan");
                    String tindak = rs.getString("tindak_lanjut");
                    String catatan = rs.getString("catatan");

                    list.add(new Kunjungan(
                            id,
                            sid,
                            tanggal,
                            keluhan,
                            tindak,
                            catatan
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil riwayat kunjungan: " + e.getMessage());
        }

        return list;
    }
}