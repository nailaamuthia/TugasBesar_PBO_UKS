package dao;

import model.Obat;
import util.DatabaseHelper;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Class ObatDAO
 * CRUD data obat dan update stok obat menggunakan JDBC
 */
public class ObatDAO {

    /**
     * CREATE: Menambah obat baru
     */
    public void insertObat(Obat obat) {
        String sql = "INSERT INTO obat (nama, stok, satuan, expired_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, obat.getNama());
            ps.setInt(2, obat.getStok());
            ps.setString(3, obat.getSatuan());
            ps.setDate(4, Date.valueOf(obat.getExpiredDate()));

            ps.executeUpdate();
            System.out.println("Obat berhasil ditambahkan.");

        } catch (SQLException e) {
            System.out.println("Gagal menambah obat: " + e.getMessage());
        }
    }

    /**
     * READ: Ambil semua obat
     */
    public List<Obat> getAllObat() {
        List<Obat> list = new ArrayList<>();
        String sql = "SELECT id, nama, stok, satuan, expired_date FROM obat ORDER BY id ASC";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                int stok = rs.getInt("stok");
                String satuan = rs.getString("satuan");
                Date exp = rs.getDate("expired_date");
                LocalDate expDate = (exp != null) ? exp.toLocalDate() : null;

                list.add(new Obat(id, nama, stok, satuan, expDate));
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data obat: " + e.getMessage());
        }

        return list;
    }

    /**
     * READ: Ambil obat berdasarkan ID
     */
    public Obat getObatById(int idCari) {
        String sql = "SELECT id, nama, stok, satuan, expired_date FROM obat WHERE id = ?";
        Obat obat = null;

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCari);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String nama = rs.getString("nama");
                    int stok = rs.getInt("stok");
                    String satuan = rs.getString("satuan");
                    Date exp = rs.getDate("expired_date");
                    LocalDate expDate = (exp != null) ? exp.toLocalDate() : null;

                    obat = new Obat(id, nama, stok, satuan, expDate);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal ambil obat: " + e.getMessage());
        }

        return obat;
    }

    /**
     * UPDATE: Mengubah stok obat (dipakai saat pemberian obat)
     */
    public void updateStokObat(int idObat, int stokBaru) {
        String sql = "UPDATE obat SET stok = ? WHERE id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, stokBaru);
            ps.setInt(2, idObat);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal update stok obat: " + e.getMessage());
        }
    }

    /**
     * DELETE: Hapus obat berdasarkan ID
     */
    public void deleteObat(int idHapus) {
        String sql = "DELETE FROM obat WHERE id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idHapus);

            int affected = ps.executeUpdate();
            if (affected > 0) {
                System.out.println("Obat berhasil dihapus.");
            } else {
                System.out.println("Obat tidak ditemukan.");
            }

        } catch (SQLException e) {
            System.out.println("Gagal hapus obat: " + e.getMessage());
        }
    }
}