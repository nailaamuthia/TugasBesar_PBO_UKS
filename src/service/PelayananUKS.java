package service;

import java.time.LocalDate;

/**
 * Interface PelayananUKS
 * Berisi kontrak (method) layanan UKS yang harus diimplementasikan
 */
public interface PelayananUKS {

    /**
     * Method untuk membuat nomor surat izin sakit
     */
    String generateNomorSurat(int idSiswa, LocalDate tanggal);

    /**
     * Method untuk membuat isi surat izin sakit (format text)
     */
    String generateIsiSurat(String nama, String kelas, String alasan, LocalDate tanggal);
}