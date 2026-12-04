/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUD;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

public class loginCrud {

    private Connection koneksi;
    private String user = "root";
    private String pass = "";
    private String Urldb = "jdbc:mysql://localhost/pendidikan_2410010521";

// =========================== KONEKSI ==============================
// ==================================================================

    public loginCrud() {
        bukaKoneksi();
    }

    public loginCrud(String Urldb, String user, String pass) {
        this.Urldb = Urldb;
        this.user = user;
        this.pass = pass;
        bukaKoneksi();
    }

    private void bukaKoneksi() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksi = DriverManager.getConnection(Urldb, user, pass);
            System.out.println("Berhasil dikoneksikan...");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.println("gagal dikoneksikan pastikan nama data base (pendidikan_2410010521)");

        }
    }

    public Connection getKoneksi() {
        return this.koneksi;
    }

    public void tutupKoneksi() {
        try {
            if (this.koneksi != null) {
                this.koneksi.close();
                System.out.println("Koneksi ditutup");
            }
        } catch (SQLException e) {
            System.err.println(e.toString());
        }
    }

// ============================ PEMBANTU ============================
// ==================================================================

    // pesan error yang lebih mudah dipahami
    private void tampilError(Exception e) {
        String pesan = e.getMessage();
        if (e instanceof SQLException) {
            int kode = ((SQLException) e).getErrorCode();
            if (kode == 1451) {
                pesan = "Data ini masih dipakai di tabel lain. Hapus dulu data yang terkait dengannya.";
            } else if (kode == 1062) {
                pesan = "Data dengan kunci yang sama sudah ada.\n"
                        + "Jika datanya memang berbeda, hapus UNIQUE KEY pada kolom relasi di tabel tersebut (jadikan INDEX biasa).\n\n" + e.getMessage();
            } else if (kode == 1264) {
                pesan = "Nilai di luar jangkauan kolom.\n"
                        + "Ubah tipe kolom nilai/kkm dari double(2,2) menjadi DECIMAL(5,2).\n\n" + e.getMessage();
            }
        }
        JOptionPane.showMessageDialog(null, pesan);
    }

