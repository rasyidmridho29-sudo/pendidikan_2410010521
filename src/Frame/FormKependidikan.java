package Frame;

import CRUD.loginCrud;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormKependidikan extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormKependidikan.class.getName());

    private loginCrud crud;
    private javax.swing.Timer timerStatus;
    private boolean modeUbah = false;

    public FormKependidikan(loginCrud crud) {
        this.crud = crud;
        initComponents();
        tblKependidikan.setDefaultEditor(Object.class, null);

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
        cmbIdJabatan.setModel(crud.pilihanJabatan());
    }

    private void tampilData() {
        tblKependidikan.setModel(crud.tampilKependidikan());
        sembunyikanKolom(tblKependidikan, "Password", "ID Jabatan");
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
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        if (cmbIdJabatan.getItemCount() > 0) {
            cmbIdJabatan.setSelectedIndex(0);
        }
        txtId.setEditable(true);
        tblKependidikan.clearSelection();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    private boolean isianTidakValid() {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID Tekep wajib diisi");
            txtId.requestFocus();
            return true;
        }
        if (txtId.getText().trim().length() > 20) {
            JOptionPane.showMessageDialog(this, "ID Tekep maksimal 20 karakter");
            txtId.requestFocus();
            return true;
        }
        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama wajib diisi");
            txtNama.requestFocus();
            return true;
        }
        if (txtNama.getText().trim().length() > 50) {
            JOptionPane.showMessageDialog(this, "Nama maksimal 50 karakter");
            txtNama.requestFocus();
            return true;
        }
        if (txtAlamat.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Alamat wajib diisi");
            txtAlamat.requestFocus();
            return true;
        }
        if (txtTelepon.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Telepon wajib diisi");
            txtTelepon.requestFocus();
            return true;
        }
        if (txtTelepon.getText().trim().length() > 20) {
            JOptionPane.showMessageDialog(this, "Telepon maksimal 20 karakter");
            txtTelepon.requestFocus();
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
        if (Bantu.idPilihan(cmbIdJabatan).isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jabatan belum dipilih. Jika pilihan kosong, isi dulu datanya di menu terkait");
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
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblAlamat = new javax.swing.JLabel();
        txtAlamat = new javax.swing.JTextField();
        lblTelepon = new javax.swing.JLabel();
        txtTelepon = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblIdJabatan = new javax.swing.JLabel();
        cmbIdJabatan = new javax.swing.JComboBox<>();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKependidikan = new javax.swing.JTable();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabelJudul.setText("Data Tenaga Kependidikan");

        jLabelInfo.setText("ID Tekep diketik sendiri (misal NIP) dan tidak bisa diubah setelah disimpan. Username tidak boleh sama.");

        lblId.setText("ID Tekep");

        lblNama.setText("Nama");

        lblAlamat.setText("Alamat");

        lblTelepon.setText("Telepon");

        lblUsername.setText("Username");

        lblPassword.setText("Password");

        lblIdJabatan.setText("Jabatan");

        cmbIdJabatan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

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

        lblStatus.setForeground(new java.awt.Color(46, 125, 50));

        jScrollPane1.setViewportView(tblKependidikan);

        tblKependidikan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKependidikanMouseClicked(evt);
            }
        });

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
                                .addComponent(lblAlamat)
                                .addComponent(lblUsername)
                                .addComponent(lblIdJabatan))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbIdJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(28, 28, 28)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblNama)
                                .addComponent(lblTelepon)
                                .addComponent(lblPassword))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnSimpan)
                            .addGap(8, 8, 8)
                            .addComponent(btnUbah)
                            .addGap(8, 8, 8)
                            .addComponent(btnHapus)
                            .addGap(8, 8, 8)
                            .addComponent(btnBersih)
                            .addGap(16, 16, 16)
                            .addComponent(lblStatus))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE))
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
                        .addComponent(txtId)
                        .addComponent(lblNama)
                        .addComponent(txtNama))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAlamat)
                        .addComponent(txtAlamat)
                        .addComponent(lblTelepon)
                        .addComponent(txtTelepon))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblUsername)
                        .addComponent(txtUsername)
                        .addComponent(lblPassword)
                        .addComponent(txtPassword))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblIdJabatan)
                        .addComponent(cmbIdJabatan))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnSimpan)
                        .addComponent(btnUbah)
                        .addComponent(btnHapus)
                        .addComponent(btnBersih)
                        .addComponent(lblStatus))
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
        if (crud.duplicateKey("kependidikan", "id_tekep", id)) {
            JOptionPane.showMessageDialog(this, "ID Tekep \"" + id + "\" sudah terdaftar");
            return;
        }
        if (crud.simpanKependidikan(id, txtNama.getText().trim(), txtAlamat.getText().trim(), txtTelepon.getText().trim(), txtUsername.getText().trim(), new String(txtPassword.getPassword()), Integer.parseInt(Bantu.idPilihan(cmbIdJabatan)))) {
            tampilData();
            bersihForm();
            tampilStatus("Tenaga kependidikan tersimpan");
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
        if (crud.ubahKependidikan(txtId.getText().trim(), txtNama.getText().trim(), txtAlamat.getText().trim(), txtTelepon.getText().trim(), txtUsername.getText().trim(), new String(txtPassword.getPassword()), Integer.parseInt(Bantu.idPilihan(cmbIdJabatan)))) {
            tampilData();
            bersihForm();
            tampilStatus("Tenaga kependidikan diubah");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (belumPilihData()) {
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin hapus data \"" + txtNama.getText() + "\"?",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            if (crud.hapusKependidikan(txtId.getText().trim())) {
                tampilData();
                bersihForm();
                tampilStatus("Tenaga kependidikan dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void tblKependidikanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKependidikanMouseClicked
        int baris = tblKependidikan.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(tblKependidikan, baris, "ID"));
        txtNama.setText(ambil(tblKependidikan, baris, "Nama"));
        txtAlamat.setText(ambil(tblKependidikan, baris, "Alamat"));
        txtTelepon.setText(ambil(tblKependidikan, baris, "Telepon"));
        txtUsername.setText(ambil(tblKependidikan, baris, "Username"));
        txtPassword.setText(ambil(tblKependidikan, baris, "Password"));
        Bantu.pilihId(cmbIdJabatan, ambil(tblKependidikan, baris, "ID Jabatan"));
        modeUbah = true;
        txtId.setEditable(false);
    }//GEN-LAST:event_tblKependidikanMouseClicked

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
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes FormKependidikan");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new FormKependidikan(new loginCrud()));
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
    private javax.swing.JComboBox<String> cmbIdJabatan;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblAlamat;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdJabatan;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTelepon;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JTable tblKependidikan;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNama;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtTelepon;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
