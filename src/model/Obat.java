package model;

import java.time.LocalDate;

/**
 * Class Obat
 * Menyimpan data obat dan stok (manajemen obat UKS)
 */
public class Obat {
    private int id;
    private String nama;
    private int stok;
    private String satuan;
    private LocalDate expiredDate;

    /**
     * Constructor untuk input obat baru (tanpa id)
     */
    public Obat(String nama, int stok, String satuan, LocalDate expiredDate) {
        this.nama = nama;
        this.stok = stok;
        this.satuan = satuan;
        this.expiredDate = expiredDate;
    }

    /**
     * Constructor untuk data dari database (pakai id)
     */
    public Obat(int id, String nama, int stok, String satuan, LocalDate expiredDate) {
        this.id = id;
        this.nama = nama;
        this.stok = stok;
        this.satuan = satuan;
        this.expiredDate = expiredDate;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public int getStok() { return stok; }
    public String getSatuan() { return satuan; }
    public LocalDate getExpiredDate() { return expiredDate; }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Obat: " + nama +
                " | Stok: " + stok + " " + satuan +
                " | Exp: " + expiredDate;
    }
}