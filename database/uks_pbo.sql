-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 30 Des 2025 pada 16.50
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `uks_pbo`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `kunjungan`
--

CREATE TABLE `kunjungan` (
  `id` int(11) NOT NULL,
  `siswa_id` int(11) NOT NULL,
  `tanggal` datetime NOT NULL,
  `keluhan` varchar(255) NOT NULL,
  `tindak_lanjut` varchar(20) NOT NULL,
  `catatan` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `kunjungan`
--

INSERT INTO `kunjungan` (`id`, `siswa_id`, `tanggal`, `keluhan`, `tindak_lanjut`, `catatan`) VALUES
(1, 1, '2025-12-28 23:16:18', 'sakit kepala', 'ISTIRAHAT', 'Istirahat di UKS'),
(2, 3, '2025-12-28 23:17:43', 'demam', 'PULANG', 'Dipulangkan'),
(3, 10, '2025-12-28 23:43:31', 'demam', 'OBAT', 'Diberi obat: Paracetamol'),
(4, 15, '2025-12-28 23:51:21', 'demam', 'OBAT', 'Diberi obat: Paracetamol'),
(5, 7, '2025-12-30 21:23:31', 'sakit perut', 'ISTIRAHAT', 'Istirahat di UKS'),
(6, 14, '2025-12-30 21:27:56', 'Demam', 'PULANG', 'Dipulangkan'),
(7, 11, '2025-12-30 21:30:57', 'alergi kambuh', 'OBAT', 'Diberi obat: Paracetamol'),
(8, 10, '2025-12-30 21:32:54', 'Diare', 'OBAT', 'Diberi obat: Oralit');

-- --------------------------------------------------------

--
-- Struktur dari tabel `obat`
--

CREATE TABLE `obat` (
  `id` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `stok` int(11) NOT NULL,
  `satuan` varchar(20) NOT NULL,
  `expired_date` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `obat`
--

INSERT INTO `obat` (`id`, `nama`, `stok`, `satuan`, `expired_date`) VALUES
(1, 'Paracetamol', 97, 'tablet', '2026-12-31'),
(2, 'OBH Sirup', 5, 'botol', '2026-06-30'),
(3, 'Antangin', 20, 'sachet', '2026-08-31'),
(5, 'Oralit', 14, 'sachet', '2026-05-31'),
(6, 'Antihistamin', 99, 'tablet', '2027-12-30');

-- --------------------------------------------------------

--
-- Struktur dari tabel `pemakaian_obat`
--

CREATE TABLE `pemakaian_obat` (
  `id` int(11) NOT NULL,
  `kunjungan_id` int(11) NOT NULL,
  `obat_id` int(11) NOT NULL,
  `jumlah` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pemakaian_obat`
--

INSERT INTO `pemakaian_obat` (`id`, `kunjungan_id`, `obat_id`, `jumlah`) VALUES
(1, 3, 1, 1),
(2, 4, 1, 1),
(3, 7, 1, 1),
(4, 8, 5, 1);

-- --------------------------------------------------------

--
-- Struktur dari tabel `siswa`
--

CREATE TABLE `siswa` (
  `id` int(11) NOT NULL,
  `nis` varchar(20) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `kelas` varchar(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `siswa`
--

INSERT INTO `siswa` (`id`, `nis`, `nama`, `kelas`) VALUES
(1, '24016', 'Naila Muthia', '12 IPA 1 '),
(3, '24017', 'Mutiara ayudya', '11 IPA 2'),
(4, '24018', 'Athaya Nasywa', '10 IPA 1'),
(5, '24001', 'Abdul wakeel', '12 IPA 1'),
(7, '24003', 'Siti Aisyah', '11 IPS 1'),
(8, '24004', 'Muhammad Rizki', '10 IPS 2'),
(9, '24005', 'Putri Ananda', '11 IPA 1'),
(10, '24006', 'Rafi Pratama', '11 IPA 2'),
(11, '24007', 'Alya Nur Safitri', '11 IPS 1'),
(12, '24008', 'Fajar Ramadhan', '11 IPS 2'),
(14, '24010', 'Iqbal Maulana', '12 IPA 2'),
(15, '24011', 'Sarah Azzahra', '12 IPS 1'),
(16, '24012', 'Andi Saputra', '12 IPS 2'),
(17, '24013', 'Mutiara Salsabila', '12 IPA 3'),
(18, '24014', 'Bagas Aditya', '11 IPA 3'),
(19, '24015', 'Dinda Putri Maharani', '10 IPA 3'),
(20, '24019', 'Adhitya Naufal', '10 IPA 1'),
(21, '24020', 'Puput Syukrina', '10 IPS 2');

-- --------------------------------------------------------

--
-- Struktur dari tabel `surat_izin`
--

CREATE TABLE `surat_izin` (
  `id` int(11) NOT NULL,
  `nomor_surat` varchar(50) NOT NULL,
  `tanggal` date NOT NULL,
  `siswa_id` int(11) NOT NULL,
  `alasan` varchar(255) NOT NULL,
  `tujuan` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `kunjungan`
--
ALTER TABLE `kunjungan`
  ADD PRIMARY KEY (`id`),
  ADD KEY `siswa_id` (`siswa_id`);

--
-- Indeks untuk tabel `obat`
--
ALTER TABLE `obat`
  ADD PRIMARY KEY (`id`);

--
-- Indeks untuk tabel `pemakaian_obat`
--
ALTER TABLE `pemakaian_obat`
  ADD PRIMARY KEY (`id`),
  ADD KEY `kunjungan_id` (`kunjungan_id`),
  ADD KEY `obat_id` (`obat_id`);

--
-- Indeks untuk tabel `siswa`
--
ALTER TABLE `siswa`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `nis` (`nis`);

--
-- Indeks untuk tabel `surat_izin`
--
ALTER TABLE `surat_izin`
  ADD PRIMARY KEY (`id`),
  ADD KEY `siswa_id` (`siswa_id`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `kunjungan`
--
ALTER TABLE `kunjungan`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT untuk tabel `obat`
--
ALTER TABLE `obat`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT untuk tabel `pemakaian_obat`
--
ALTER TABLE `pemakaian_obat`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT untuk tabel `siswa`
--
ALTER TABLE `siswa`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT untuk tabel `surat_izin`
--
ALTER TABLE `surat_izin`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `kunjungan`
--
ALTER TABLE `kunjungan`
  ADD CONSTRAINT `kunjungan_ibfk_1` FOREIGN KEY (`siswa_id`) REFERENCES `siswa` (`id`);

--
-- Ketidakleluasaan untuk tabel `pemakaian_obat`
--
ALTER TABLE `pemakaian_obat`
  ADD CONSTRAINT `pemakaian_obat_ibfk_1` FOREIGN KEY (`kunjungan_id`) REFERENCES `kunjungan` (`id`),
  ADD CONSTRAINT `pemakaian_obat_ibfk_2` FOREIGN KEY (`obat_id`) REFERENCES `obat` (`id`);

--
-- Ketidakleluasaan untuk tabel `surat_izin`
--
ALTER TABLE `surat_izin`
  ADD CONSTRAINT `surat_izin_ibfk_1` FOREIGN KEY (`siswa_id`) REFERENCES `siswa` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
