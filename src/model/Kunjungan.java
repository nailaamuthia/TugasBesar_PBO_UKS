package model;

import java.time.LocalDateTime;

/**
 * Class Kunjungan
 * Menyimpan data kunjungan UKS (seperti catatan di buku besar)
 */
public class Kunjungan {
    private int id;
    private int siswaId;
    private LocalDateTime tanggal;
    private String keluhan;
    private String tindakLanjut; // ISTIRAHAT / PULANG / OBAT (nanti)
    private String catatan;

    /**
     * Constructor untuk input data baru (tanpa id)
     */
    public Kunjungan(int siswaId, LocalDateTime tanggal, String keluhan, String tindakLanjut, String catatan) {
        this.siswaId = siswaId;
        this.tanggal = tanggal;
        this.keluhan = keluhan;
        this.tindakLanjut = tindakLanjut;
        this.catatan = catatan;
    }

    /**
     * Constructor untuk data dari database (pakai id)
     */
    public Kunjungan(int id, int siswaId, LocalDateTime tanggal, String keluhan, String tindakLanjut, String catatan) {
        this.id = id;
        this.siswaId = siswaId;
        this.tanggal = tanggal;
        this.keluhan = keluhan;
        this.tindakLanjut = tindakLanjut;
        this.catatan = catatan;
    }

    public int getId() { return id; }
    public int getSiswaId() { return siswaId; }
    public LocalDateTime getTanggal() { return tanggal; }
    public String getKeluhan() { return keluhan; }
    public String getTindakLanjut() { return tindakLanjut; }
    public String getCatatan() { return catatan; }

    @Override
    public String toString() {
        return "ID Kunjungan: " + id +
                " | SiswaID: " + siswaId +
                " | Tanggal: " + tanggal +
                " | Keluhan: " + keluhan +
                " | Tindak Lanjut: " + tindakLanjut +
                " | Catatan: " + catatan;
    }
}