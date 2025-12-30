package inheritance;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Subclass SuratIzinSakit
 * Mewarisi atribut dari Surat dan menambahkan data khusus surat izin sakit
 */
public class SuratIzinSakit extends Surat {

    private String nama;
    private String kelas;
    private String alasan;

    /**
     * Constructor subclass (memanggil constructor superclass dengan super)
     */
    public SuratIzinSakit(String nomorSurat, LocalDate tanggal, String nama, String kelas, String alasan) {
        super(nomorSurat, tanggal); // inheritance: memanggil constructor superclass
        this.nama = nama;
        this.kelas = kelas;
        this.alasan = alasan;
    }

    /**
     * Method untuk menampilkan surat izin sakit dalam format text
     */
    public String cetakSurat() {
        // Manipulasi Date
        String tgl = tanggal.format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));

        // Manipulasi String
        String namaCaps = nama.toUpperCase();

        StringBuilder sb = new StringBuilder();
        sb.append("=== SURAT IZIN SAKIT UKS (INHERITANCE) ===\n");
        sb.append("Nomor   : ").append(nomorSurat).append("\n");
        sb.append("Tanggal : ").append(tgl).append("\n");
        sb.append("Nama    : ").append(namaCaps).append("\n");
        sb.append("Kelas   : ").append(kelas).append("\n");
        sb.append("Alasan  : ").append(alasan).append("\n");
        sb.append("Keterangan: Siswa diizinkan pulang/istirahat sesuai kondisi.\n");
        sb.append("=========================================\n");

        return sb.toString();
    }
}