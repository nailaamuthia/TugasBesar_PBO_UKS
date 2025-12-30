import dao.*;
import exception.StokTidakCukupException;
import inheritance.SuratIzinSakit;
import model.Kunjungan;
import model.Obat;
import model.Siswa;
import service.PelayananUKS;
import service.PelayananUKSImpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

/**
 * Class Main
 * Entry point program Sistem Informasi UKS berbasis PBO
 */
public class Main {

    public static void main(String[] args) {

        // DAO untuk akses database (JDBC)
        SiswaDAO siswaDAO = new SiswaDAO();
        KunjunganDAO kunjunganDAO = new KunjunganDAO();
        ObatDAO obatDAO = new ObatDAO();
        PemakaianObatDAO pemakaianObatDAO = new PemakaianObatDAO();

        // Implementasi interface (poin b)
        PelayananUKS pelayanan = new PelayananUKSImpl();

        Scanner sc = new Scanner(System.in);
        System.out.println("=== SISTEM INFORMASI UKS ===");

        // Menu utama
        while (true) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Kelola Data Siswa (CRUD)");
            System.out.println("2. Kelola Data Obat (CRUD)");
            System.out.println("3. Pelayanan UKS (Kunjungan)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            int pilihMenu;
            try {
                pilihMenu = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }

            if (pilihMenu == 1) {
                menuSiswa(sc, siswaDAO);
            } else if (pilihMenu == 2) {
                menuObat(sc, obatDAO);
            } else if (pilihMenu == 3) {
                menuKunjungan(sc, siswaDAO, pelayanan, kunjunganDAO, obatDAO, pemakaianObatDAO);
            } else if (pilihMenu == 0) {
                System.out.println("Terima kasih. Program selesai.");
                break;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }

        sc.close();
    }

    /**
     * Menu CRUD siswa (JDBC CRUD)
     */
    private static void menuSiswa(Scanner sc, SiswaDAO siswaDAO) {
        while (true) {
            System.out.println("\n=== MENU SISWA ===");
            System.out.println("1. Tambah Siswa");
            System.out.println("2. Lihat Semua Siswa");
            System.out.println("3. Update Siswa");
            System.out.println("4. Hapus Siswa");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");

            int pilih;
            try {
                pilih = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }

            if (pilih == 1) {
                System.out.print("NIS   : ");
                String nis = sc.nextLine();
                System.out.print("Nama  : ");
                String nama = sc.nextLine();
                System.out.print("Kelas : ");
                String kelas = sc.nextLine();

                Siswa s = new Siswa(nis, nama, kelas);
                siswaDAO.insertSiswa(s);

            } else if (pilih == 2) {
                List<Siswa> list = siswaDAO.getAllSiswa();
                System.out.println("\n--- DATA SISWA ---");
                if (list.isEmpty()) System.out.println("Belum ada data.");
                else for (Siswa s : list) System.out.println(s);

            } else if (pilih == 3) {
                System.out.print("ID siswa yang mau diupdate: ");
                int id;
                try { id = Integer.parseInt(sc.nextLine()); }
                catch (NumberFormatException e) { System.out.println("ID harus angka!"); continue; }

                Siswa lama = siswaDAO.getSiswaById(id);
                if (lama == null) { System.out.println("Siswa tidak ditemukan."); continue; }

                System.out.print("NIS baru   : ");
                String nis = sc.nextLine();
                System.out.print("Nama baru  : ");
                String nama = sc.nextLine();
                System.out.print("Kelas baru : ");
                String kelas = sc.nextLine();

                Siswa baru = new Siswa(id, nis, nama, kelas);
                siswaDAO.updateSiswa(baru);

            } else if (pilih == 4) {
                System.out.print("ID siswa yang mau dihapus: ");
                int id;
                try { id = Integer.parseInt(sc.nextLine()); }
                catch (NumberFormatException e) { System.out.println("ID harus angka!"); continue; }

                siswaDAO.deleteSiswa(id);

            } else if (pilih == 0) {
                break;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
    }

    /**
     * Menu CRUD obat (JDBC CRUD)
     */
    private static void menuObat(Scanner sc, ObatDAO obatDAO) {
        while (true) {
            System.out.println("\n=== MENU OBAT ===");
            System.out.println("1. Tambah Obat");
            System.out.println("2. Lihat Semua Obat");
            System.out.println("3. Hapus Obat");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");

            int pilih;
            try {
                pilih = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }

            if (pilih == 1) {
                System.out.print("Nama obat: ");
                String nama = sc.nextLine();

                System.out.print("Stok awal: ");
                int stok;
                try { stok = Integer.parseInt(sc.nextLine()); }
                catch (NumberFormatException e) { System.out.println("Stok harus angka!"); continue; }

                System.out.print("Satuan (tablet/butir/ml/botol): ");
                String satuan = sc.nextLine();

                System.out.print("Expired (yyyy-mm-dd): ");
                String expStr = sc.nextLine();

                Obat o = new Obat(nama, stok, satuan, LocalDate.parse(expStr));
                obatDAO.insertObat(o);

            } else if (pilih == 2) {
                List<Obat> list = obatDAO.getAllObat();
                System.out.println("\n--- DATA OBAT ---");
                if (list.isEmpty()) System.out.println("Belum ada data obat.");
                else for (Obat o : list) System.out.println(o);

            } else if (pilih == 3) {
                System.out.print("ID obat yang mau dihapus: ");
                int id;
                try { id = Integer.parseInt(sc.nextLine()); }
                catch (NumberFormatException e) { System.out.println("ID harus angka!"); continue; }

                obatDAO.deleteObat(id);

            } else if (pilih == 0) {
                break;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
    }

    /**
     * Menu pelayanan UKS (kunjungan + tindak lanjut)
     */
    private static void menuKunjungan(
            Scanner sc,
            SiswaDAO siswaDAO,
            PelayananUKS pelayanan,
            KunjunganDAO kunjunganDAO,
            ObatDAO obatDAO,
            PemakaianObatDAO pemakaianObatDAO
    ) {
        while (true) {
            System.out.println("\n=== MENU PELAYANAN UKS ===");
            System.out.println("1. Catat Kunjungan");
            System.out.println("2. Lihat Riwayat Kunjungan Siswa");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");

            int pilih;
            try {
                pilih = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                continue;
            }

            if (pilih == 1) {
                catatKunjungan(sc, siswaDAO, pelayanan, kunjunganDAO, obatDAO, pemakaianObatDAO);
            } else if (pilih == 2) {
                lihatRiwayat(sc, siswaDAO, kunjunganDAO);
            } else if (pilih == 0) {
                break;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
    }

    /**
     * Proses catat kunjungan:
     * ISTIRAHAT / PULANG / OBAT
     */
    private static void catatKunjungan(
            Scanner sc,
            SiswaDAO siswaDAO,
            PelayananUKS pelayanan,
            KunjunganDAO kunjunganDAO,
            ObatDAO obatDAO,
            PemakaianObatDAO pemakaianObatDAO
    ) {

        // Pilih siswa
        List<Siswa> siswaList = siswaDAO.getAllSiswa();
        if (siswaList.isEmpty()) {
            System.out.println("Data siswa kosong. Tambahkan siswa dulu.");
            return;
        }

        System.out.println("\n--- PILIH SISWA ---");
        for (Siswa s : siswaList) System.out.println(s);

        System.out.print("Masukkan ID siswa: ");
        int idSiswa;
        try { idSiswa = Integer.parseInt(sc.nextLine()); }
        catch (NumberFormatException e) { System.out.println("ID harus angka!"); return; }

        Siswa siswa = siswaDAO.getSiswaById(idSiswa);
        if (siswa == null) {
            System.out.println("Siswa tidak ditemukan.");
            return;
        }

        System.out.print("Keluhan: ");
        String keluhan = sc.nextLine();

        System.out.println("\nTindak lanjut:");
        System.out.println("1. Istirahat di UKS");
        System.out.println("2. Dipulangkan (buat surat izin)");
        System.out.println("3. Diberi Obat (stok berkurang)");
        System.out.print("Pilih: ");

        int tindak;
        try { tindak = Integer.parseInt(sc.nextLine()); }
        catch (NumberFormatException e) { System.out.println("Input harus angka!"); return; }

        LocalDateTime waktu = LocalDateTime.now();

        if (tindak == 1) {
            // Simpan kunjungan ISTIRAHAT
            Kunjungan k = new Kunjungan(siswa.getId(), waktu, keluhan, "ISTIRAHAT", "Istirahat di UKS");
            kunjunganDAO.insertKunjungan(k);
            System.out.println("Siswa diminta istirahat di UKS.");

        } else if (tindak == 2) {
            // Simpan kunjungan PULANG
            Kunjungan k = new Kunjungan(siswa.getId(), waktu, keluhan, "PULANG", "Dipulangkan");
            kunjunganDAO.insertKunjungan(k);

            // Buat surat izin
            cetakSuratPulang(pelayanan, siswa, keluhan);

        } else if (tindak == 3) {
            // OBAT: pilih obat + input jumlah + cek stok + stok berkurang + tercatat
            prosesPemberianObat(sc, siswa, keluhan, waktu, kunjunganDAO, obatDAO, pemakaianObatDAO, pelayanan);

        } else {
            System.out.println("Pilihan tindak lanjut tidak valid!");
        }
    }

    /**
     * Proses pemberian obat:
     * - simpan kunjungan OBAT
     * - catat pemakaian obat
     * - kurangi stok (matematika)
     * - setelah itu tanya: istirahat atau dipulangkan
     */
    private static void prosesPemberianObat(
            Scanner sc,
            Siswa siswa,
            String keluhan,
            LocalDateTime waktu,
            KunjunganDAO kunjunganDAO,
            ObatDAO obatDAO,
            PemakaianObatDAO pemakaianObatDAO,
            PelayananUKS pelayanan
    ) {
        List<Obat> obatList = obatDAO.getAllObat();
        if (obatList.isEmpty()) {
            System.out.println("Data obat kosong. Tambahkan obat dulu di menu obat.");
            return;
        }

        System.out.println("\n--- PILIH OBAT ---");
        for (Obat o : obatList) System.out.println(o);

        System.out.print("Masukkan ID obat: ");
        int idObat;
        try { idObat = Integer.parseInt(sc.nextLine()); }
        catch (NumberFormatException e) { System.out.println("ID obat harus angka!"); return; }

        Obat obat = obatDAO.getObatById(idObat);
        if (obat == null) {
            System.out.println("Obat tidak ditemukan.");
            return;
        }

        System.out.print("Jumlah obat yang diberikan: ");
        int jumlah;
        try { jumlah = Integer.parseInt(sc.nextLine()); }
        catch (NumberFormatException e) { System.out.println("Jumlah harus angka!"); return; }

        try {
            // Validasi stok (custom exception)
            cekStok(obat.getStok(), jumlah);

            // Perhitungan matematika (poin d)
            int stokBaru = obat.getStok() - jumlah;

            // Simpan kunjungan OBAT dan ambil ID kunjungan
            Kunjungan k = new Kunjungan(siswa.getId(), waktu, keluhan, "OBAT", "Diberi obat: " + obat.getNama());
            int kunjunganId = kunjunganDAO.insertKunjunganReturnId(k);

            if (kunjunganId != -1) {
                // Catat pemakaian obat
                pemakaianObatDAO.insertPemakaianObat(kunjunganId, obat.getId(), jumlah);

                // Update stok obat
                obatDAO.updateStokObat(obat.getId(), stokBaru);

                System.out.println("Obat diberikan: " + obat.getNama() + " (" + jumlah + " " + obat.getSatuan() + ")");
                System.out.println("Stok lama: " + obat.getStok() + " -> Stok baru: " + stokBaru);
            }

            // Tindak lanjut setelah diberi obat
            System.out.println("\nSetelah diberi obat:");
            System.out.println("1. Istirahat di UKS");
            System.out.println("2. Dipulangkan (buat surat izin)");
            System.out.print("Pilih: ");

            int lanjut;
            try {
                lanjut = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
                return;
            }

            if (lanjut == 1) {
                System.out.println("Siswa diminta istirahat di UKS setelah diberi obat.");
            } else if (lanjut == 2) {
                System.out.println("Siswa dipulangkan setelah diberi obat.");
                cetakSuratPulang(pelayanan, siswa, keluhan);
            } else {
                System.out.println("Pilihan tindak lanjut tidak valid.");
            }

        } catch (StokTidakCukupException e) {
            System.out.println("Gagal memberi obat: " + e.getMessage());
        }
    }

    /**
     * Cetak surat izin sakit saat siswa dipulangkan (interface + inheritance)
     */
    private static void cetakSuratPulang(PelayananUKS pelayanan, Siswa siswa, String keluhan) {
        LocalDate today = LocalDate.now();
        String nomor = pelayanan.generateNomorSurat(siswa.getId(), today);

        // Inheritance (poin c)
        SuratIzinSakit surat = new SuratIzinSakit(
                nomor,
                today,
                siswa.getNama(),
                siswa.getKelas(),
                keluhan
        );

        System.out.println("\nBerikut surat izin sakit:");
        System.out.println(surat.cetakSurat());
        System.out.println("Catatan: Surat dibuat 2 rangkap (pegangan kelas & satpam).");
    }

    /**
     * Cek stok obat, jika stok kurang maka lempar exception
     */
    private static void cekStok(int stok, int jumlah) throws StokTidakCukupException {
        if (jumlah <= 0) {
            throw new StokTidakCukupException("Jumlah obat harus lebih dari 0.");
        }
        if (stok < jumlah) {
            throw new StokTidakCukupException("Stok tidak cukup. Stok tersedia: " + stok);
        }
    }

    /**
     * Menampilkan riwayat kunjungan siswa
     */
    private static void lihatRiwayat(Scanner sc, SiswaDAO siswaDAO, KunjunganDAO kunjunganDAO) {
        List<Siswa> siswaList = siswaDAO.getAllSiswa();
        if (siswaList.isEmpty()) {
            System.out.println("Data siswa kosong.");
            return;
        }

        System.out.println("\n--- PILIH SISWA UNTUK RIWAYAT ---");
        for (Siswa s : siswaList) System.out.println(s);

        System.out.print("Masukkan ID siswa: ");
        int idSiswa;
        try { idSiswa = Integer.parseInt(sc.nextLine()); }
        catch (NumberFormatException e) { System.out.println("ID harus angka!"); return; }

        Siswa siswa = siswaDAO.getSiswaById(idSiswa);
        if (siswa == null) {
            System.out.println("Siswa tidak ditemukan.");
            return;
        }

        List<Kunjungan> riwayat = kunjunganDAO.getKunjunganBySiswaId(siswa.getId());
        System.out.println("\n--- RIWAYAT KUNJUNGAN (" + siswa.getNama() + ") ---");
        if (riwayat.isEmpty()) System.out.println("Belum ada kunjungan.");
        else for (Kunjungan k : riwayat) System.out.println(k);
    }
}
