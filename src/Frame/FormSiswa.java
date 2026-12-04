package Frame;

import CRUD.loginCrud;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormSiswa extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormSiswa.class.getName());

    private loginCrud crud;
    private javax.swing.Timer timerStatus;
    private boolean modeUbah = false;

    public FormSiswa(loginCrud crud) {
        this.crud = crud;
        initComponents();
        tblSiswa.setDefaultEditor(Object.class, null);

        timerStatus = new javax.swing.Timer(3000, e -> lblStatus.setText(""));
        timerStatus.setRepeats(false);
        muatUlang();
    }

    public void bukaSebagai(String role, String idPengguna) {
        // halaman ini hanya dibuka admin
    }

    public void muatUlang() {
        isiPilihan();
        tampilData();
        bersihForm();
    }

    private void isiPilihan() {
        cmbIdKelas.setModel(crud.pilihanKelas());
    }

    private void tampilData() {
        tblSiswa.setModel(crud.tampilSiswa());
        sembunyikanKolom(tblSiswa, "Password", "ID Kelas");
    }

    private void sembunyikanKolom(javax.swing.JTable tabel, String... namaKolom) {
        for (String nama : namaKolom) {
            try {
                tabel.removeColumn(tabel.getColumn(nama));
            } catch (IllegalArgumentException e) {
                // kolom tidak ada di tabel ini
            }
        }
    }

    private void bersihForm() {
        modeUbah = false;
        txtId.setText("");
        txtNamaLengkap.setText("");
        if (cmbAgama.getItemCount() > 0) {
            cmbAgama.setSelectedIndex(0);
        }
        txtTempatLahir.setText("");
        txtTanggalLahir.setText("");
        txtAlamat.setText("");
        if (cmbJenisKelamin.getItemCount() > 0) {
            cmbJenisKelamin.setSelectedIndex(0);
        }
        txtNamaAyah.setText("");
        txtPekerjaanAyah.setText("");
        txtNoHpOrangTua.setText("");
        if (cmbStatus.getItemCount() > 0) {
            cmbStatus.setSelectedIndex(0);
        }
        txtUsername.setText("");
        txtPassword.setText("");
        if (cmbIdKelas.getItemCount() > 0) {
            cmbIdKelas.setSelectedIndex(0);
        }
        txtJurusan.setText("");
        txtId.setEditable(true);
        tblSiswa.clearSelection();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    private boolean isianTidakValid() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIS wajib diisi");
            txtId.requestFocus();
            return true;
        }
        if (txtId.getText().trim().length() > 20) {
            JOptionPane.showMessageDialog(this, "NIS maksimal 20 karakter");
            txtId.requestFocus();
            return true;
        }
        if (txtNamaLengkap.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Lengkap wajib diisi");
            txtNamaLengkap.requestFocus();
            return true;
        }
        if (txtNamaLengkap.getText().trim().length() > 50) {
            JOptionPane.showMessageDialog(this, "Nama Lengkap maksimal 50 karakter");
            txtNamaLengkap.requestFocus();
            return true;
        }
        if (txtTempatLahir.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tempat Lahir wajib diisi");
            txtTempatLahir.requestFocus();
            return true;
        }
        if (txtTempatLahir.getText().trim().length() > 20) {
            JOptionPane.showMessageDialog(this, "Tempat Lahir maksimal 20 karakter");
            txtTempatLahir.requestFocus();
            return true;
        }
        if (txtTanggalLahir.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal Lahir wajib diisi");
            txtTanggalLahir.requestFocus();
            return true;
        }
        if (!Bantu.tanggalValid(txtTanggalLahir.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Tanggal Lahir harus berformat yyyy-MM-dd, contoh 2010-05-17");
            txtTanggalLahir.requestFocus();
            return true;
        }
        if (txtAlamat.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Alamat wajib diisi");
            txtAlamat.requestFocus();
            return true;
        }
        if (txtNamaAyah.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Ayah wajib diisi");
            txtNamaAyah.requestFocus();
            return true;
        }
        if (txtNamaAyah.getText().trim().length() > 20) {
            JOptionPane.showMessageDialog(this, "Nama Ayah maksimal 20 karakter");
            txtNamaAyah.requestFocus();
            return true;
        }
        if (txtPekerjaanAyah.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pekerjaan Ayah wajib diisi");
            txtPekerjaanAyah.requestFocus();
            return true;
        }
        if (txtPekerjaanAyah.getText().trim().length() > 20) {
            JOptionPane.showMessageDialog(this, "Pekerjaan Ayah maksimal 20 karakter");
            txtPekerjaanAyah.requestFocus();
            return true;
        }
        if (txtNoHpOrangTua.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No HP Orang Tua wajib diisi");
            txtNoHpOrangTua.requestFocus();
            return true;
        }
        if (txtNoHpOrangTua.getText().trim().length() > 20) {
            JOptionPane.showMessageDialog(this, "No HP Orang Tua maksimal 20 karakter");
            txtNoHpOrangTua.requestFocus();
            return true;
        }
        if (txtUsername.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username wajib diisi");
            txtUsername.requestFocus();
            return true;
        }
        if (txtUsername.getText().trim().length() > 50) {
            JOptionPane.showMessageDialog(this, "Username maksimal 50 karakter");
            txtUsername.requestFocus();
            return true;
        }
        if (txtPassword.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Password wajib diisi");
            txtPassword.requestFocus();
            return true;
        }
        if (txtPassword.getPassword().length > 50) {
            JOptionPane.showMessageDialog(this, "Password maksimal 50 karakter");
            return true;
        }
        if (Bantu.idPilihan(cmbIdKelas).isEmpty()) {
            JOptionPane.showMessageDialog(this, "Kelas belum dipilih. Jika pilihan kosong, isi dulu datanya di menu terkait");
            return true;
        }
        if (txtJurusan.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jurusan wajib diisi");
            txtJurusan.requestFocus();
            return true;
        }
        if (txtJurusan.getText().trim().length() > 20) {
            JOptionPane.showMessageDialog(this, "Jurusan maksimal 20 karakter");
            txtJurusan.requestFocus();
            return true;
        }
        return false;
    }

    private boolean belumPilihData() {
        if (!modeUbah) {
            JOptionPane.showMessageDialog(this, "Pilih dulu data di tabel");
            return true;
        }
        return false;
    }

    private String ambil(javax.swing.JTable tabel, int baris, String kolom) {
        DefaultTableModel model = (DefaultTableModel) tabel.getModel();
        int k = model.findColumn(kolom);
        if (k == -1) {
            return "";
        }
        Object isi = model.getValueAt(tabel.convertRowIndexToModel(baris), k);
        return isi == null ? "" : isi.toString();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        jLabelInfo = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNamaLengkap = new javax.swing.JLabel();
        txtNamaLengkap = new javax.swing.JTextField();
        lblAgama = new javax.swing.JLabel();
        cmbAgama = new javax.swing.JComboBox<>();
        lblTempatLahir = new javax.swing.JLabel();
        txtTempatLahir = new javax.swing.JTextField();
        lblTanggalLahir = new javax.swing.JLabel();
        txtTanggalLahir = new javax.swing.JTextField();
        lblAlamat = new javax.swing.JLabel();
        txtAlamat = new javax.swing.JTextField();
        lblJenisKelamin = new javax.swing.JLabel();
        cmbJenisKelamin = new javax.swing.JComboBox<>();
        lblNamaAyah = new javax.swing.JLabel();
        txtNamaAyah = new javax.swing.JTextField();
        lblPekerjaanAyah = new javax.swing.JLabel();
        txtPekerjaanAyah = new javax.swing.JTextField();
        lblNoHpOrangTua = new javax.swing.JLabel();
        txtNoHpOrangTua = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblIdKelas = new javax.swing.JLabel();
        cmbIdKelas = new javax.swing.JComboBox<>();
        lblJurusan = new javax.swing.JLabel();
        txtJurusan = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        lblStatus1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSiswa = new javax.swing.JTable();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabelJudul.setText("Data Siswa");

        jLabelInfo.setText("NIS diketik sendiri dan tidak bisa diubah setelah disimpan. Tanggal lahir berformat yyyy-MM-dd (contoh 2010-05-17).");

        lblId.setText("NIS");

        lblNamaLengkap.setText("Nama Lengkap");

        lblAgama.setText("Agama");

        cmbAgama.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Islam", "Kristen", "Katolik", "Hindu", "Buddha", "Konghucu" }));

        lblTempatLahir.setText("Tempat Lahir");

        lblTanggalLahir.setText("Tanggal Lahir");

        lblAlamat.setText("Alamat");

        lblJenisKelamin.setText("Jenis Kelamin");

        cmbJenisKelamin.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "lk", "pr" }));

        lblNamaAyah.setText("Nama Ayah");

        lblPekerjaanAyah.setText("Pekerjaan Ayah");

        lblNoHpOrangTua.setText("No HP Orang Tua");

        lblStatus.setText("Status");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Aktif", "Lulus", "Pindah", "Keluar" }));

        lblUsername.setText("Username");

        lblPassword.setText("Password");

        lblIdKelas.setText("Kelas");

        lblJurusan.setText("Jurusan");

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnBersih.setText("Bersih");
        btnBersih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihActionPerformed(evt);
            }
        });

        lblStatus1.setForeground(new java.awt.Color(46, 125, 50));

        tblSiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSiswaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblSiswa);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelJudul)
                    .addComponent(jLabelInfo)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblId)
                            .addComponent(lblAgama)
                            .addComponent(lblTanggalLahir)
                            .addComponent(lblJenisKelamin)
                            .addComponent(lblPekerjaanAyah)
                            .addComponent(lblStatus)
                            .addComponent(lblPassword)
                            .addComponent(lblJurusan))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbAgama, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTanggalLahir, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPekerjaanAyah, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtJurusan, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNamaLengkap)
                            .addComponent(lblTempatLahir)
                            .addComponent(lblAlamat)
                            .addComponent(lblNamaAyah)
                            .addComponent(lblNoHpOrangTua)
                            .addComponent(lblUsername)
                            .addComponent(lblIdKelas))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNamaLengkap, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtTempatLahir, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNamaAyah, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNoHpOrangTua, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbIdKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSimpan)
                        .addGap(8, 8, 8)
                        .addComponent(btnUbah)
                        .addGap(8, 8, 8)
                        .addComponent(btnHapus)
                        .addGap(8, 8, 8)
                        .addComponent(btnBersih))
                    .addComponent(jScrollPane1))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabelJudul)
                .addGap(4, 4, 4)
                .addComponent(jLabelInfo)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblId)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNamaLengkap)
                    .addComponent(txtNamaLengkap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblAgama)
                    .addComponent(cmbAgama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTempatLahir)
                    .addComponent(txtTempatLahir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTanggalLahir)
                    .addComponent(txtTanggalLahir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAlamat)
                    .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJenisKelamin)
                    .addComponent(cmbJenisKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNamaAyah)
                    .addComponent(txtNamaAyah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPekerjaanAyah)
                    .addComponent(txtPekerjaanAyah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNoHpOrangTua)
                    .addComponent(txtNoHpOrangTua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblStatus)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUsername)
                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPassword)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblIdKelas)
                    .addComponent(cmbIdKelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJurusan)
                    .addComponent(txtJurusan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus)
                    .addComponent(btnBersih))
                .addGap(16, 16, 16)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        if (modeUbah) {
            JOptionPane.showMessageDialog(this, "Data ini sudah tersimpan. Tekan Bersih untuk input data baru, atau Ubah untuk mengubahnya");
            return;
        }
        if (isianTidakValid()) {
            return;
        }
        String username = txtUsername.getText().trim();
        if (crud.usernameDipakai(username, "")) {
            JOptionPane.showMessageDialog(this, "Username sudah dipakai, pilih username lain");
            return;
        }
        String id = txtId.getText().trim();
        if (crud.duplicateKey("siswa", "id_siswa", id)) {
            JOptionPane.showMessageDialog(this, "NIS \"" + id + "\" sudah terdaftar");
            return;
        }
        if (crud.simpanSiswa(id, txtNamaLengkap.getText().trim(), String.valueOf(cmbAgama.getSelectedItem()), txtTempatLahir.getText().trim(), txtTanggalLahir.getText().trim(), txtAlamat.getText().trim(), String.valueOf(cmbJenisKelamin.getSelectedItem()), txtNamaAyah.getText().trim(), txtPekerjaanAyah.getText().trim(), txtNoHpOrangTua.getText().trim(), String.valueOf(cmbStatus.getSelectedItem()), txtUsername.getText().trim(), new String(txtPassword.getPassword()), Integer.parseInt(Bantu.idPilihan(cmbIdKelas)), txtJurusan.getText().trim())) {
            tampilData();
            bersihForm();
            tampilStatus("Siswa tersimpan");
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (belumPilihData() || isianTidakValid()) {
            return;
        }
        String username = txtUsername.getText().trim();
        if (crud.usernameDipakai(username, txtId.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Username sudah dipakai, pilih username lain");
            return;
        }
        if (crud.ubahSiswa(txtId.getText().trim(), txtNamaLengkap.getText().trim(), String.valueOf(cmbAgama.getSelectedItem()), txtTempatLahir.getText().trim(), txtTanggalLahir.getText().trim(), txtAlamat.getText().trim(), String.valueOf(cmbJenisKelamin.getSelectedItem()), txtNamaAyah.getText().trim(), txtPekerjaanAyah.getText().trim(), txtNoHpOrangTua.getText().trim(), String.valueOf(cmbStatus.getSelectedItem()), txtUsername.getText().trim(), new String(txtPassword.getPassword()), Integer.parseInt(Bantu.idPilihan(cmbIdKelas)), txtJurusan.getText().trim())) {
            tampilData();
            bersihForm();
            tampilStatus("Siswa diubah");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (belumPilihData()) {
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin hapus data \"" + txtNamaLengkap.getText() + "\"?",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            if (crud.hapusSiswa(txtId.getText().trim())) {
                tampilData();
                bersihForm();
                tampilStatus("Siswa dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void tblSiswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSiswaMouseClicked
        int baris = tblSiswa.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(tblSiswa, baris, "NIS"));
        txtNamaLengkap.setText(ambil(tblSiswa, baris, "Nama Lengkap"));
        Bantu.pilihTeks(cmbAgama, ambil(tblSiswa, baris, "Agama"));
        txtTempatLahir.setText(ambil(tblSiswa, baris, "Tempat Lahir"));
        txtTanggalLahir.setText(ambil(tblSiswa, baris, "Tanggal Lahir"));
        txtAlamat.setText(ambil(tblSiswa, baris, "Alamat"));
        Bantu.pilihTeks(cmbJenisKelamin, ambil(tblSiswa, baris, "JK"));
        txtNamaAyah.setText(ambil(tblSiswa, baris, "Nama Ayah"));
        txtPekerjaanAyah.setText(ambil(tblSiswa, baris, "Pekerjaan Ayah"));
        txtNoHpOrangTua.setText(ambil(tblSiswa, baris, "No HP Orang Tua"));
        Bantu.pilihTeks(cmbStatus, ambil(tblSiswa, baris, "Status"));
        txtUsername.setText(ambil(tblSiswa, baris, "Username"));
        txtPassword.setText(ambil(tblSiswa, baris, "Password"));
        Bantu.pilihId(cmbIdKelas, ambil(tblSiswa, baris, "ID Kelas"));
        txtJurusan.setText(ambil(tblSiswa, baris, "Jurusan"));
        modeUbah = true;
        txtId.setEditable(false);
    }//GEN-LAST:event_tblSiswaMouseClicked

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes FormSiswa");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new FormSiswa(new loginCrud()));
            jendela.pack();
            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbAgama;
    private javax.swing.JComboBox<String> cmbIdKelas;
    private javax.swing.JComboBox<String> cmbJenisKelamin;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAgama;
    private javax.swing.JLabel lblAlamat;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdKelas;
    private javax.swing.JLabel lblJenisKelamin;
    private javax.swing.JLabel lblJurusan;
    private javax.swing.JLabel lblNamaAyah;
    private javax.swing.JLabel lblNamaLengkap;
    private javax.swing.JLabel lblNoHpOrangTua;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPekerjaanAyah;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblStatus1;
    private javax.swing.JLabel lblTanggalLahir;
    private javax.swing.JLabel lblTempatLahir;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JTable tblSiswa;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtJurusan;
    private javax.swing.JTextField txtNamaAyah;
    private javax.swing.JTextField txtNamaLengkap;
    private javax.swing.JTextField txtNoHpOrangTua;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtPekerjaanAyah;
    private javax.swing.JTextField txtTanggalLahir;
    private javax.swing.JTextField txtTempatLahir;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
