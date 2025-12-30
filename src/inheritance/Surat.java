package inheritance;

import java.time.LocalDate;

/**
 * Superclass Surat
 * Menyimpan atribut umum dari sebuah surat
 */
public class Surat {
    protected String nomorSurat;
    protected LocalDate tanggal;

    /**
     * Constructor superclass
     */
    public Surat(String nomorSurat, LocalDate tanggal) {
        this.nomorSurat = nomorSurat;
        this.tanggal = tanggal;
    }

    public String getNomorSurat() {
        return nomorSurat;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }
}
