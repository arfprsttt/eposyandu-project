-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 20, 2025 at 05:20 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `eposyandu-ta`
--

-- --------------------------------------------------------

--
-- Table structure for table `admins`
--

CREATE TABLE `admins` (
  `admins_id` bigint(20) UNSIGNED NOT NULL,
  `nama` varchar(30) NOT NULL,
  `email` varchar(30) NOT NULL,
  `password` varchar(255) NOT NULL,
  `remember_token` varchar(100) DEFAULT NULL,
  `nomor_telepon` varchar(15) NOT NULL,
  `alamat` varchar(50) NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `admins`
--

INSERT INTO `admins` (`admins_id`, `nama`, `email`, `password`, `remember_token`, `nomor_telepon`, `alamat`, `created_at`, `updated_at`) VALUES
(1, 'admin', 'admin@gmail.com', '$2y$12$IN4SZgl5acIFj5gjYmzXOOwgYkI2OhBtFCHLHk1DMnHTNTNyjVOJ6', NULL, '0821387676798', 'Banjareja RT 04', '2024-10-29 02:13:25', '2025-01-17 04:08:21');

-- --------------------------------------------------------

--
-- Table structure for table `anaks`
--

CREATE TABLE `anaks` (
  `anaks_id` bigint(20) UNSIGNED NOT NULL,
  `nama_anak` varchar(30) NOT NULL,
  `tempat_lahir` varchar(30) NOT NULL,
  `tanggal_lahir` date NOT NULL,
  `jenis_kelamin` enum('Laki-laki','Perempuan') NOT NULL,
  `users_id` bigint(20) UNSIGNED NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `anaks`
--

INSERT INTO `anaks` (`anaks_id`, `nama_anak`, `tempat_lahir`, `tanggal_lahir`, `jenis_kelamin`, `users_id`, `created_at`, `updated_at`) VALUES
(1, 'Areynda Sabrina Yumna', 'Cilacap', '2019-09-29', 'Perempuan', 10, '2024-10-29 03:11:48', '2024-10-29 03:11:48'),
(2, 'Hana Kartika Putri', 'Cilacap', '2020-02-08', 'Perempuan', 1, '2024-10-29 10:20:08', '2024-10-29 10:20:08'),
(3, 'Bagas Syahputra', 'Cilacap', '2019-09-23', 'Laki-laki', 1, '2024-10-29 10:21:44', '2024-10-29 10:21:44'),
(4, 'Jihan Maharani', 'Cilacap', '2020-03-17', 'Perempuan', 4, '2024-10-29 10:22:27', '2024-10-29 10:22:27'),
(5, 'Aditya Nugraha', 'Cilacap', '2019-08-14', 'Laki-laki', 2, '2024-10-29 10:22:27', '2024-10-29 10:22:27'),
(6, 'Dewi Aulia', 'Cilacap', '2020-10-13', 'Perempuan', 7, '2024-10-29 10:22:27', '2024-10-29 10:22:27'),
(7, 'Maharani Dewi', 'Cilacap', '2018-01-03', 'Perempuan', 6, '2024-10-29 10:30:26', '2024-10-29 10:30:26'),
(8, 'Rahayu Puspa Dewi', 'Cilacap', '2020-06-27', 'Perempuan', 6, '2024-10-29 10:31:39', '2024-10-29 10:31:39'),
(9, 'Osaze Sankara Aswangga', 'Cilacap', '2018-06-18', 'Laki-laki', 11, '2024-10-29 16:42:26', '2024-10-29 16:42:26'),
(10, 'Nisa Amalia', 'Cilacap', '2020-04-12', 'Perempuan', 3, '2024-10-29 16:43:24', '2024-10-29 16:43:24'),
(11, 'Rahmawati Sari', 'Cilacap', '2020-10-12', 'Perempuan', 5, '2024-10-29 16:44:28', '2024-10-29 16:44:28'),
(12, 'Puspita Anggraeni', 'Cilacap', '2021-07-11', 'Perempuan', 12, '2024-10-29 16:46:34', '2024-10-29 16:46:34'),
(13, 'Rizky Nugroho', 'Cilacap', '2021-11-22', 'Laki-laki', 8, '2024-10-29 16:48:17', '2024-10-29 16:48:17'),
(14, 'Pramudya Wicaksono', 'Cilacap', '2020-07-19', 'Laki-laki', 9, '2024-10-29 16:49:06', '2024-10-29 16:49:06'),
(15, 'Dewi Salsabila', 'Cilacap', '2022-12-23', 'Perempuan', 9, '2024-10-29 16:49:48', '2024-10-29 16:49:48'),
(16, 'Indri Febri Saputri', 'Cilacap', '2023-06-08', 'Perempuan', 11, '2024-10-29 18:30:42', '2024-10-29 18:30:42'),
(17, 'Dimas Fadli Saputra', 'Cilacap', '2019-11-13', 'Laki-laki', 13, '2024-11-13 03:21:12', '2024-11-13 03:21:12'),
(18, 'Rahmat Agus Prasetya', 'Cilacap', '2023-08-12', 'Laki-laki', 14, '2024-11-13 03:38:06', '2024-11-13 03:38:06'),
(19, 'Fikri Pratama', 'Cilacap', '2019-09-18', 'Laki-laki', 15, '2024-11-13 03:39:39', '2024-11-13 03:39:39');

-- --------------------------------------------------------

--
-- Table structure for table `artikels`
--

CREATE TABLE `artikels` (
  `artikels_id` bigint(20) UNSIGNED NOT NULL,
  `judul_artikel` varchar(100) NOT NULL,
  `penulis` varchar(30) NOT NULL,
  `tanggal_artikel` date NOT NULL,
  `deskripsi` text NOT NULL,
  `image_url` varchar(255) DEFAULT NULL,
  `kategoris_id` bigint(20) UNSIGNED NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `artikels`
--

INSERT INTO `artikels` (`artikels_id`, `judul_artikel`, `penulis`, `tanggal_artikel`, `deskripsi`, `image_url`, `kategoris_id`, `created_at`, `updated_at`) VALUES
(1, 'Bersama Tingkatkan Cakupan Imunisasi, Menjaga Anak Tetap Sehat', 'Kementerian Kesehatan RI', '2015-04-26', '<p>Dari 194 negara anggota WHO, 65 di antaranya memiliki cakupan imunisasi Difteri, Pertusis dan Tetanus (DPT) di bawah target global 90%. Untuk menghapus kantong-kantong wilayah dimana banyak anak-anak tidak terlindungi dari penyakit yang sebenarnya dapat dicegah melalui imunisasi, Badan Kesehatan Dunia (WHO) mengajak negara-negara untuk bekerja lebih intensif bersama mencapai target cakupan imunisasi, dengan mengusung tema <i>Close the Immunization Gap, Vaccination for All</i> sebagai tema Pekan Imunisasi Dunia, tanggal 24-30 April 2015.</p><p>Diperkirakan di seluruh dunia, pada tahun 2013, 1 dari 5 anak atau sekitar 21,8 juta anak tidak mendapakan imunisasi yang bisa menyelamatkan nyawa mereka. Di Indonesia, Imunisasi Dasar Lengkap (IDL) mencapai 86,8%,dan perlu ditingkatkan hingga mencapai target 93% di tahun 2019. <i>Universal Child Immunization</i> (UCI) desa yang kini mencapai 82,9% perlu ditingkatkan hingga mencapai 92%&nbsp;di tahun 2019.</p><p>“Di tingkat nasional, kita mengharapkan target Imunisasi Dasar Lengkap 91% &nbsp;dan UCI Desa 84% pada akhir tahun 2015 ini,” demikian disampaikan Direktur Jenderal Pengendalian Penyakit dan Penyehatan Lingkungan Kementerian Kesehatan, dr HM Subuh, MPPM. Tema global PID 2015 adalah <i>Close the Immunization Gap, Vaccination for All</i>, sementara tema nasionalnya adalah “Bersama wujudkan imunisasi yang tinggi dan merata”.</p><p>Di berbagai negara di dunia, kurangnya persediaan vaksin, akses terhadap layanan kesehatan, kurangnya pengetahuan masyarakat serta kecilnya dukungan &nbsp;politis dan financial menjadi penyebab kesenjangan cakupan imunisasi. Kondisi geografis Indonesia juga merupakan tantangan bagi program imunisasi, selain kurangnya pengetahuan masyarakat dan kurangnya informasi tentang imunisasi, Pemerintah juga telah menggiatkan program promosi kesehatan dalam rangka penyebarluasan informasi tentang pentingnya imunisasi.</p><p>Kementerian Kesehatan telah melakukan upaya untuk menjamin akses pelayanan imunisasi di daerah sulit dan sulit dijangkau dengan bekerja sama dengan lintas sektor lainnya, menjamin ketersediaan vaksin, pelatihan bagi petugas kesehatan serta upaya-upaya untuk meningkatkan pengetahuan masyarakat melalui berbagai media dan iklan layanan masyarakat.</p><p>Selain itu, pemerintah juga telah bekerja sama dengan berbagai organisasi masyarakat untuk terus menerus melakukan edukasi kepada masyarakat serta memperluas akses dan cakupan terhadap imunisasi. Di sisi lain, pemerintah memastikan keterjaminan persediaan vaksin dengan dukungan PT BioFarma, produsen vaksin nasional yang produknya telah digunakan di 131 negara termasuk negara-negara berpenduduk mayoritas muslim.</p><p>&nbsp;</p><p>Tenaga kesehatan tentu saja memegang peranan teramat penting mengingat mereka berada di garda terdepan, memberikan informasi yang benar dengan cara yang tepat kepada para orang &nbsp;tua atau wali anak yang tergolong dalam usia imunisasi dasar lengkap (0-12 bulan), kemudian mengajak dan mengingatkan orang tua untuk membawa anak-anak mereka ke Puskesmas, &nbsp;Posyandu dan fasilitas kesehatan lain untuk mendapatkan imunisasi.</p><p>Para orang tua selayaknya menjadikan imunisasi satu dari berbagai hak anak yang &nbsp;harus diberikan kepada anak. Dengan imunisasi, anak terhindar dari kesakitan, kecacatan bahkan kematian yang dapat disebabkan oleh penyakit-penyakit yang sebenarnya dapat dicegah oleh imunisasi seperti Hepatitis B, TBC, Polio, Difteria, Pertusis, Tetanus, Campak, Pneumonia &nbsp;dan Meningitis yang disebabkan Hemofilus tipe b.</p><p>Pemerintah daerah perlu mengupayakan peningkatan cakupan imunisasi, sebagai bagian dari tanggungjawab melindungi anak-anak di wilayahnya. Anak yang terkena penyakit yang dapat dicegah imunisasi, dapat menyebarkan penyakit ini ke banyak anak lain. Perlu diketahui, penyakit-penyakit yang disebutkan di atas dapat menyebar dengan cepat, bahkan melewati batas negara. Dengan imunisasi, kita melindungi anak-anak kita dan anak-anak di seluruh dunia.</p><p>Bergandeng tangan dengan melakukan percepatan upaya, penguatan program imunisasi rutin, mendukung upaya pengembangan vaksin yang lebih baik. Bersama, kita mewujudkan cakupan imunisasi yang tinggi dan merata.</p><p>Puncak PID di Indonesia dilaksanakan di Lapangan Monas Jakarta, Minggu (26/4). Serangkaian kegiatan diantaranya adalah gerak jalan keluarga sehat yang diikuti 5.000 peserta; Sarasehan “Pentingnya Imunisasi” bersama Kak Seto, Ust. Budi Prayitno, dr. Sujatmiko, Dirjen Pengendalian Penyakit dan Penyehatan Lingkungan, dan Dirjen Bina Gizi dan Kesehatan Ibu dan Anak Kemenkes.</p><p>Pada kesempatan tersebut Menkes Prof. Dr. Nila Moeloek, Sp.M(K) meluncurkan Buku KIA revisi 2015 yang mengalami beberapa perubahan dari sebelumnya diantaranya Memperpanjang masa penggunaan, dari yang sebelumnya digunakan sejak ibu hamil sampai anak usia lima tahun menjadi sampai anak usia enam tahun terintegrasi dengan Program Anak Usia Dini (PAUD); Menginformasikan lebih banyak tentang hak pelayanan kesehatan yang diperoleh ibu hamil, bersalin,nifas, bayi baru lahir dan anak usia 29 hari – 6 tahun terkait dengan kesehatan ibu dan anak, imunisasi dan gizi termasuk penentuan status gizi dan Stimulasi Deteksi Intervensi Dini Tumbuh Kembang serta penambahan jenis pelayanan imunisasi seperti imunisasi Hib dan IPV. Digunakan sebagai salah satu persyaratan pada Program Keluarga Harapan dan Jaminan Kesehatan Nasional.</p><p>Berita ini disiarkan oleh Pusat Komunikasi Publik Sekretariat Jenderal Kementerian Kesehatan RI. Untuk informasi lebih lanjut dapat menghubungi Halo Kemkes melalui nomor hotline 500-567; SMS 081281562620, faksimili: (021) 52921669, dan alamat email <a href=\"mailto:kontak@kemkes.go.id\">kontak@kemkes.go.id</a>.</p>', '1730258141.jpg', 3, '2024-10-29 20:15:41', '2024-10-29 20:15:41'),
(2, 'Kasus Stunting pada Anak di Indonesia Masih Tinggi, Dokter Ingatkan Pentingnya Deteksi Dini', 'Kompas.com', '2022-02-24', '<p>KOMPAS.com -&nbsp;Stunting masih menjadi permasalahan kesehatan yang dihadapi anak-anak Indonesia. Pasalnya, prevalensi atau angka kejadian stunting di Indonesia menurut hasil Studi Status Gizi Indonesia (SSGI) tahun 2021 masih berada di kisaran 24,4 persen. Angka ini tentunya melebihi ketentuan yang direkomendasikan Organisasi Kesehatan Dunia (WHO) yaitu di bawah 20 persen. Artinya, upaya pencegahan stunting tidak hanya dilakukan oleh pemerintah saja, tetapi para orangtua juga perlu untuk mengetahui risiko stunting pada anak.<br><br>Stunting merupakan satu kondisi di mana pertumbuhan dan perkembangan anak terganggu, yang disebabkan karena kurangnya gizi maupun infeksi kronis pada 1.000 hari pertama kehidupan. Dokter Spesialis Anak Konsultan Endokrinologi Anak, Prof dr Madarina Julia, MPH., Ph.D, Sp.A (K), menjelaskan bahwa stunting erat kaitannya dengan asupan nutrisi yang buruk, infeksi berulang, dan stimulasi psikososial yang tidak memadai.</p><p><br>\"Kita harus memantau pertumbuhan anak, apakah anak kita tumbuh dengan baik dilihat dari tinggi badannya, apakah anak terlalu kurus atau terlalu gemuk. Apakah dia berkembang sesuai dengan usianya,\" kata Madarina. Lebih lanjut, dia berkata kecurigaan stunting pada anak dapat dilihat dari kondisi tubuhnya. Misalnya, apabila anak kurus, pendek, dan terjadi gangguan perkembangan kemungkinan besar dia mengalami stunting. Sebaliknya, jika anak pendek, tidak kurus, dan tanpa gangguan perkembangan maka dia tidak mengalami stunting. Sebaliknya, jika anak pendek, tidak kurus, dan tanpa gangguan perkembangan maka dia tidak mengalami stunting.</p><p>Prof Madarina juga menekankan pentingnya mengukur perkembangan anak, untuk deteksi dini stunting. “Pemeriksaan yang kita perlukan adalah menentukan apakah dia (anak) pendek karena stunting atau karena yang lain. Lihat dari buku KIA (Kesehatan Ibu dan Anak) definisi pendeknya pada -2 SD atau sangat pendek bila di bawah -3 SD,\" imbuhnya. Pada kesempatan yang sama, Kepala Badan Kependudukan dan Keluarga Berencana Nasional (BKKBN) Dr (H.C) dr Hasto Wardoyo, Sp.OG (K), menyampaikan bahwa memastikan perkembangan anak, merupakan penentu untuk mendiagnoisis stunting pada anak. Baca juga: Kenali Tanda Awal Stunting pada Anak \"Ketika kita tidak berpegang pada diagnosis yang benar, perawatan (stunting) justru akan salah. BKKBN menggalakkan pengukuran jangan hanya dari sisi pertumbuhan saja, tetapi perkembangannya jangan dilupakan,\" papar Hasto.</p><p>Saat ini masyakat dapat menggunakan aplikasi online&nbsp;Kartu Kembang Anak (KKA), yang dikembangkan BKKBN untuk memantau perkembangan serta pertumbuhan anak, sekaligus menjadi perangkat stimulasi perkembangan setiap bulan. Nantinya, para orangtua juga bisa dengan mudah mengawasi siklus tumbuh kembang anak yang berkaitan dengan stunting melalui&nbsp;Kartu Kembang Anak online tersebut.<br><br>Artikel ini telah tayang di <a href=\"https://www.kompas.com/\">Kompas.com</a> dengan judul \"Kasus Stunting pada Anak di Indonesia Masih Tinggi, Dokter Ingatkan Pentingnya Deteksi Dini\", Klik untuk baca: <a href=\"https://www.kompas.com/sains/read/2022/02/24/173000023/kasus-stunting-pada-anak-di-indonesia-masih-tinggi-dokter-ingatkan?page=2\">https://www.kompas.com/sains/read/2022/02/24/173000023/kasus-stunting-pada-anak-di-indonesia-masih-tinggi-dokter-ingatkan?page=2</a>.<br><br>Kompascom+ baca berita tanpa iklan: <a href=\"https://kmp.im/plus6\">https://kmp.im/plus6</a><br>Download aplikasi: <a href=\"https://kmp.im/app6\">https://kmp.im/app6</a></p>', '1730258633.jpg', 1, '2024-10-29 20:23:53', '2024-10-29 20:23:53'),
(3, 'Untuk Semua Anak: Melindungi Masa Depan Anak-anak Indonesia Melalui Imunisasi', 'Bunga Manggiasih', '2022-07-27', '<p>Wira Rizki Ramadhan mengerutkan wajah dan menutup matanya saat lengan kirinya mendapat imunisasi campak-rubela. Gadis berusia 10 tahun ini adalah satu dari 89 pelajar di Sekolah Dasar (SD) Inpres Inti Lebo, Kabupaten Parigi Moutong, Sulawesi Tengah, yang diimunisasi pada Juni 2022.</p><p>“Saya pikir akan sakit, tapi ternyata rasanya enggak sakit kok,” kata Wira setelah disuntik. “Imunisasi penting supaya kita bisa menjadi lebih sehat dan terlindungi.”</p><p>Wira merupakan salah satu dari sekitar 36 juta anak-anak sasaran Bulan Imunisasi Anak Nasional (BIAN), sebuah inisiatif Pemerintah Indonesia. Didukung oleh WHO, UNICEF, dan mitra pembangunan lain, BIAN bertujuan mengejar keterlambatan imunisasi rutin lengkap pada anak-anak akibat pandemi COVID-19. Program ini menyasar semua anak, sehingga masa depan mereka aman dari penyakit yang dapat dicegah dengan imunisasi. Dengan demikian, mereka akan dapat bertumbuh-kembang dengan optimal sesuai usianya.</p><p>Pada 2019, Indonesia berhasil mencapai cakupan imunisasi lengkap sebesar 93,7%, tetapi pada tahun 2020 dan 2021, angka ini menurun menjadi 84,2%. Ada berbagai faktor yang menyebabkan penurunan ini, seperti gangguan rantai pasokan, pembatasan kegiatan, dan beban kerja tenaga kesehatan yang tinggi, sehingga beberapa layanan vaksinasi dihentikan saat pandemi memuncak.</p><p>Saat imunisasi rutin tidak diberikan dengan lengkap, anak-anak menjadi rentan. Mereka lebih berisiko mengalami penyakit-penyakit yang dapat dicegah dengan imunisasi seperti polio, difteri, batuk rejan, tetanus, hepatitis B, haemophilus influenza tipe B, campak, dan rubela.</p><p><strong>Meyakinkan orang tua</strong></p><p>Sebuah survei Kementerian Kesehatan (Kemenkes) dan UNICEF pada 2020 menemukan sekitar setengah orang tua dan pengasuh yang disurvei enggan membawa anak-anak mereka ke fasilitas pelayanan kesehatan karena khawatir akan infeksi COVID-19 atau kurang dipatuhinya protokol kesehatan. Keengganan ini juga banyak ditemui pada para orang tua di Sulawesi Tengah.</p><p>“Saya sudah mencoba menjelaskan, tetapi orang tua biasanya mengatakan anak-anak mereka sudah lengkap imunisasi rutinnya. Ada orang tua mengatakan, kalau ini vaksin COVID-19, jangan suntikkan ke anak saya,” kata Martinus, Penanggung Jawab Imunisasi di Puskesmas Parigi.</p><p>Untuk memastikan penerimaan imunisasi yang lebih baik, BIAN menekankan bahwa anak-anak diberi imunisasi rutin, bukan vaksin COVID-19. Kemenkes juga menggandeng Kementerian Pendidikan, Kebudayaan, Riset, dan Teknologi; organisasi masyarakat sipil, dan mitra pembangunan untuk mempromosikan dan menerapkan program ini.</p><p>“Setelah kami menerima jadwal imunisasi dari Puskesmas, kami mengumpulkan anak-anak saat apel pagi untuk memberikan pemahaman tentang manfaat dan tujuan BIAN. Sesudah itu, anak-anak menyampaikannya kepada orang tua,” kata Dewi Sri Wahyuni, Kepala Sekolah SD Inpres Inti Lebo.</p><p>“Tidak semua orang tua memahaminya. Yang tidak paham ada yang kami kunjungi. Yang tidak sempat dikunjungi, kami undang ke sekolah untuk diberi pemahaman agar membolehkan anaknya diimunisasi,” jelas Dewi soal cara-cara sekolah meyakinkan orang tua murid.</p><p>Martinus menambahkan, “Kepada orang tua yang menolak imunisasi, saya menyampaikan bahwa ini bukan vaksin COVID-19, tapi imunisasi rutin yang biasa dilakukan setiap tahun. Kami mengadakan BIAN karena selama pandemi, Bulan Imunisasi Anak Sekolah (BIAS) tidak efektif karena anak-anak harus belajar dari rumah, sehingga kita membutuhkan program BIAN sebagai gantinya. Setelah itu, orang tua akan cenderung mengizinkan anak-anak mereka divaksinasi.”</p><p>Faradilla, seorang ibu dari tiga anak di Kota Palu, ibu kota provinsi Sulawesi Tengah, adalah salah satu orang tua yang mengizinkan anak-anak tercintanya mengikuti BIAN. “Saya ingin anak-anak saya sehat dan aman dari penyakit-penyakit seperti campak dan rubela. Karena itulah saya mengizinkan mereka divaksinasi,” katanya.</p><p>Putranya Moh. Fathir Ramadhan, yang berusia 9 tahun, dan Moh. Fahrul Hidayat, 11 tahun, mendapatkan imunisasi di sekolah dasar mereka, SDN 1 Baiya. Sedangkan putra bungsunya Moh. Farouq Syabil, 7 tahun, diimunisasi di taman kanak-kanak.</p><p><strong>Dukungan kepala daerah</strong></p><p>Para kepala daerah juga berkontribusi dalam upaya pelaksanaan BIAN.</p><p>Saat tim gabungan Kemenkes-WHO mengunjungi Sulawesi Tengah untuk memantau implementasi BIAN pada Juni 2022, Wakil Wali Kota Palu, dr. Reny A. Lamadjido, turut mengunjungi salah satu lokasi BIAN dan mempromosikan kegiatan ini pada murid-murid SD.</p><p>Setelah menjelaskan betapa bermanfaatnya perlindungan imunisasi pada saat BIAN, Wakil Wali Kota Palu pun bertanya kepada murid-murid SDN 1 Baiya, “Apakah anak-anak mau dilindungi?”</p><p>“Mau!” sahut para murid dengan lantang.</p><p>Tepat satu hari setelah kunjungan pemantauan BIAN tersebut, Wakil Wali Kota memulai rapat koordinasi BIAN yang dihadiri semua kepala sekolah SD dan TK, pimpinan Puskesmas, perwakilan Dinas Pendidikan, dan para kepala desa. Rapat ini bertujuan mempercepat implementasi BIAN di kota Palu.</p><p>Pada penghujung rapat, para peserta sepakat cakupan harian BIAN harus dilaporkan langsung ke Wakil Wali Kota, semua kepala desa akan berpartisipasi dalam mobilisasi dan sosialisasi BIAN, serta Puskesmas dan sekolah bakal berkoordinasi dengan lebih erat untuk menjalankan BIAN. Selain itu, pemerintah kota akan memetakan sekolah-sekolah dan daerah-daerah dengan cakupan rendah dan perkembangan lambat untuk ditindaklanjuti oleh Wakil Wali Kota.</p><p>Di tingkat provinsi, sejumlah gubernur telah menerbitkan kebijakan-kebijakan yang mendukung BIAN. Gubernur Sulawesi Tengah H. Rusdy Mastura adalah salah satunya. Surat Edaran Gubernur tertanggal 23 Mei 2022 menginstruksikan pemerintah kota dan kabupaten di provinsi tersebut untuk mempromosikan program ini, memobilisasi pihak lintas sektor, mendanai kegiatan-kegiatan BIAN, dan melaporkan perkembangannya.</p><p>Saat ini, BIAN berada dalam tahap pertamanya, dengan imunisasi diberikan di 27 provinsi di pulau Sumatra, Kalimantan, Sulawesi, Nusa Tenggara, Maluku, dan Papua. Tahap kedua untuk tujuh provinsi lain di Jawa dan Bali akan dimulai pada Agustus 2022.</p>', '1730258831.jpg', 3, '2024-10-29 20:27:11', '2024-10-29 20:27:11'),
(4, 'Kenali 6 Fakta tentang Pneumonia pada Anak', 'UNICEF Indonesia', '2020-01-31', '<p>Pneumonia merupakan infeksi saluran pernapasan akut yang bisa menjangkiti salah satu atau kedua paru-paru. Tidak ada penyebab tunggal pneumonia, pneumonia bisa disebabkan oleh bakteri, virus, atau jamur yang ada di udara. Anak-anak yang terkena pneumonia akan sulit dan terasa sakit untuk bernapas karena paru-parunya berisi nanah dan cairan. Gejala lain&nbsp;dari pneumonia termasuk demam, batuk, dan wheezing (mengi).</p><p>Berikut beberapa fakta tentang pneumonia pada anak yang perlu Anda ketahui.</p><h4><strong>1. Pneumonia adalah penyebab kematian anak terbesar dibandingkan penyakit menular lainnya</strong></h4><p>Di seluruh dunia, 800.000 balita meninggal karena pneumonia setiap tahunnya. Di Indonesia, lebih dari 19.000 balita meninggal karena pneumonia di 2018, atau lebih dari 2 anak setiap jam.</p><p>&nbsp;</p><h4><strong>2. Pneumonia dapat menular</strong></h4><p>Pneumonia dapat menular dan bisa menyebar dengan beberapa cara. Pneumonia bisa menular melalui udara (dari batuk atau bersin), melalui darah, khususnya selama atau setelah kelahiran, atau melalui permukaan yang terkontaminasi.</p><p>&nbsp;</p><h4><strong>3.</strong> <strong>Sekitar 50% kematian anak akibat pneumonia berkaitan dengan polusi udara</strong></h4><p>Sistem imun yang sehat biasanya melindungi tubuh dari penyebab infeksi, tetapi ada banyak faktor yang bisa melemahkan perlindungan tubuh. Pada anak-anak, polusi udara merupakan salah satu faktornya.</p><p>Polusi udara di luar ruangan mengancam anak-anak, terutama dengan meningkatnya tingkat urbanisasi di negara-negara dengan angka pneumonia yang tinggi. Akan tetapi, polusi udara di dalam ruangan – yang diakibatkan oleh udara kotor dari bahan bakar untuk memasak dan menghangatkan – menimbulkan risiko global yang lebih tinggi. Polusi udara di dalam ruangan berkontribusi terhadap kematian anak dari pneumonia yang berkaitan dengan polusi udara sebanyak 62%.</p><p>&nbsp;</p><h4><strong>4.</strong> <strong>Studi menunjukkan bahwa mencuci tangan dengan sabun dapat mengurangi risiko pneumonia hingga 50%</strong></h4><p>Pneumonia juga dapat dicegah dengan meningkatkan tindakan-tindakan perlindungan, seperti memastikan asupan gizi anak terpenuhi, mengurangi faktor risiko dari polusi udara (yang membuat paru-paru lebih rentan infeksi), dan menerapkan praktik hidup bersih.</p><p>Studi menunjukkan bahwa mencuci tangan dengan sabun dapat mengurangi risiko pneumonia dengan mengurangi paparan terhadap bakteri. Di Indonesia, 64% populasi memiliki fasilitas pencucian tangan dasar di 2017.</p><p>&nbsp;</p><h4><strong>5. Menyusui dapat mencegah pneumonia pada anak</strong></h4><p>Menyusui eksklusif untuk enam bulan pertama kehidupan adalah cara yang efektif untuk melindungi anak-anak dari pneumonia dan penyakit menular lainnya. ASI membuat sistem kekebalan bayi lebih kuat.</p><p>&nbsp;</p><h4><strong>6. Vaksin dapat mencegah kematian anak akibat pneumonia</strong></h4><p>Hampir seluruh kematian akibat pneumonia dapat dicegah. Cara paling efektif untuk melindungi anak-anak dari pneumonia adalah dengan imunisasi, khususnya imunisasi Hib, pneumococcus, campak dan pertussis.</p><p>Di Indonesia, cakupan vaksin DTP3 dan Hib3 pada anak usia 1 tahun di 2018 adalah 79%. Indonesia sudah menetapkan target untuk meningkatkan PCV pada tahun 2024 untuk menjangkau 5 juta&nbsp;bayi yang lahir tiap tahunnya.&nbsp;</p>', '1730259970.png', 2, '2024-10-29 20:30:32', '2024-10-29 20:46:10'),
(5, 'Waspada 8 Penyakit Menular Pada Balita', 'Redaksi DokterSehat', '2022-06-21', '<p><strong>DokterSehat.Com</strong> – Punya balita yang sakit pasti hati orang tua sangat tidak tenang, rasa gundah, sedih dan galau menjadi satu, bahkan banyak kasus jika balita kita sakit maka orang tua terutama ibu pasti juga merasakan sakit hati karena hati seorang ibu sangat peka dengan anaknya.</p><p>Ketahanan tubuh yang masih rentan dan kondisi lingkungan bermain yang beragam dapat menjadi penyebab si anak terserang penyakit menular, sakit memang tidak bisa dihindari oleh siapapun. Ada beberapa jenis penyakit hanya menyerang sekali saja, setelah si anak menderita sakit dan sembuh, maka ia akan kebal terhadap penyaakit tadi, misalnya sindrom pipi merah. Setiap kali si anak sakit, sistem kekebalan tubuhnya akan bertambah kuat, sehingga anda tak perlu khawatir. Namun, sangat baik jika anda membaca saran yang tepat untuk membantu anak anda menghadapi saat-saat buruk, ketika ia tertular penyakit. Semoga tulisan ini dapat membantu Anda mengenali gejala umum penyakit-penyakit yang biasa dihadapi anak-anak dan membantunya sembuh juga, pastinya. Roseola infatum Roseola&nbsp;Infantum adalah suatu penyakit virus menular pada bayi atau anak-anak yang sangat muda, yang menyebabkan ruam dan demam tinggi. Roseola biasanya menyerang anak yang berumur 6 bulan–3 tahun. Penyebab Penyebabnya adalah virus herpes tipe 6 dan 7, virus disebarkan melalui percikan ludah penderita. Masa inkubasi (masa dari mulai terinfeksi sampai timbulnya gejala) adalah sekitar 5-15 hari. Biasanya penyakit ini berlangsung selama 1 minggu. Gejala Demam timbul secara tiba-tiba, mencapai 39,4-40,6° Celsius dan berlangsung selama 3-5 hari, meskipun demam tinggi, tetapi anak tetap sadar dan aktif. Pada saat suhu tubuh mulai tinggi, 5-10% penderita mengalami kejang demam (kejang akibat demam tinggi). Bisa terjadi pembengkakan kelenjar getah bening di belakang kepala, leher sebelah samping dan di belakang telinga. Limpa juga agak membesar. Pada hari keempat, demam biasanya mulai turun. Sekitar 30% anak memiliki ruam (kemerahan di kulit), yang mendatar maupun menonjol, terutama di dada dan perut dan kadang menyebar ke wajah, lengan dan tungkai. Ruam ini tidak menimbulkan rasa gatal dan berlangsung selama beberapa jam sampai 2 hari. Perawatan Usahakan anak banyak istirahat, turunkan demam dengan parasetamol khusus bayi (cek usia yang dianjurkan di kemasan). Komplikasi Bila suhu tubuh anak sangat tinggi, ia bisa mengalami kejang demam (serangan dapat terjadi bila infeksi virus disertai demam tinggi). Sindrom Pipi Merah (Parvovirus B19) Parvovirus B19 adalah virus yang umumnya, dan hanya menimpa manusia. Sekitar separuh orang dewasa pasti pernah terkena mungkin selama masa kanak-kanak atau remajanya. Gejala Dimulai dengan demam dan gangguan pernapasan. Ruam, seperti bekas tamparan, muncul di kedua pipinya. Setelah lewat dua sampai empat hari, barisan ruam menyebar ke tubuh, lengan dan kakinya. Selama beberapa hari sebelum ruam muncul, penyakit ini mudah menular. Si anaknya biasanya tidak terlalu sakit dan sakitnya akan membaik dalam 7-10 hari. Perawatan Berikan parasetamol khusus bayi (cek usia yang dianjurkan pada kemasan) untuk menurunkan demam, atau obati rasa gatalnya, setelah anak sembuh dari infeksi Parvovirus, biasanya dia memiliki kekebalan dan selanjutnya terlindung dari infeksi ini di kemudian hari. Komplikasi Penyakit ini bisa bermasalah bila kronis, karena dapat memicu anemia akut. Hindari kontak anak yang terinfeksi parvovirus dengan wanita hamil karena dapat menyebabkan keguguran. Pencegahan Tidak ada vaksin atau obat yang bisa mencegah infeksi Parvovirus B19. Sering mencuci tangan telah dianjurkan sebagai cara praktis dan baik guna mengurangi tersebarnya Parvovirus. Menjauhkan orang-orang yang terkena dari tempat kerja, penjagaan anak, sekolah atau pusat lain tidak cenderung mencegah tersebarnya Parvovirus B19, sebab penderitanya pun bisa menulari sebelum gelegatanya timbul. Wanita hamil tak perlu harus disuruh menjauhi tempat kerja yang terkena rebakan Fifth Disease berhubung dengan hal tersebut di atas. Apakah dalam hal ini harus menjauhi dulu tempat kerjanya adalah keputusan wanita itu sendiri setelah mempertimbangkanya dengan keluarga, dokter dan majikannya. Impetigo Impetigo adalah infeksi kulit yang sering terjadi pada anak-anak, sering disebut pioderma. Impetigo umumnya mengenai anak usia 2-5 tahun. Penyebabnya adalah bakteri Staphylococcus aureus atau juga Streptococcus hemolitikus. Impetigo terdiri dari dua jenis, yaitu: Impetigo krustosa atau kontagiosa (istilah awamnya, cacar madu) merupakan kelainan yang terjadi di sekitar lubang hidung dan mulut. Ciri-cirinya, yaitu kemerahan kulit dan lepuh yang cepat memecah sehingga meninggalkan keropeng tebal warna kuning serupa madu. Bila keropeng dilepaskan, terlihat luka lecet di bawahnya. Impetigo bulosa atau vesiko bulosa (cacar monyet atau cacar api) yang sering terjadi di ketiak, dada, dan punggung. Ciri-cirinya yaitu kemerahan di kulit dan gelembung-gelembung (seperti kulit yang tersundut rokok hingga dikenal dengan cacar api), berisi nanah yang mudah pecah. Cacar api sangat mudah menular dan berpindah dari satu bagian kulit ke bagian lain. Jika terjadi pada bayi baru lahir, infeksi dapat menyebar ke seluruh tubuh melalui aliran darah. Kelainan ini dapat disertai demam dan menimbulkan infeksi serius. Gejala Anda akan menemukan bintil-bintil lepuh kecil di sekitar hidung dan mulut atau telinga anak Anda, yang akan pecah dan mengeras membentuk keropeng kuning kecokelatan. Penyakit ini bisa menular bila lepuh masih mengeluarkan cairan dan berkerak, sampai dua hari setelah pengobatan dimulai. Perawatan Antibiotik oral atau krim antibiotik yang diresepkan dokter. Komplikasi Efek samping jarang terjadi, tapi karena penyakit ini menular, keadaan ini perlu ditangani segera. Cacar air Merupakan penyakit yang sering dijumpai pada anak-anak. Cacar air atau chicken pox disebabkan virus Varisela zoster. Virus ini menyerang kulit dengan membentuk luka (lesi) yang berisi cairan. Infeksi virus ini biasanya mengenai balita berusia 9 bulan keatas. Gejala Cacar air dimulai dengan kondisi tubuh yang tidak nyaman, muncul ruam dan terkadang suhu tubuh sedikit meningkat (di atas 37° Celcius). Setelah satu atau dua hari, muncul bintik-bintik warnanya merah dan menjadi lepuhan berisi air. Biasanya mulai muncul di tubuh, kemudian menyebar dan mengering menjadi kerak, yang nantinya mengering dan mengelupas. Anak mulai terinfeksi sejak satu atau dua hari sebelum ruam muncul, sampai semua bintik mengering dan mengelupas. Perawatan Biasanya anda tak perlu membawa anak ke dokter, kecuali anda tidak yakin apakah anak anda terserang cacar air atau bukan, atau anak Anda sangat tidak nyaman dan rewel. Berikan ia sebanyak-banyaknya cairan dan parasetamol khusus bayi (cek usia yang dianjurkan pada kemasan), untuk menurunkan suhu tubuhnya. Mandi dengan air suam-suam kuku dengan sedikit bikarbonat soda dapat membantu meredakan gatal. Atau, usapkan bintik-bintik dengan lotion calamine; bila ia terbangun di malam hari karena gatal, antihistamin juga dapat meredakan gejala (keduanya dapat diperoleh di apotik). Kenakan ia pakaian longgar yang terbuat dari bahan katun dan untuk sementara lepaskan popoknya untuk meredakan rasa gatal. Upayakan jangan sampai balita terinfeksi penyakit lain, sehingga terjadi komplikasi. Misalnya, jangan biarkan balita bermain di luar bersama teman-temannya dan hindarkan dia dari apa pun yang dapat membuat bintil-bintilnya pecah. Jika bintil pecah, kemungkinan terjadinya infeksi bakteri jadi lebih besar. Kalau sudah begini, balita harus diberi antibiotik bahkan kadang perlu di rawat di rumah sakit. Komplikasi Dalam kasus yang jarang terjadi, cacar air dapat memicu penyakit ensefalitis (radang otak). Bila anak Anda menderita cacar air, pastikan ia tidak berada dekat ibu hamil di paruh pertama kehamilannya, dan tidak pernah menderita cacar air sebelumnya. Wanita hamil yang terserang cacar air dapat berisiko keguguran atau melahirkan bayi cacat. Wanita yang belum memiliki kekebalan tubuh dan akan segera melahirkan juga berisiko, karena bisa saja bayinya lahir dengan cacar air. Pencegahan Cegah dengan vaksinasi. Untuk mencegah kemungkinan terkena atau tertular cacar air dapat diberikan vaksinasi. Kalaupun terkena setelah vaksinasi, biasanya tidak sampai parah. Vaksinasi biasanya diberkan pada usia satu tahun ke atas. Karena pada usia ini bayi sudah tidak lagi memiliki kekebalan tubuh dari ibunya. Daya lindung vaksin ini bisa mancapai 97% dan dapat diulang saat balita berumur 5 tahun. Batuk rejan Penyakit yang disebut juga dengan batuk 100 hari ini merupakan salah satu penyakit infeksi pernapasan yang sangat menular. Penyakit ini lebih sering menyerang anak-anak, terutama di bawah umur 2 tahun. Batuk rejan juga dapat terjadi pada orang dewasa, tetapi tidak berbahaya. Menjadi lebih berbahaya jika terjadi pada anak-anak, balita, dan orang lanjut usia. Penyakit ini disebabkan oleh bakteri Bordetella pertussis dan terkadang oleh Bordetella parapertussis. Penularannya melalui batuk atau bersin penderita yang terinfeksi. Gejala Gejala awal batuk rejan mirip flu, dan setelah dua minggu ia baru mulai batuk. Bisa juga ia tersedak atau muntah dan terkadang napasnya berbunyi ketika menarik napas atau setelah batuk. Butuh waktu berminggu-minggu hingga serangan batuk mereda. Infeksi bakteri ini menyumbat lubang udara dengan lendir dan bisa berlangsung sekitar empat minggu sejak batuk mulai. Bila anak Anda terserang batuk terus-menerus dan dalam waktu lama, kunjungi dokter, untuk mendapat diagnosa dan mencegahnya menulari orang lain. Perawatan Berikan anak makanan yang mudah ditelan dan berikan banyak minum. Bantu ia mengeluarkan dahak dengan membaringkannya di atas pangkuan Anda lalu tepuk-tepuk punggungnya. Dokter juga akan meresepkan antibiotik. Berikan makanan bergizi yang mudah dicerna sedikit demi sedikit. Hindari makanan yang banyak mengandung gula pasir, pemanis buatan, dan gorengan. Komplikasi Dalam kasus yang parah, anak mungkin harus dirawat di rumah sakit untuk mendapatkan terapi oksigen dan pengobatan rehidrasi. Terkadang serangan batuk yang parah dapat menyebabkan radang di paru-paru dan membuat anak rentan terkena infeksi paru-paru. Infeksi sekunder, walaupun jarang, dapat memicu pneumonia dan bronkhitis. Hindari kontak dengan bayi lain yang berisiko terkena komplikasi. Rubela (campak jerman) Merupakan sejenis campak namun berbeda virus penyebabnya, hanya menyerang sekali seumur hidup. Meski virus penyebabnya berbeda, namun rubella dan campak (rubeola) mempunyai beberapa persamaan. Rubella dan campak merupakan infeksi yang menyebabkan kemerahan pada kulit pada penderitanya. Rubella merupakan penyakit yang serius yang berpotensi menjadi suatu penyakit yang fatal yang dapat menyebabkan kecacatan dan kematian. Gejala Rubela diawali dengan flu diikuti ruam berbintik-bintik, yang muncul dalam satu atau dua hari awalnya di wajah, kemudian sisanya di tubuh. Kelenjar di belakang leher akan membengkak. Virus rubela mulai menyerang sebelum ruam muncul, sampai setidaknya empat hari setelah ruam hilang. Belakangan ini, penyakit ini jarang ditemui karena anak biasanya sudah mendapatkan suntikan campak, gondongan, rubela, pada usia sekitar 12–15 bulan. Perawatan Berikan anak minuman dingin, kenakan ia pakaian tipis dan berikan parasetamol khusus bayi (cek usia yang dianjurkan di kemasan) untuk menurunkan suhu tubuhnya. Komplikasi Meskipun termasuk infeksi ringan pada anak, jauhkan anak dari wanita hamil di atas empat bulan atau wanita yang sedang berusaha hamil. Bila anak Anda berada dekat-dekat wanita hamil sebelum Anda mengetahui penyakitnya, beri tahu dia agar bisa secepat mungkin berkonsultasi ke dokter. Hal ini perlu untuk mengetahui apakah ia telah mempunyai sistem kekebalan, karena infeksi ini dapat menyebabkan bayinya lahir cacat. Pencegahan Bagi anak-anak balita, pada usia 15 bulan atau 12 bulan (jika ia tidak mendapatkan imunisasi campak), diberikan vaksinasi mumps-measles-rubella (MMR), untuk mencegah risiko tinggi yang membahayakan bagi kesehatan. Gondongan (mumps) Gondongan adalah penyakit infeksi virus akut yang mengenai kelenjar ludah (khususnya parotis). Penderita dapat menularkan penyakitnya sejak ±7 hari sebelum timbulnya gejala penyakit sampai ±9 hari sesudahnya. Penularan dapat terjadi melalui: percikan ludah (droplet infection), alat-alat makan dan minum yang dipakai bersama. Penyakit ini banyak menyerang anak usia sekolah dasar (antara 5-9 tahun). Penyebabnya adalah virus mumps dari family Paramyxoviridae. Gejala Gejala gondongan jelas, yaitu kelenjar yang membengkak dan lembek di bawah kedua telinga dan di bawah dagu. Anak Anda juga menderita demam, sakit kepala, mulut kering, sulit mengunyah dan menelan. Penyakit yang disebabkan oleh virus ini biasanya tidak berbahaya; infeksi dimulai sejak beberapa hari sebelum kelenjar membengkak sampai mengempes kembali. Akhir-akhir ini gondongan jarang terjadi lagi, karena biasanya anak sudah mendapatkan suntikan MMR pada usia sekitar 12 – 15 bulan. Perawatan Kompres anak dengan air suam-suam kuku untuk mengurangi demam atau berikan parasetamol khusus bayi (cek usia yang dianjurkan pada kemasan) dan atau ibuprofen khusus bayi (bila usianya sudah di atas enam bulan cek usia yang dianjurkan pada kemasan). Berikan banyak minum tapi bukan jus buah, karena jus buah dapat memproduksi saliva, yang dapat menyebabkan rasa sakit. Tak perlu ke dokter kecuali anak Anda mengeluh sakit perut, merasa nyeri, atau ruam bertambah banyak. Komplikasi Walaupun jarang terjadi, gondongan dapat memicu penyakit meningitis atau ensefalitis (radang otak). Selain itu gondongan juga berisiko (walaupun kecil) mengganggu fungsi testis pada anak laki-laki. Pencegahan Hindari kontak dengan penderita. Tingkatkan daya tahan tubuh. Imunisasi (biasanya dalam bentuk imunisasi MMR). Campak (rubeola, campak 9 hari, measles) Merupakan penyakir menular pada balita yang hadir sepanjang tahun tanpa musim. Walau tertular hanya sekali, lakukan antisipasi agar anak tak sampai mengalami komplikasi. Penyakit campak atau yang lebih sering disebut tampek mudah sekali menular. Virusnya bisa hidup dan menyebar lewat udara. Penyakit campak, yang dalam istilah asing disebut measles, disebabkan oleh virus campak atau morbili atau measles virus (MV) dari family Paramyxovirus. Penyakit campak hanya menyerang sekali seumur hidup, bila waktu kecil anak sudah pernah terkena campak maka setelah itu biasanya dia tidak akan terkena lagi. Gejala Gejala campak diawali dengan flu berat, batuk keras, dan mata berair. Bercak putih di mulut (bintik Koplik) merupakan tanda awalnya. Anak Anda merasa tidak nyaman, demam tinggi, dan sulit melihat cahaya terang. Ruam akan muncul pada hari ketiga atau keempat, biasanya di belakang telinga, dan kemudian menyebar ke bagian tubuh lainnya. Bintik-bintik akan memerah dan semakin banyak, tapi tidak gatal. Penyakit ini biasanya berlangsung sekitar seminggu. Campak sangat menular dan berpotensi menjadi penyakit virus serius, tapi biasanya jarang terjadi karena pada umumnya anak sudah mendapat suntikan MMR pada usia 12–15 bulan. Penyakit ini sangat menular sejak beberapa hari sebelum muncul ruam sampai lima hari setelah ruam lenyap. Perawatan Kunjungi dokter. Tak perlu membawa anak ke dokter karena kemungkinan dapat menularkan anak lain. Berikan banyak minum (air hangat dapat meredakan batuk) dan berikan parasetamol khusus bayi (cek usia yang dianjurkan pada kemasan) untuk menurunkan suhu tubuh. Vaselin akan melindungi kulit di sekitar bibir. Basuh kerak pada pinggir mata, dan gelapkan kamar bila cahaya mengganggunya. Karena penyakit ini berasal dari virus, dapat diobati dengan antibiotik, tapi dokter Anda mungkin memberinya untuk infeksi sekunder. Komplikasi Infeksi telinga dan paru-paru, muntah dan diare dapat terjadi dua hari setelah ruam muncul. Penyakit ini juga berisiko kecil menyebabkan pneumonia atau ensefasilitis, gangguan pada paru-paru atau telinga. Pencegahan Lakukan imunisasi campak pada anak. Memang tidak dijamin 100%, tapi kalaupun sampai terjangkit virus campak, maka kondisinya tidak terlalu parah. Imunisasi bisa dilakukan dua kali. Pertama di usia 9 bulan, usia ini dipilih karena antibodi bayi yang berasal dari ibunya lewat plasenta sudah semakin menurun sehingga butuh antibodi tambahan lewat imunisasi. Agar kekebalan tubuh anak semakin baik maka pemberian vaksinasi campak diulang di usia 15 bulan dengan imunisasi MMR (Measles, Mumps and Rubella).<br><br>Baca lebih lanjut di DokterSehat: Waspada 8 Penyakit Menular Pada Balita | <a href=\"https://doktersehat.com/ibu-dan-anak/kesehatan-anak/waspada-8-penyakit-menular-pada-balita/\">https://doktersehat.com/ibu-dan-anak/kesehatan-anak/waspada-8-penyakit-menular-pada-balita/</a><br>&nbsp;</p>', '1730259824.jpg', 2, '2024-10-29 20:43:44', '2024-10-29 20:43:44'),
(6, 'Pengasuhan Berkualitas untuk Anak Lebih Sehat', 'UNICEF', '2021-11-11', '<p>Pada suatu pagi di bulan Juni, Ulfia Rahmi, ibu dari tiga orang anak, menggendong putra bungsunya, Tanvir, sambil berjalan di area posyandu Desa Paya Seunara di Sabang—kota paling barat di Indonesia.</p><p>Di sana, tim kader kesehatan menimbang berat badan Tanvir, kemudian mengukur tinggi badannya. Hasilnya, Tanvir dinyatakan sehat dan pertumbuhannya sesuai dengan usianya. Setelah kesehatan Tanvir selesai diperiksa, giliran Ulfia yang bertanya mengenai kondisi gizi putranya.​​​</p><p>“Saya dulu tidak memberikan ASI ekslusif ke kakak Tanvir,” kata Ulfia, menceritakan pengasuhan yang ia terapkan kepada anak keduanya—kini berusia delapan tahun. “Dulu, karena kami tidak tahu,kakak-kakak Tanvir dikasih makan pisang waktu mereka masih bayi.”</p><p>Tanvir, sementara itu, menerima ASI eksklusif sejak lahir. Ia pun baru saja diperkenalkan ke makanan padat, berupa buah-buahan lunak dan sayur, setelah berusia tujuh bulan. Di samping itu, ASI masih menjadi sumber gizi utama baginya.</p><p>Perubahan signifikan dalam cara pemberian makan tersebut tidak terjadi secara otomatis bagi Ulfia dan suaminya, Mulyadi, yang bekerja sebagai pengemudi truk. Tak lama setelah Tanvir lahir, perangkat desa dan para tetangga mendorong pasangan ini untuk mendaftar sebagai peserta program GEUNASEH—skema bantuan untuk anak yang dikelola oleh Pemerintah Kota Sabang dan yang pertama kali diselenggarakan di Indonesia.</p><p>GEUNASEH, berasal dari bahasa Aceh yang berarti ‘kasih’, diluncurkan pada tahun 2019. Program ini menyediakan bantuan tunai langsung sebesar Rp150.000 per bulan kepada setiap penerima program—keluarga dengan anak berusia di bawah enam tahun. Uang itu dapat digunakan untuk membeli makanan, membiayai transportasi ke fasilitas kesehatan, ataupun kebutuhan penting lain bagi anak.</p><p>Program yang didukung oleh UNICEF ini mencakup sekitar 5.000 anak di seluruh Sabang. Tujuanya adalah membantu mengatasi kemiskinan dan angka kejadian sakit pada kelompok anak, khususnya anak dalam keadaan paling rentan akibat kesulitan mendapatkan makanan dan mengalami malnutrisi. Sejak GEUNASEH berjalan, Kota Sabang mencatat penurunan bertahap dalam angka prevalensi <i>stunting</i>, yakni dari 13,5 persen pada tahun 2019 menjadi 10,3 persen pada tahun 2020.&nbsp;Agar <a href=\"https://www.supportunicefindonesia.org/donate/health?donate_type=1&amp;utm_source=HIS4F-id&amp;utm_medium=referral&amp;utm_campaign=cp&amp;utm_term=2686&amp;utm_content=indirect1\"><strong>perkembangan ini terus berlanjut, apakah Anda ingin berkontribusi bersama UNICEF?</strong></a></p><p>Namun, bukan hanya bantuan tunai yang diberikan oleh GEUNASEH. Untuk mempertahankan kepesertaan, penerima manfaat diharuskan teratur mengunjungi posyandu setiap bulan untuk menerima penyuluhan tentang pemberian makan dan pengasuhan serta pemantauan tumbuh-kembang anak. Bagi Ulfia, pengalaman ini mengajarkannya banyak hal, seperti pemberian ASI secara eksklusif dan cara menjaga kebersihan dengan baik. Dengan demikian, GEUNASEH pun terintegrasi dengan berbagai layanan lain yang telah menghasilkan peningkatan mutu kesehatan, nutrisi, sanitasi, dan pengasuhan anak.</p><p>GEUNASEH juga berdampak terhadap angka kunjungan posyandu, yang naik signifikan dari antara 40 dan 60 persen ke 92 persen setelah program diresmikan pada 2019. Sayangnya, angka ini sempat merosot pada tahun 2020 akibat pandemi COVID-19, yaitu setelah pemerintah kota membatasi jumlah pengunjung fasilitas kesehatan dan mewajibkan tenaga dan kader kesehatan agar melakukan kunjungan ke rumah demi menekan angka penularan COVID-19. Kini, angka kunjungan telah kembali ke kisaran 80 persen—tetap lebih tinggi dibandingkan masa sebelum program tersedia.&nbsp;Anda dapat berpartisipasi dalam perubahan positif ini dengan <a href=\"https://www.supportunicefindonesia.org/donate/health?donate_type=1&amp;utm_source=HIS4F-id&amp;utm_medium=referral&amp;utm_campaign=cp&amp;utm_term=2686&amp;utm_content=direct1\"><strong>berdonasi di sini.</strong></a></p><p>Menurut Nurbaiti, seorang kader kesehatan, sebanyak 76 anak yang dijadwalkan berkunjung ke posyandu telah hadir untuk dipantau tumbuh kembangnya—termasuk Tanvir. Dengan kehadiran GEUNASEH, angka kunjungan posyandu naik pesat ke rata-rata 95 persen. Hal ini nyaris belum pernah terjadi sebelumnya.</p><p>Berbagai layanan ini dimanfaatkan dengan baik oleh Ulfia. Setelah beberapa kali berkunjung ke posyandu,&nbsp; kader posyandu menyarankannya mengikuti kelas pengasuhan anak selama sepekan yang didukung oleh UNICEF. Di akhir kelas, Ulfia membawa pulang 13 modul untuk dipelajari bersama suaminya di rumah. Modul-modul itu awalnya disusun oleh Badan Kependudukan dan Keluarga Berencana Nasional (BKKBN), kemudian diadaptasi untuk Provinsi Aceh dengan bantuan UNICEF. Topik modul mencakup, antara lain, tanggung jawab pengasuhan dan perawatan anak oleh ibu dan ayah—konsep yang asing di lingkungan Ulfia, yang meyakini peran ayah sebagai pencari nafkah dan ibu sebagai pengasuh anak. Setelah menerima pelatihan, Ulfia memperhatikan sikap suaminya mulai berubah, termasuk dalam hal-hal sederhana. Misalnya, ia kini mulai bersedia memandikan anak.</p><p>Selain meningkatkan kualitas pengasuhan dan angka kunjungan posyandu, GEUNASEH meningkatkan angka pendataan kelahiran dari 92 persen pada tahun 2019 ke 98 persen pada 2020. Hal ini dicapai GEUNASEH dengan mewajibkan orang tua menyerahkan akta kelahiran saat mendaftar sebagai peserta program.</p><p>“Salah satu faktor utama di balik keberhasilan GEUNASEH Sabang adalah perencanaannya yang terintegrasi mulai dari kota hingga desa, difasilitasi dan dikoordinasikan oleh Bappeda [Badan Perencanaan Pembangunan Daerah] Kota Sabang,” kata Andi Yoga Tama, Kepala Kantor Lapangan UNICEF di Banda Aceh.</p><p>Bappeda Sabang berharap GEUNASEH dapat menginspirasi daerah-daerah lain untuk meningkatkan kesejahteraan anak dan kini tengah menyusun rencana agar program ini dapat berjalan untuk jangka panjang.</p><p>“Kami sedang menyusun peta jalan bersama UNICEF dan Flower Aceh [LSM setempat] agar program dapat dipertahankan, siapa pun yang menjalankan,” ujar Faisal Azwar, Kepala Bappeda Sabang.</p><p>Ulfia pun berharap bantuan tunai akan berlanjut. Baginya, bantuan ini sangat membantunya dalam mengadakan makanan pendamping usai masa ASI eksklusif.</p><p>“Di dompet, uang [bantuan] saya simpan terpisah; uang ini khusus untuk Tanvir,” katanya dengan tegas.</p><p>Kedermawanan Anda dapat membantu ibu-ibu lain seperti Ulfia di seluruh Indonesia untuk mengakses layanan kesehatan dan dukungan untuk memberikan ASI eksklusif kepada anaknya. <a href=\"https://www.supportunicefindonesia.org/donate/health?donate_type=1&amp;utm_source=HIS4F-id&amp;utm_medium=referral&amp;utm_campaign=cp&amp;utm_term=2686&amp;utm_content=direct2\"><strong>Silakan berdonasi ke UNICEF.</strong></a></p>', '1733088194.jpg', 1, '2024-12-01 14:20:02', '2024-12-01 14:23:14');

-- --------------------------------------------------------

--
-- Table structure for table `jadwals`
--

CREATE TABLE `jadwals` (
  `jadwals_id` bigint(20) UNSIGNED NOT NULL,
  `judul` varchar(50) NOT NULL,
  `tanggal_pemeriksaan` date NOT NULL,
  `lokasi` text NOT NULL,
  `keterangan` text NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `jadwals`
--

INSERT INTO `jadwals` (`jadwals_id`, `judul`, `tanggal_pemeriksaan`, `lokasi`, `keterangan`, `created_at`, `updated_at`) VALUES
(1, 'Pemeriksaan Tumbuh Kembang Anak', '2019-09-13', 'Posyandu Puji Widodo II, Banjareja, Nusawungu', 'Pemeriksaan dimulai dari jam 08.00 pagi, silahkan datang tepat waktu ya bu', '2024-10-29 03:10:35', '2024-10-29 20:31:18'),
(2, 'Pemeriksaan Pertumbuhan anak', '2019-10-13', 'Posyandu Puji Widodo II, Banjareja', 'Pemeriksaan dimulai dari jam 08.00 pagi, silahkan datang tepat waktu ya', '2024-10-29 20:31:43', '2024-10-29 20:31:43');

-- --------------------------------------------------------

--
-- Table structure for table `kategoris`
--

CREATE TABLE `kategoris` (
  `kategoris_id` bigint(20) UNSIGNED NOT NULL,
  `nama` varchar(20) NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `kategoris`
--

INSERT INTO `kategoris` (`kategoris_id`, `nama`, `created_at`, `updated_at`) VALUES
(1, 'Perawatan', '2024-10-29 03:09:03', '2024-10-29 03:09:03'),
(2, 'Penyakit', '2024-10-29 03:09:12', '2024-10-29 03:09:12'),
(3, 'Kesehatan', '2024-10-29 03:09:19', '2024-10-29 03:09:19');

-- --------------------------------------------------------

--
-- Table structure for table `migrations`
--

CREATE TABLE `migrations` (
  `id` int(10) UNSIGNED NOT NULL,
  `migration` varchar(255) NOT NULL,
  `batch` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `migrations`
--

INSERT INTO `migrations` (`id`, `migration`, `batch`) VALUES
(1, '2014_10_12_000000_create_users_table', 1),
(2, '2019_12_14_000001_create_personal_access_tokens_table', 1),
(3, '2024_06_16_173943_create_admins_table', 1),
(4, '2024_06_19_142023_create_anaks_table', 1),
(5, '2024_06_20_165227_create_perkembangans_table', 1),
(6, '2024_08_28_202137_create_jadwals_table', 1),
(7, '2024_08_29_142117_create_kategoris_table', 1),
(8, '2024_08_29_142118_create_artikels_table', 1),
(9, '2024_10_17_182143_create_perkembangan_motoriks_table', 1);

-- --------------------------------------------------------

--
-- Table structure for table `perkembangans`
--

CREATE TABLE `perkembangans` (
  `perkembangans_id` bigint(20) UNSIGNED NOT NULL,
  `anaks_id` bigint(20) UNSIGNED NOT NULL,
  `usia` int(11) NOT NULL,
  `tanggal_perkembangan` date NOT NULL,
  `berat_perkembangan` decimal(5,2) NOT NULL,
  `tinggi_perkembangan` decimal(5,2) NOT NULL,
  `kepala_perkembangan` decimal(5,2) NOT NULL,
  `status_stunting` varchar(100) NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `perkembangans`
--

INSERT INTO `perkembangans` (`perkembangans_id`, `anaks_id`, `usia`, `tanggal_perkembangan`, `berat_perkembangan`, `tinggi_perkembangan`, `kepala_perkembangan`, `status_stunting`, `created_at`, `updated_at`) VALUES
(1, 1, 0, '2019-09-13', 3.00, 50.00, 33.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-10-29 19:44:50', '2024-10-29 19:44:50'),
(2, 1, 1, '2019-10-13', 4.20, 52.00, 35.40, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-10-29 19:46:02', '2024-10-29 19:46:02'),
(3, 1, 2, '2019-11-13', 5.10, 54.20, 36.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-10-29 19:46:58', '2024-10-29 19:46:58'),
(4, 1, 3, '2019-12-13', 5.90, 56.00, 38.00, 'Stunting (Silahkan Kunjungi Puskesmas Terdekat)', '2024-10-29 19:48:24', '2024-10-29 19:48:24'),
(6, 3, 0, '2019-09-13', 3.20, 50.00, 33.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-10-29 19:50:33', '2024-10-29 19:50:33'),
(7, 3, 1, '2019-10-13', 4.20, 52.00, 35.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-10-29 19:51:04', '2024-10-29 19:51:04'),
(8, 3, 2, '2019-11-13', 5.10, 54.50, 36.00, 'Stunting (Silahkan Kunjungi Puskesmas Terdekat)', '2024-10-29 19:51:36', '2024-10-29 19:51:36'),
(9, 3, 3, '2019-12-13', 5.90, 56.00, 38.40, 'Stunting (Silahkan Kunjungi Puskesmas Terdekat)', '2024-10-29 19:52:17', '2024-10-29 19:52:17'),
(10, 3, 4, '2020-01-13', 6.50, 59.00, 39.00, 'Stunting (Silahkan Kunjungi Puskesmas Terdekat)', '2024-10-29 19:53:04', '2024-10-29 19:53:04'),
(11, 9, 15, '2019-09-13', 10.00, 80.00, 45.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-10-29 20:51:17', '2024-10-29 20:51:17'),
(12, 7, 20, '2019-09-13', 11.80, 86.20, 47.00, 'Tinggi (Tinggi badan anak lebih dari yang sesuai dengan usianya)', '2024-10-29 20:52:51', '2024-10-29 20:53:28'),
(13, 7, 24, '2020-01-13', 12.90, 89.00, 47.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-06 19:46:46', '2024-11-06 19:52:54'),
(14, 9, 19, '2020-01-13', 12.00, 87.00, 46.00, 'Tinggi (Tinggi badan anak lebih dari yang sesuai dengan usianya)', '2024-11-06 19:47:43', '2024-11-06 19:47:43'),
(15, 5, 29, '2020-01-13', 15.00, 85.00, 48.00, 'Tinggi (Tinggi badan anak lebih dari yang sesuai dengan usianya)', '2024-11-06 20:12:48', '2024-11-06 20:42:15'),
(16, 1, 4, '2020-01-13', 6.60, 59.00, 40.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-06 20:22:14', '2024-11-06 20:42:37'),
(17, 17, 0, '2019-11-13', 3.50, 50.00, 34.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-12 20:26:35', '2024-11-12 20:26:35'),
(18, 17, 1, '2019-12-13', 4.30, 54.50, 36.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-12 20:27:11', '2024-11-12 20:27:11'),
(19, 17, 2, '2020-01-13', 5.10, 57.00, 37.50, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-12 20:27:45', '2024-11-12 20:27:45'),
(20, 19, 1, '2019-10-13', 4.20, 53.00, 35.70, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-12 20:44:25', '2024-11-12 20:44:25'),
(21, 19, 2, '2019-11-13', 5.00, 56.00, 37.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-12 20:44:57', '2024-11-12 20:44:57'),
(22, 19, 3, '2019-12-13', 5.70, 59.00, 40.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-12 20:45:37', '2024-11-12 20:45:37'),
(23, 19, 4, '2020-01-13', 6.40, 61.00, 42.00, 'Normal (Tinggi badan anak sesuai dengan usianya)', '2024-11-12 20:46:12', '2024-11-12 20:46:12');

-- --------------------------------------------------------

--
-- Table structure for table `perkembangan_motoriks`
--

CREATE TABLE `perkembangan_motoriks` (
  `perkembangan_motoriks_id` bigint(20) UNSIGNED NOT NULL,
  `anaks_id` bigint(20) UNSIGNED NOT NULL,
  `tanggal_catatan` date NOT NULL,
  `catatan` text NOT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- --------------------------------------------------------

--
-- Table structure for table `personal_access_tokens`
--

CREATE TABLE `personal_access_tokens` (
  `id` bigint(20) UNSIGNED NOT NULL,
  `tokenable_type` varchar(255) NOT NULL,
  `tokenable_id` bigint(20) UNSIGNED NOT NULL,
  `name` varchar(255) NOT NULL,
  `token` varchar(64) NOT NULL,
  `abilities` text DEFAULT NULL,
  `last_used_at` timestamp NULL DEFAULT NULL,
  `expires_at` timestamp NULL DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `personal_access_tokens`
--

INSERT INTO `personal_access_tokens` (`id`, `tokenable_type`, `tokenable_id`, `name`, `token`, `abilities`, `last_used_at`, `expires_at`, `created_at`, `updated_at`) VALUES
(1, 'App\\Models\\User', 10, 'Personal Access Token', '6bc58e48bc605a760f6a3ef1c9e3c8de0a5ec84f9c02b683e30fa54755c5c5c1', '[\"*\"]', '2024-10-29 03:33:42', NULL, '2024-10-29 03:10:57', '2024-10-29 03:33:42'),
(2, 'App\\Models\\User', 10, 'Personal Access Token', 'f5cd1f8f698b5aa70ba8cb116c8b7fa654e977c49c07f257581a033db01f3954', '[\"*\"]', '2024-11-01 11:15:46', NULL, '2024-11-01 10:38:03', '2024-11-01 11:15:46'),
(3, 'App\\Models\\User', 10, 'Personal Access Token', '157943bb00b897a440cb6d8e925df7c648f0728d8b27f68fb83b068a0e009e9f', '[\"*\"]', '2024-11-01 12:00:47', NULL, '2024-11-01 11:28:36', '2024-11-01 12:00:47'),
(4, 'App\\Models\\User', 2, 'Personal Access Token', 'c6e7f7fca38f7fac90c966e4bde45e4a1e8b565a74dff0630937c60611b7218a', '[\"*\"]', '2024-12-04 20:27:29', NULL, '2024-12-04 20:25:45', '2024-12-04 20:27:29');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `users_id` bigint(20) UNSIGNED NOT NULL,
  `nama_user` varchar(30) NOT NULL,
  `email` varchar(30) NOT NULL,
  `password` varchar(255) NOT NULL,
  `tanggal_lahir` date NOT NULL,
  `hp` varchar(15) NOT NULL,
  `pekerjaan` varchar(30) NOT NULL,
  `alamat` text NOT NULL,
  `remember_token` varchar(100) DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT NULL,
  `updated_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`users_id`, `nama_user`, `email`, `password`, `tanggal_lahir`, `hp`, `pekerjaan`, `alamat`, `remember_token`, `created_at`, `updated_at`) VALUES
(1, 'Dewi Kartini', 'dewi.kartini@gmail.com', '$2y$12$hiRNge7p6iz63M0nFLibVuJ7EZ2mSKzvs7AX.atDOib065LRX03Zy', '1987-10-29', '082138758767', 'Pedagang', 'Dusun Dewa RT 01/RW 06, Nusawungu, Banjareja', NULL, '2024-10-29 02:12:04', '2024-10-29 02:12:04'),
(2, 'Siti Aisyah', 'aisyah@gmail.com', '$2y$12$YwAP8ilroojVNxhqrB4OTeiNZiwTVKhTYLLv/8NO0E5SOnMwUmXD6', '1988-10-29', '081287876545', 'Ibu Rumah Tangga', 'Dusun Sijambe, RT 02/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 02:15:09', '2024-10-29 02:15:09'),
(3, 'Nur Fadilah', 'nur.fadilah21@gmail.com', '$2y$12$dSuvvsWkbXND7LOQ8gS58uJrIm5WdpAg93jJNrT42ey42hhcQuLWu', '1988-05-18', '087860248765', 'Guru', 'Dusun Dewa, RT 03/ RW 06, Nusawungu, Banjareja', NULL, '2024-10-29 02:28:43', '2024-10-29 02:28:43'),
(4, 'Ani Sulastri', 'sulastriani@gmail.com', '$2y$12$4oVWODsb98s/GgGLNJMG2unw70PRGWqCIZSpvkCq41bQTihA6PUye', '1986-02-04', '087860234423', 'Petani', 'Dusun Sijambe, RT 04/ RW 06', NULL, '2024-10-29 02:30:27', '2024-10-29 02:30:27'),
(5, 'Sari Pratiwi', 'pratiwi21@gmail.com', '$2y$12$L111t/5jxQeCzpFyUrEYNedHzFDMeRY6X17dpyEy0dnp7MImRX4ru', '1989-08-21', '081229978940', 'Penjahit', 'Dusun Sijambe, RT 04/ RW 06, Nusawungu, Banjareja', NULL, '2024-10-29 02:31:51', '2024-10-29 02:31:51'),
(6, 'Rina Handayani Suyekti', 'handayani.yekti@gmail.com', '$2y$12$sFOXPORG3/pPZaaBTbCazO55PmCvfoyHe24zaOxJ/VzLecLMMVrA.', '1992-04-21', '082138786651', 'Wiraswasta', 'Dusun Dewa, RT 03/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 02:33:41', '2024-10-29 02:33:41'),
(7, 'Lestari Ayu Wulandari', 'ayuwulan@gmail.com', '$2y$12$99c5NSSAO2N51DbMro9JL.pYm7jmkmMIL2AQojXoPG2xQemphvvcm', '1995-04-05', '088137675689', 'Ibu Rumah Tangga', 'Dusun Dewa RT 01/ Rw 06, Banjareja, Nusawungu', NULL, '2024-10-29 02:35:06', '2024-10-29 02:35:06'),
(8, 'Indah Permata', 'indahpermata@gmail.com', '$2y$12$7X7Q3FuWHWHxa8/F/DtZ2OwUYyg/vDvS0Ggzfh4RIC8nmMpvV122W', '1993-06-01', '082138789909', 'Ibu Rumah Tangga', 'Dusun Sijambe, RT 04/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 02:36:56', '2024-10-29 02:36:56'),
(9, 'Fitri Rahmawati', 'rahmawati09@gmail.com', '$2y$12$2JfzPXA8CHMloLPpCxfnMecleLNftGqoRJwGEju3igfIJeHqjt.rS', '1999-10-29', '082138786789', 'Ibu Rumah Tangga', 'Dusun Dewa, RT 03/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 02:38:36', '2024-10-29 02:38:36'),
(10, 'Lestari Setyaningsih', 'tari@gmail.com', '$2y$12$8YlqwDNTouVpMHopJ78jYehZTE5aJ6nFBBCPZG2HSHEdLr8jn4dFy', '1988-04-06', '08113287856', 'Pedagang', 'Dusun Sijambe RT 04/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 02:40:01', '2024-10-29 02:40:01'),
(11, 'Indah Anggun', 'indah.anggun@gmail.com', '$2y$12$WWfSqk3CKoKSAiKhQy6CYOznHrODaffh/W1mMm3XHzX21d3egB2jq', '1993-09-20', '082198767655', 'Ibu Rumah Tangga', 'Dusun Sijambe, RT 04/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 02:44:50', '2024-10-29 02:44:50'),
(12, 'Sri Wulandari', 'sriwulan@gmail.com', '$2y$12$t7M0YCh0ItkBUdS.woSBDuLhW3w7ioU1nxcawTPJDT2NItlBYDfoW', '1985-10-08', '08776545678', 'Pegawai Negeri', 'Dusun Dewa, RT 03/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 02:46:34', '2024-10-29 02:46:34'),
(13, 'Marinewati', 'marinewati01@gmail.com', '$2y$12$2ZeEPgTNEZqd.QnkbcKzFeuMPowD9eyeZjBbE3lp..ATEX4eX.Hl.', '1989-11-17', '081339987656', 'Ibu Rumah Tangga', 'Dusun Sijambe, RT 04/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 03:03:09', '2024-10-29 03:03:09'),
(14, 'Fatima Zahra', 'fatima.zahra@gmail.com', '$2y$12$WMWDiYiyyRhiAuU885ZLueKqR9Pwq.BhcSXRxVF7FAIcfMUxWUZ2q', '1991-09-02', '082138789989', 'Ibu Rumah Tangga', 'Dusun Dewa, RT 03/ RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 03:04:47', '2024-10-29 03:04:47'),
(15, 'Rini Permatasari', 'rini@gmail.com', '$2y$12$eF1m30z4kIMLT35J07sSfOWVn8n9R92TF5XdA596lkZPl8MFfLtBu', '1994-06-15', '08567876578', 'Ibu Rumah Tangga', 'Dusun Sijambe, RT 04/RW 06, Banjareja, Nusawungu', NULL, '2024-10-29 03:06:23', '2024-10-29 03:06:23');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admins`
--
ALTER TABLE `admins`
  ADD PRIMARY KEY (`admins_id`),
  ADD UNIQUE KEY `admins_email_unique` (`email`);

--
-- Indexes for table `anaks`
--
ALTER TABLE `anaks`
  ADD PRIMARY KEY (`anaks_id`),
  ADD KEY `anaks_users_id_foreign` (`users_id`);

--
-- Indexes for table `artikels`
--
ALTER TABLE `artikels`
  ADD PRIMARY KEY (`artikels_id`),
  ADD KEY `artikels_kategoris_id_foreign` (`kategoris_id`);

--
-- Indexes for table `jadwals`
--
ALTER TABLE `jadwals`
  ADD PRIMARY KEY (`jadwals_id`);

--
-- Indexes for table `kategoris`
--
ALTER TABLE `kategoris`
  ADD PRIMARY KEY (`kategoris_id`);

--
-- Indexes for table `migrations`
--
ALTER TABLE `migrations`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `perkembangans`
--
ALTER TABLE `perkembangans`
  ADD PRIMARY KEY (`perkembangans_id`),
  ADD KEY `perkembangans_anaks_id_foreign` (`anaks_id`);

--
-- Indexes for table `perkembangan_motoriks`
--
ALTER TABLE `perkembangan_motoriks`
  ADD PRIMARY KEY (`perkembangan_motoriks_id`),
  ADD KEY `perkembangan_motoriks_anaks_id_foreign` (`anaks_id`);

--
-- Indexes for table `personal_access_tokens`
--
ALTER TABLE `personal_access_tokens`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `personal_access_tokens_token_unique` (`token`),
  ADD KEY `personal_access_tokens_tokenable_type_tokenable_id_index` (`tokenable_type`,`tokenable_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`users_id`),
  ADD UNIQUE KEY `users_email_unique` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `admins`
--
ALTER TABLE `admins`
  MODIFY `admins_id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `anaks`
--
ALTER TABLE `anaks`
  MODIFY `anaks_id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=20;

--
-- AUTO_INCREMENT for table `artikels`
--
ALTER TABLE `artikels`
  MODIFY `artikels_id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `jadwals`
--
ALTER TABLE `jadwals`
  MODIFY `jadwals_id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `kategoris`
--
ALTER TABLE `kategoris`
  MODIFY `kategoris_id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `migrations`
--
ALTER TABLE `migrations`
  MODIFY `id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `perkembangans`
--
ALTER TABLE `perkembangans`
  MODIFY `perkembangans_id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT for table `perkembangan_motoriks`
--
ALTER TABLE `perkembangan_motoriks`
  MODIFY `perkembangan_motoriks_id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `personal_access_tokens`
--
ALTER TABLE `personal_access_tokens`
  MODIFY `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `users_id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `anaks`
--
ALTER TABLE `anaks`
  ADD CONSTRAINT `anaks_users_id_foreign` FOREIGN KEY (`users_id`) REFERENCES `users` (`users_id`) ON DELETE CASCADE;

--
-- Constraints for table `artikels`
--
ALTER TABLE `artikels`
  ADD CONSTRAINT `artikels_kategoris_id_foreign` FOREIGN KEY (`kategoris_id`) REFERENCES `kategoris` (`kategoris_id`) ON DELETE CASCADE;

--
-- Constraints for table `perkembangans`
--
ALTER TABLE `perkembangans`
  ADD CONSTRAINT `perkembangans_anaks_id_foreign` FOREIGN KEY (`anaks_id`) REFERENCES `anaks` (`anaks_id`) ON DELETE CASCADE;

--
-- Constraints for table `perkembangan_motoriks`
--
ALTER TABLE `perkembangan_motoriks`
  ADD CONSTRAINT `perkembangan_motoriks_anaks_id_foreign` FOREIGN KEY (`anaks_id`) REFERENCES `anaks` (`anaks_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
