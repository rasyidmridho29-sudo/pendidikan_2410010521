# Aplikasi Desktop Sistem Informasi Akademik

Tugas PBO 2 — Muhammad Rasyid Ridho 2410010521

Aplikasi desktop Java (NetBeans) yang terhubung ke database MySQL. Tampilan awal menampilkan informasi
kelas, mata pelajaran, dan tenaga kependidikan tanpa login. Setelah login, menu menyesuaikan hak akses:

| Pengguna | Hak akses |
|---|---|
| Admin | kelola siswa, kelas, mata pelajaran, tenaga kependidikan, jabatan, nilai, pembayaran; laporan |
| Guru | input nilai; lihat, cetak, dan ekspor laporan |
| Pimpinan (Kepala Sekolah) dan staf lain | lihat, cetak, dan ekspor laporan |
| Siswa | melihat nilai dan pembayaran milik sendiri |

Peran ditentukan dari nama jabatan di tabel `jabatan` (mengandung "admin", "guru", atau "kepala"/"pimpinan").

## Jurnal referensi

Herdiyanto, A., & Normalisa. (2019). Perancangan Sistem Informasi Akademik SMPN I Tajurhalang.
Journal of Engineering, Technology & Applied Science, 1(1), 1-18.
https://lamintang.org/journal/index.php/jetas/article/view/90/66

## Database

Nama database: **`pendidikan_2410010521`** (MySQL / MariaDB)

| Tabel | Isi |
|---|---|
| `jabatan` | daftar jabatan tenaga kependidikan |
| `kependidikan` | guru dan tenaga kependidikan (beserta akun login) |
| `kelas` | daftar kelas |
| `siswa` | data siswa (beserta akun login) |
| `mata_pelajaran` | mata pelajaran dan KKM |
| `nilai` | nilai siswa per mata pelajaran (Tugas, UTS, UAS) |
| `pembayaran` | pembayaran siswa (SPP dan lainnya) |

Catatan struktur: kolom relasi pada SQL awal bertipe UNIQUE KEY dan kolom `nilai`/`kkm` bertipe `double(2,2)`.
Agar data bisa diisi secara wajar, ubah UNIQUE KEY menjadi INDEX biasa dan tipe `nilai`/`kkm` menjadi `DECIMAL(5,2)`.

## Menjalankan

1. Import `pendidikan_2410010521.sql` lewat phpMyAdmin (XAMPP, MySQL harus menyala), lalu isi data jabatan, kelas, tenaga kependidikan, dan siswa.
2. Buka folder proyek di NetBeans. Jika library `mysql-connector-java-5.1.23-bin.jar` ditandai merah, klik kanan
   Libraries > Add JAR/Folder, lalu pilih file connector-nya.
3. Run Project (membuka `Frame/FormDashboard`). Untuk uji koneksi lewat console jalankan `pendidikan_2410010521/Mainpendidikan_2410010521.java`.