// ========================= DUPLICATE KEY ==========================
// ==================================================================

    public boolean duplicateKey(String tabel, String kolom, String nilai) {
        boolean hasil = false;
        try {
            String sqlcek = "select * from " + tabel + " where " + kolom + "=?";
            PreparedStatement cek = this.koneksi.prepareStatement(sqlcek);
            cek.setString(1, nilai);
            ResultSet rs = cek.executeQuery();

            hasil = rs.next();

            rs.close();
            cek.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return hasil;
    }

    // username harus unik di tabel kependidikan dan siswa (idPemilik = data yang sedang diubah, "" jika baru)
    public boolean usernameDipakai(String username, String idPemilik) {
        boolean hasil = false;
        try {
            String sqlcek = "select (select count(*) from kependidikan where username=? and id_tekep<>?)"
                    + " + (select count(*) from siswa where username=? and id_siswa<>?)";
            PreparedStatement cek = this.koneksi.prepareStatement(sqlcek);
            cek.setString(1, username);
            cek.setString(2, idPemilik);
            cek.setString(3, username);
            cek.setString(4, idPemilik);
            ResultSet rs = cek.executeQuery();
            hasil = rs.next() && rs.getInt(1) > 0;
            rs.close();
            cek.close();
        } catch (Exception e) {
            System.err.println(e.toString());
        }
        return hasil;
    }

    // ID tabel di database tidak auto increment, jadi ID baru = ID terbesar + 1
    public int idBerikutnya(String tabel, String kolom) {
        int hasil = 1;
        try {
            String sql = "select coalesce(max(" + kolom + "), 0) + 1 from " + tabel;
            Statement st = this.koneksi.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                hasil = rs.getInt(1);
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return hasil;
    }

// ============================== LOGIN =============================
// ==================================================================

    // hasil: {role, id, nama, jabatan} atau null jika login gagal
    // role: ADMIN, GURU, PIMPINAN, STAF (tenaga kependidikan) atau SISWA
    public String[] cekLogin(String username, String password) {
        String[] hasil = null;
        try {
            String sqlcek = "select t.id_tekep, t.nama, j.jabatan from kependidikan t "
                    + "join jabatan j on t.id_jabatan=j.id_jabatan where t.username=? and t.password=?";
            PreparedStatement cek = this.koneksi.prepareStatement(sqlcek);
            cek.setString(1, username);
            cek.setString(2, password);
            ResultSet rs = cek.executeQuery();
            if (rs.next()) {
                String jabatan = rs.getString(3);
                String j = jabatan.toLowerCase();
                String role = "STAF";
                if (j.contains("admin")) {
                    role = "ADMIN";
                } else if (j.contains("guru")) {
                    role = "GURU";
                } else if (j.contains("kepala") || j.contains("pimpinan")) {
                    role = "PIMPINAN";
                }
                hasil = new String[]{role, rs.getString(1), rs.getString(2), jabatan};
            }
            rs.close();
            cek.close();

            if (hasil == null) {
                String sqlsiswa = "select id_siswa, nama_lengkap from siswa where username=? and password=?";
                PreparedStatement cekSiswa = this.koneksi.prepareStatement(sqlsiswa);
                cekSiswa.setString(1, username);
                cekSiswa.setString(2, password);
                ResultSet rsSiswa = cekSiswa.executeQuery();
                if (rsSiswa.next()) {
                    hasil = new String[]{"SISWA", rsSiswa.getString(1), rsSiswa.getString(2), "Siswa"};
                }
                rsSiswa.close();
                cekSiswa.close();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return hasil;
    }

// ============================ PILIHAN =============================
// ==================================================================
// isi combo box relasi, bentuk item: "id - nama"

    private DefaultComboBoxModel<String> pilihan(String sql) {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        try {
            PreparedStatement tampil = this.koneksi.prepareStatement(sql);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                model.addElement(hasil.getString(1) + " - " + hasil.getString(2));
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

    public DefaultComboBoxModel<String> pilihanKelas() {
        return pilihan("select id_kelas, nama_kelas from kelas order by nama_kelas");
    }

    public DefaultComboBoxModel<String> pilihanJabatan() {
        return pilihan("select id_jabatan, jabatan from jabatan order by id_jabatan");
    }

    public DefaultComboBoxModel<String> pilihanMapel() {
        return pilihan("select id_mapel, nama_mapel from mata_pelajaran order by nama_mapel");
    }

    public DefaultComboBoxModel<String> pilihanSiswa() {
        return pilihan("select id_siswa, nama_lengkap from siswa order by nama_lengkap");
    }

    public DefaultComboBoxModel<String> pilihanTekep() {
        return pilihan("select id_tekep, nama from kependidikan order by nama");
    }

    // data tenaga kependidikan untuk tampilan umum (tanpa username/password)
    public DefaultTableModel tampilInfoTekep(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Nama");
        model.addColumn("Jabatan");
        model.addColumn("Telepon");
        try {
            String sqltampil = "select t.nama, j.jabatan, t.telepon from kependidikan t join jabatan j on t.id_jabatan=j.id_jabatan order by j.id_jabatan, t.nama";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                model.addRow(new Object[]{
                    hasil.getString(1),
                    hasil.getString(2),
                    hasil.getString(3)
                });
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ============================ LAPORAN =============================
// ==================================================================

    public DefaultTableModel laporan(String jenis, int idKelas, String idSiswa) {
        String[] header;
        String sql;
        String filter = " where (? = 0 or s.id_kelas = ?) and (? = '' or s.id_siswa = ?) ";
        if (jenis.equals("Nilai Siswa")) {
            header = new String[]{"NIS", "Nama Siswa", "Kelas", "Mata Pelajaran", "Jenis", "Nilai", "KKM", "Keterangan", "Guru"};
            sql = "select s.id_siswa, s.nama_lengkap, k.nama_kelas, m.nama_mapel, n.jenis_nilai, n.nilai, m.kkm, "
                    + "case when n.nilai >= m.kkm then 'Tuntas' else 'Belum tuntas' end, t.nama "
                    + "from nilai n join siswa s on n.id_siswa=s.id_siswa join kelas k on s.id_kelas=k.id_kelas "
                    + "join mata_pelajaran m on n.id_mapel=m.id_mapel join kependidikan t on n.id_tekep=t.id_tekep"
                    + filter + "order by k.nama_kelas, s.nama_lengkap, m.nama_mapel, n.jenis_nilai";
        } else if (jenis.equals("Pembayaran")) {
            header = new String[]{"Tanggal", "NIS", "Nama Siswa", "Kelas", "Jenis Pembayaran", "Nominal", "Petugas"};
            sql = "select p.tanggal, s.id_siswa, s.nama_lengkap, k.nama_kelas, p.jenis_pembayaran, p.nominal, t.nama "
                    + "from pembayaran p join siswa s on p.id_siswa=s.id_siswa join kelas k on s.id_kelas=k.id_kelas "
                    + "join kependidikan t on p.id_tekep=t.id_tekep"
                    + filter + "order by p.tanggal desc, s.nama_lengkap";
        } else {
            header = new String[]{"NIS", "Nama Siswa", "JK", "Kelas", "Jurusan", "Status", "No HP Orang Tua"};
            sql = "select s.id_siswa, s.nama_lengkap, s.jenis_kelamin, k.nama_kelas, s.jurusan, s.status, s.no_hp_orang_tua "
                    + "from siswa s join kelas k on s.id_kelas=k.id_kelas"
                    + filter + "order by k.nama_kelas, s.nama_lengkap";
        }
        DefaultTableModel model = new DefaultTableModel();
        for (String h : header) {
            model.addColumn(h);
        }
        try {
            PreparedStatement tampil = this.koneksi.prepareStatement(sql);
            tampil.setInt(1, idKelas);
            tampil.setInt(2, idKelas);
            tampil.setString(3, idSiswa);
            tampil.setString(4, idSiswa);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                Object[] baris = new Object[header.length];
                for (int i = 0; i < header.length; i++) {
                    baris[i] = hasil.getString(i + 1);
                }
                model.addRow(baris);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ============= CREATE =============
// ==================================================================

// ---------------------------- KELAS ----------------------------

    public boolean simpanKelas(int id_kelas, String nama_kelas){
        try {
            String sqlsimpan = "insert into kelas (id_kelas,nama_kelas)" +
                    " value(?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_kelas);
            simpan.setString(2, nama_kelas);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- JABATAN ----------------------------

    public boolean simpanJabatan(int id_jabatan, String jabatan){
        try {
            String sqlsimpan = "insert into jabatan (id_jabatan,jabatan)" +
                    " value(?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_jabatan);
            simpan.setString(2, jabatan);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- MATA_PELAJARAN ----------------------------

    public boolean simpanMapel(int id_mapel, String nama_mapel, double kkm){
        try {
            String sqlsimpan = "insert into mata_pelajaran (id_mapel,nama_mapel,kkm)" +
                    " value(?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_mapel);
            simpan.setString(2, nama_mapel);
            simpan.setDouble(3, kkm);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- KEPENDIDIKAN ----------------------------

    public boolean simpanKependidikan(String id_tekep, String nama, String alamat, String telepon, String username, String password, int id_jabatan){
        try {
            String sqlsimpan = "insert into kependidikan (id_tekep,nama,alamat,telepon,username,password,id_jabatan)" +
                    " value(?,?,?,?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, id_tekep);
            simpan.setString(2, nama);
            simpan.setString(3, alamat);
            simpan.setString(4, telepon);
            simpan.setString(5, username);
            simpan.setString(6, password);
            simpan.setInt(7, id_jabatan);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- SISWA ----------------------------

    public boolean simpanSiswa(String id_siswa, String nama_lengkap, String agama, String tempat_lahir, String tanggal_lahir, String alamat, String jenis_kelamin, String nama_ayah, String pekerjaan_ayah, String no_hp_orang_tua, String status, String username, String password, int id_kelas, String jurusan){
        try {
            String sqlsimpan = "insert into siswa (id_siswa,nama_lengkap,agama,tempat_lahir,tanggal_lahir,alamat,jenis_kelamin,nama_ayah,pekerjaan_ayah,no_hp_orang_tua,status,username,password,id_kelas,jurusan)" +
                    " value(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setString(1, id_siswa);
            simpan.setString(2, nama_lengkap);
            simpan.setString(3, agama);
            simpan.setString(4, tempat_lahir);
            simpan.setString(5, tanggal_lahir);
            simpan.setString(6, alamat);
            simpan.setString(7, jenis_kelamin);
            simpan.setString(8, nama_ayah);
            simpan.setString(9, pekerjaan_ayah);
            simpan.setString(10, no_hp_orang_tua);
            simpan.setString(11, status);
            simpan.setString(12, username);
            simpan.setString(13, password);
            simpan.setInt(14, id_kelas);
            simpan.setString(15, jurusan);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- NILAI ----------------------------

    public boolean simpanNilai(int id_nilai, String jenis_nilai, double nilai, int id_mapel, String id_siswa, String id_tekep){
        try {
            String sqlsimpan = "insert into nilai (id_nilai,jenis_nilai,nilai,id_mapel,id_siswa,id_tekep)" +
                    " value(?,?,?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_nilai);
            simpan.setString(2, jenis_nilai);
            simpan.setDouble(3, nilai);
            simpan.setInt(4, id_mapel);
            simpan.setString(5, id_siswa);
            simpan.setString(6, id_tekep);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- PEMBAYARAN ----------------------------

    public boolean simpanPembayaran(int id_bayar, String jenis_pembayaran, String nominal, String tanggal, String id_siswa, String id_tekep){
        try {
            String sqlsimpan = "insert into pembayaran (id_bayar,jenis_pembayaran,nominal,tanggal,id_siswa,id_tekep)" +
                    " value(?,?,?,?,?,?)";
            PreparedStatement simpan = this.koneksi.prepareStatement(sqlsimpan);
            simpan.setInt(1, id_bayar);
            simpan.setString(2, jenis_pembayaran);
            simpan.setString(3, nominal);
            simpan.setString(4, tanggal);
            simpan.setString(5, id_siswa);
            simpan.setString(6, id_tekep);

            simpan.executeUpdate();
            simpan.close();
            return true;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ============= READ =============
// ==================================================================

// ---------------------------- KELAS ----------------------------

    public DefaultTableModel tampilKelas(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Kelas");
        model.addColumn("Jumlah Siswa");
        try {
            String sqltampil = "select k.id_kelas, k.nama_kelas, (select count(*) from siswa s where s.id_kelas=k.id_kelas) from kelas k order by k.id_kelas";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                Object[] baris = new Object[3];
                for (int i = 0; i < 3; i++) {
                    baris[i] = hasil.getString(i + 1);
                }
                model.addRow(baris);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ---------------------------- JABATAN ----------------------------

    public DefaultTableModel tampilJabatan(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Jabatan");
        try {
            String sqltampil = "select id_jabatan, jabatan from jabatan order by id_jabatan";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                Object[] baris = new Object[2];
                for (int i = 0; i < 2; i++) {
                    baris[i] = hasil.getString(i + 1);
                }
                model.addRow(baris);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ---------------------------- MATA_PELAJARAN ----------------------------

    public DefaultTableModel tampilMapel(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama Mapel");
        model.addColumn("KKM");
        try {
            String sqltampil = "select id_mapel, nama_mapel, kkm from mata_pelajaran order by id_mapel";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                Object[] baris = new Object[3];
                for (int i = 0; i < 3; i++) {
                    baris[i] = hasil.getString(i + 1);
                }
                model.addRow(baris);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ---------------------------- KEPENDIDIKAN ----------------------------

    public DefaultTableModel tampilKependidikan(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Alamat");
        model.addColumn("Telepon");
        model.addColumn("Username");
        model.addColumn("Password");
        model.addColumn("ID Jabatan");
        model.addColumn("Jabatan");
        try {
            String sqltampil = "select t.id_tekep, t.nama, t.alamat, t.telepon, t.username, t.password, t.id_jabatan, j.jabatan from kependidikan t join jabatan j on t.id_jabatan=j.id_jabatan order by t.id_tekep";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                Object[] baris = new Object[8];
                for (int i = 0; i < 8; i++) {
                    baris[i] = hasil.getString(i + 1);
                }
                model.addRow(baris);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ---------------------------- SISWA ----------------------------

    public DefaultTableModel tampilSiswa(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("NIS");
        model.addColumn("Nama Lengkap");
        model.addColumn("Agama");
        model.addColumn("Tempat Lahir");
        model.addColumn("Tanggal Lahir");
        model.addColumn("Alamat");
        model.addColumn("JK");
        model.addColumn("Nama Ayah");
        model.addColumn("Pekerjaan Ayah");
        model.addColumn("No HP Orang Tua");
        model.addColumn("Status");
        model.addColumn("Username");
        model.addColumn("Password");
        model.addColumn("ID Kelas");
        model.addColumn("Kelas");
        model.addColumn("Jurusan");
        try {
            String sqltampil = "select s.id_siswa, s.nama_lengkap, s.agama, s.tempat_lahir, s.tanggal_lahir, s.alamat, s.jenis_kelamin, s.nama_ayah, s.pekerjaan_ayah, s.no_hp_orang_tua, s.status, s.username, s.password, s.id_kelas, k.nama_kelas, s.jurusan from siswa s join kelas k on s.id_kelas=k.id_kelas order by s.id_siswa";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                Object[] baris = new Object[16];
                for (int i = 0; i < 16; i++) {
                    baris[i] = hasil.getString(i + 1);
                }
                model.addRow(baris);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ---------------------------- NILAI ----------------------------

    public DefaultTableModel tampilNilai(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Jenis");
        model.addColumn("Nilai");
        model.addColumn("ID Mapel");
        model.addColumn("Mapel");
        model.addColumn("NIS");
        model.addColumn("Siswa");
        model.addColumn("ID Tekep");
        model.addColumn("Guru");
        try {
            String sqltampil = "select n.id_nilai, n.jenis_nilai, n.nilai, n.id_mapel, m.nama_mapel, n.id_siswa, s.nama_lengkap, n.id_tekep, t.nama from nilai n join mata_pelajaran m on n.id_mapel=m.id_mapel join siswa s on n.id_siswa=s.id_siswa join kependidikan t on n.id_tekep=t.id_tekep order by n.id_nilai";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                Object[] baris = new Object[9];
                for (int i = 0; i < 9; i++) {
                    baris[i] = hasil.getString(i + 1);
                }
                model.addRow(baris);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ---------------------------- PEMBAYARAN ----------------------------

    public DefaultTableModel tampilPembayaran(){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Jenis");
        model.addColumn("Nominal");
        model.addColumn("Tanggal");
        model.addColumn("NIS");
        model.addColumn("Siswa");
        model.addColumn("ID Tekep");
        model.addColumn("Petugas");
        try {
            String sqltampil = "select p.id_bayar, p.jenis_pembayaran, p.nominal, p.tanggal, p.id_siswa, s.nama_lengkap, p.id_tekep, t.nama from pembayaran p join siswa s on p.id_siswa=s.id_siswa join kependidikan t on p.id_tekep=t.id_tekep order by p.tanggal desc, p.id_bayar desc";
            PreparedStatement tampil = this.koneksi.prepareStatement(sqltampil);
            ResultSet hasil = tampil.executeQuery();
            while (hasil.next()) {
                Object[] baris = new Object[8];
                for (int i = 0; i < 8; i++) {
                    baris[i] = hasil.getString(i + 1);
                }
                model.addRow(baris);
            }
            hasil.close();
            tampil.close();
        } catch (Exception e) {
            tampilError(e);
        }
        return model;
    }

// ============= UPDATE =============
// ==================================================================

// ---------------------------- KELAS ----------------------------

    public boolean ubahKelas(int id_kelas, String nama_kelas){
        try {
            String sqlubah = "update kelas set nama_kelas=? where id_kelas=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama_kelas);
            ubah.setInt(2, id_kelas);
            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- JABATAN ----------------------------

    public boolean ubahJabatan(int id_jabatan, String jabatan){
        try {
            String sqlubah = "update jabatan set jabatan=? where id_jabatan=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, jabatan);
            ubah.setInt(2, id_jabatan);
            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- MATA_PELAJARAN ----------------------------

    public boolean ubahMapel(int id_mapel, String nama_mapel, double kkm){
        try {
            String sqlubah = "update mata_pelajaran set nama_mapel=?, kkm=? where id_mapel=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama_mapel);
            ubah.setDouble(2, kkm);
            ubah.setInt(3, id_mapel);
            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- KEPENDIDIKAN ----------------------------

    public boolean ubahKependidikan(String id_tekep, String nama, String alamat, String telepon, String username, String password, int id_jabatan){
        try {
            String sqlubah = "update kependidikan set nama=?, alamat=?, telepon=?, username=?, password=?, id_jabatan=? where id_tekep=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama);
            ubah.setString(2, alamat);
            ubah.setString(3, telepon);
            ubah.setString(4, username);
            ubah.setString(5, password);
            ubah.setInt(6, id_jabatan);
            ubah.setString(7, id_tekep);
            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- SISWA ----------------------------

    public boolean ubahSiswa(String id_siswa, String nama_lengkap, String agama, String tempat_lahir, String tanggal_lahir, String alamat, String jenis_kelamin, String nama_ayah, String pekerjaan_ayah, String no_hp_orang_tua, String status, String username, String password, int id_kelas, String jurusan){
        try {
            String sqlubah = "update siswa set nama_lengkap=?, agama=?, tempat_lahir=?, tanggal_lahir=?, alamat=?, jenis_kelamin=?, nama_ayah=?, pekerjaan_ayah=?, no_hp_orang_tua=?, status=?, username=?, password=?, id_kelas=?, jurusan=? where id_siswa=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, nama_lengkap);
            ubah.setString(2, agama);
            ubah.setString(3, tempat_lahir);
            ubah.setString(4, tanggal_lahir);
            ubah.setString(5, alamat);
            ubah.setString(6, jenis_kelamin);
            ubah.setString(7, nama_ayah);
            ubah.setString(8, pekerjaan_ayah);
            ubah.setString(9, no_hp_orang_tua);
            ubah.setString(10, status);
            ubah.setString(11, username);
            ubah.setString(12, password);
            ubah.setInt(13, id_kelas);
            ubah.setString(14, jurusan);
            ubah.setString(15, id_siswa);
            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- NILAI ----------------------------

    public boolean ubahNilai(int id_nilai, String jenis_nilai, double nilai, int id_mapel, String id_siswa, String id_tekep){
        try {
            String sqlubah = "update nilai set jenis_nilai=?, nilai=?, id_mapel=?, id_siswa=?, id_tekep=? where id_nilai=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, jenis_nilai);
            ubah.setDouble(2, nilai);
            ubah.setInt(3, id_mapel);
            ubah.setString(4, id_siswa);
            ubah.setString(5, id_tekep);
            ubah.setInt(6, id_nilai);
            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- PEMBAYARAN ----------------------------

    public boolean ubahPembayaran(int id_bayar, String jenis_pembayaran, String nominal, String tanggal, String id_siswa, String id_tekep){
        try {
            String sqlubah = "update pembayaran set jenis_pembayaran=?, nominal=?, tanggal=?, id_siswa=?, id_tekep=? where id_bayar=?";
            PreparedStatement ubah = this.koneksi.prepareStatement(sqlubah);
            ubah.setString(1, jenis_pembayaran);
            ubah.setString(2, nominal);
            ubah.setString(3, tanggal);
            ubah.setString(4, id_siswa);
            ubah.setString(5, id_tekep);
            ubah.setInt(6, id_bayar);
            int jumlah = ubah.executeUpdate();
            ubah.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ============= DELETE =============
// ==================================================================

// ---------------------------- KELAS ----------------------------

    public boolean hapusKelas(int id_kelas){
        try {
            String sqlhapus = "delete from kelas where id_kelas=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id_kelas);
            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- JABATAN ----------------------------

    public boolean hapusJabatan(int id_jabatan){
        try {
            String sqlhapus = "delete from jabatan where id_jabatan=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id_jabatan);
            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- MATA_PELAJARAN ----------------------------

    public boolean hapusMapel(int id_mapel){
        try {
            String sqlhapus = "delete from mata_pelajaran where id_mapel=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id_mapel);
            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- KEPENDIDIKAN ----------------------------

    public boolean hapusKependidikan(String id_tekep){
        try {
            String sqlhapus = "delete from kependidikan where id_tekep=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setString(1, id_tekep);
            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- SISWA ----------------------------

    public boolean hapusSiswa(String id_siswa){
        try {
            PreparedStatement hapusAnak0 = this.koneksi.prepareStatement("delete from nilai where id_siswa=?");
            hapusAnak0.setString(1, id_siswa);
            hapusAnak0.executeUpdate();
            hapusAnak0.close();
            PreparedStatement hapusAnak1 = this.koneksi.prepareStatement("delete from pembayaran where id_siswa=?");
            hapusAnak1.setString(1, id_siswa);
            hapusAnak1.executeUpdate();
            hapusAnak1.close();
            String sqlhapus = "delete from siswa where id_siswa=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setString(1, id_siswa);
            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- NILAI ----------------------------

    public boolean hapusNilai(int id_nilai){
        try {
            String sqlhapus = "delete from nilai where id_nilai=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id_nilai);
            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

// ---------------------------- PEMBAYARAN ----------------------------

    public boolean hapusPembayaran(int id_bayar){
        try {
            String sqlhapus = "delete from pembayaran where id_bayar=?";
            PreparedStatement hapus = this.koneksi.prepareStatement(sqlhapus);
            hapus.setInt(1, id_bayar);
            int jumlah = hapus.executeUpdate();
            hapus.close();
            if (jumlah > 0) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            return false;
        } catch (Exception e) {
            tampilError(e);
            return false;
        }
    }

}
