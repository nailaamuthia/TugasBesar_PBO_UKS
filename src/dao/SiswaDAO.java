package dao;

import model.Siswa;
import util.DatabaseHelper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Class SiswaDAO
 * Digunakan untuk melakukan operasi CRUD pada tabel siswa menggunakan JDBC
 */
public class SiswaDAO {

    /**
     * CREATE: Menambahkan data siswa baru ke database
     */
    public void insertSiswa(Siswa siswa) {
        String sql = "INSERT INTO siswa (nis, nama, kelas) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, siswa.getNis());
            ps.setString(2, siswa.getNama());
            ps.setString(3, siswa.getKelas());

            ps.executeUpdate();
            System.out.println("Data siswa berhasil ditambahkan.");

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan siswa: " + e.getMessage());
        }
    }

    /**
     * READ: Mengambil semua data siswa dari database
     */
    public List<Siswa> getAllSiswa() {
        List<Siswa> list = new ArrayList<>();
        String sql = "SELECT id, nis, nama, kelas FROM siswa ORDER BY id ASC";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nis = rs.getString("nis");
                String nama = rs.getString("nama");
                String kelas = rs.getString("kelas");

                list.add(new Siswa(id, nis, nama, kelas));
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data siswa: " + e.getMessage());
        }

        return list;
    }

    /**
     * READ: Mengambil data siswa berdasarkan ID
     */
    public Siswa getSiswaById(int idCari) {
        String sql = "SELECT id, nis, nama, kelas FROM siswa WHERE id = ?";
        Siswa siswa = null;

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idCari);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String nis = rs.getString("nis");
                    String nama = rs.getString("nama");
                    String kelas = rs.getString("kelas");

                    siswa = new Siswa(id, nis, nama, kelas);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil siswa by ID: " + e.getMessage());
        }

        return siswa;
    }

    /**
     * UPDATE: Mengubah data siswa berdasarkan ID
     */
    public void updateSiswa(Siswa siswa) {
        String sql = "UPDATE siswa SET nis = ?, nama = ?, kelas = ? WHERE id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, siswa.getNis());
            ps.setString(2, siswa.getNama());
            ps.setString(3, siswa.getKelas());
            ps.setInt(4, siswa.getId());

            int affected = ps.executeUpdate();
            if (affected > 0) {
                System.out.println("Data siswa berhasil diupdate.");
            } else {
                System.out.println("Data siswa tidak ditemukan.");
            }

        } catch (SQLException e) {
            System.out.println("Gagal update siswa: " + e.getMessage());
        }
    }

    /**
     * DELETE: Menghapus data siswa berdasarkan ID
     */
    public void deleteSiswa(int idHapus) {
        String sql = "DELETE FROM siswa WHERE id = ?";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idHapus);

            int affected = ps.executeUpdate();
            if (affected > 0) {
                System.out.println("Data siswa berhasil dihapus.");
            } else {
                System.out.println("Data siswa tidak ditemukan.");
            }

        } catch (SQLException e) {
            System.out.println("Gagal hapus siswa: " + e.getMessage());
        }
    }
}