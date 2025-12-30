package model;

/**
 * Class Siswa
 * Digunakan untuk menyimpan data siswa UKS
 */
public class Siswa {
    private int id;
    private String nis;
    private String nama;
    private String kelas;

    /**
     * Constructor untuk input data baru (tanpa id)
     */
    public Siswa(String nis, String nama, String kelas) {
        this.nis = nis;
        this.nama = nama;
        this.kelas = kelas;
    }

    /**
     * Constructor untuk data dari database (pakai id)
     */
    public Siswa(int id, String nis, String nama, String kelas) {
        this.id = id;
        this.nis = nis;
        this.nama = nama;
        this.kelas = kelas;
    }

    // Getter & Setter (untuk akses data)
    public int getId() { return id; }
    public String getNis() { return nis; }
    public String getNama() { return nama; }
    public String getKelas() { return kelas; }

    public void setId(int id) { this.id = id; }
    public void setNis(String nis) { this.nis = nis; }
    public void setNama(String nama) { this.nama = nama; }
    public void setKelas(String kelas) { this.kelas = kelas; }

    /**
     * Menampilkan data siswa dalam bentuk teks
     */
    @Override
    public String toString() {
        return "ID: " + id + " | NIS: " + nis + " | Nama: " + nama + " | Kelas: " + kelas;
    }
}