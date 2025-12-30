package service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Class PelayananUKSImpl
 * Implementasi dari interface PelayananUKS
 */
public class PelayananUKSImpl implements PelayananUKS {

    /**
     * Membuat nomor surat dengan format:
     * UKS/<idSiswa>/<ddMMyyyy>
     */
    @Override
    public String generateNomorSurat(int idSiswa, LocalDate tanggal) {
        // Manipulasi Date (poin e nanti kepake juga)
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("ddMMyyyy");
        String tgl = tanggal.format(fmt);

        // Manipulasi String
        return "UKS/" + idSiswa + "/" + tgl;
    }

    /**
     * Membuat isi surat izin sakit dalam bentuk text
     */
    @Override
    public String generateIsiSurat(String nama, String kelas, String alasan, LocalDate tanggal) {
        // Manipulasi String: kapital untuk nama (poin e)
        String namaCaps = nama.toUpperCase();

        // Manipulasi Date
        String tgl = tanggal.format(DateTimeFormatter.ofPattern("dd MMMM yyyy"));

        StringBuilder sb = new StringBuilder();
        sb.append("=== SURAT IZIN SAKIT UKS ===\n");
        sb.append("Tanggal : ").append(tgl).append("\n");
        sb.append("Nama    : ").append(namaCaps).append("\n");
        sb.append("Kelas   : ").append(kelas).append("\n");
        sb.append("Alasan  : ").append(alasan).append("\n");
        sb.append("Keterangan: Siswa diizinkan pulang/istirahat sesuai kondisi.\n");
        sb.append("===========================\n");

        return sb.toString();
    }
}
