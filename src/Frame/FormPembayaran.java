package Frame;

import CRUD.loginCrud;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormPembayaran extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPembayaran.class.getName());

    private loginCrud crud;
    private javax.swing.Timer timerStatus;
    private boolean modeUbah = false;
    private String role = "ADMIN";
    private String idPengguna = "";

    public FormPembayaran(loginCrud crud) {
        this.crud = crud;
        initComponents();
        tblPembayaran.setDefaultEditor(Object.class, null);

        timerStatus = new javax.swing.Timer(3000, e -> lblStatus.setText(""));
        timerStatus.setRepeats(false);
        muatUlang();
    }

    public void bukaSebagai(String role, String idPengguna) {
        this.role = role;
        this.idPengguna = idPengguna;
        kunciPetugas();
    }

    private void kunciPetugas() {
        if ("GURU".equals(role)) {
            Bantu.pilihId(cmbIdTekep, idPengguna);
            cmbIdTekep.setEnabled(false);
        } else {
            cmbIdTekep.setEnabled(true);
        }
    }

    public void muatUlang() {
        isiPilihan();
        tampilData();
        bersihForm();
    }

    private void isiPilihan() {
        cmbIdSiswa.setModel(crud.pilihanSiswa());
        cmbIdTekep.setModel(crud.pilihanTekep());
    }

    private void tampilData() {
        tblPembayaran.setModel(crud.tampilPembayaran());
        sembunyikanKolom(tblPembayaran, "ID Tekep");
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
        if (cmbJenisPembayaran.getItemCount() > 0) {
            cmbJenisPembayaran.setSelectedIndex(0);
        }
        txtNominal.setText("");
        txtTanggal.setText("");
        if (cmbIdSiswa.getItemCount() > 0) {
            cmbIdSiswa.setSelectedIndex(0);
        }
        if (cmbIdTekep.getItemCount() > 0) {
            cmbIdTekep.setSelectedIndex(0);
        }

        tblPembayaran.clearSelection();
        kunciPetugas();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    private boolean isianTidakValid() {
        if (txtNominal.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nominal wajib diisi");
            txtNominal.requestFocus();
            return true;
        }
        if (txtNominal.getText().trim().length() > 100) {
            JOptionPane.showMessageDialog(this, "Nominal maksimal 100 karakter");
            txtNominal.requestFocus();
            return true;
        }
        if (!txtNominal.getText().trim().matches("[0-9]+")) {
            JOptionPane.showMessageDialog(this, "Nominal harus berupa angka (tanpa titik atau huruf)");
            txtNominal.requestFocus();
            return true;
        }
        if (txtTanggal.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal wajib diisi");
            txtTanggal.requestFocus();
            return true;
        }
        if (!Bantu.tanggalValid(txtTanggal.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Tanggal harus berformat yyyy-MM-dd, contoh 2010-05-17");
            txtTanggal.requestFocus();
            return true;
        }
        if (Bantu.idPilihan(cmbIdSiswa).isEmpty()) {
            JOptionPane.showMessageDialog(this, "Siswa belum dipilih. Jika pilihan kosong, isi dulu datanya di menu terkait");
            return true;
        }
        if (Bantu.idPilihan(cmbIdTekep).isEmpty()) {
            JOptionPane.showMessageDialog(this, "Petugas belum dipilih. Jika pilihan kosong, isi dulu datanya di menu terkait");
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
        lblJenisPembayaran = new javax.swing.JLabel();
        cmbJenisPembayaran = new javax.swing.JComboBox<>();
        lblNominal = new javax.swing.JLabel();
        txtNominal = new javax.swing.JTextField();
        lblTanggal = new javax.swing.JLabel();
        txtTanggal = new javax.swing.JTextField();
        lblIdSiswa = new javax.swing.JLabel();
        cmbIdSiswa = new javax.swing.JComboBox<>();
        lblIdTekep = new javax.swing.JLabel();
        cmbIdTekep = new javax.swing.JComboBox<>();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPembayaran = new javax.swing.JTable();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabelJudul.setText("Data Pembayaran");

        jLabelInfo.setText("Catat pembayaran siswa (SPP dan lainnya). Tanggal berformat yyyy-MM-dd, nominal berupa angka tanpa titik.");

        lblId.setText("ID");

        txtId.setEditable(false);

        lblJenisPembayaran.setText("Jenis Pembayaran");

        cmbJenisPembayaran.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SPP", "Uang Gedung", "Seragam", "Buku", "Kegiatan" }));

        lblNominal.setText("Nominal");

        lblTanggal.setText("Tanggal");

        lblIdSiswa.setText("Siswa");

        cmbIdSiswa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        lblIdTekep.setText("Petugas");

        cmbIdTekep.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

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

        jScrollPane1.setViewportView(tblPembayaran);

        tblPembayaran.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPembayaranMouseClicked(evt);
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
                                .addComponent(lblNominal)
                                .addComponent(lblIdSiswa))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtNominal, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbIdSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(28, 28, 28)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblJenisPembayaran)
                                .addComponent(lblTanggal)
                                .addComponent(lblIdTekep))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(cmbJenisPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbIdTekep, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(lblJenisPembayaran)
                        .addComponent(cmbJenisPembayaran))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblNominal)
                        .addComponent(txtNominal)
                        .addComponent(lblTanggal)
                        .addComponent(txtTanggal))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblIdSiswa)
                        .addComponent(cmbIdSiswa)
                        .addComponent(lblIdTekep)
                        .addComponent(cmbIdTekep))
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
        int id = crud.idBerikutnya("pembayaran", "id_bayar");
        if (crud.simpanPembayaran(id, String.valueOf(cmbJenisPembayaran.getSelectedItem()), txtNominal.getText().trim(), txtTanggal.getText().trim(), Bantu.idPilihan(cmbIdSiswa), Bantu.idPilihan(cmbIdTekep))) {
            tampilData();
            bersihForm();
            tampilStatus("Pembayaran tersimpan");
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (belumPilihData() || isianTidakValid()) {
            return;
        }
        if (crud.ubahPembayaran(Integer.parseInt(txtId.getText().trim()), String.valueOf(cmbJenisPembayaran.getSelectedItem()), txtNominal.getText().trim(), txtTanggal.getText().trim(), Bantu.idPilihan(cmbIdSiswa), Bantu.idPilihan(cmbIdTekep))) {
            tampilData();
            bersihForm();
            tampilStatus("Pembayaran diubah");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (belumPilihData()) {
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin hapus data \"" + txtNominal.getText() + "\"?",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            if (crud.hapusPembayaran(Integer.parseInt(txtId.getText().trim()))) {
                tampilData();
                bersihForm();
                tampilStatus("Pembayaran dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void tblPembayaranMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPembayaranMouseClicked
        int baris = tblPembayaran.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(tblPembayaran, baris, "ID"));
        Bantu.pilihTeks(cmbJenisPembayaran, ambil(tblPembayaran, baris, "Jenis"));
        txtNominal.setText(ambil(tblPembayaran, baris, "Nominal"));
        txtTanggal.setText(ambil(tblPembayaran, baris, "Tanggal"));
        Bantu.pilihId(cmbIdSiswa, ambil(tblPembayaran, baris, "NIS"));
        Bantu.pilihId(cmbIdTekep, ambil(tblPembayaran, baris, "ID Tekep"));
        modeUbah = true;

    }//GEN-LAST:event_tblPembayaranMouseClicked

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
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes FormPembayaran");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new FormPembayaran(new loginCrud()));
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
    private javax.swing.JComboBox<String> cmbIdSiswa;
    private javax.swing.JComboBox<String> cmbIdTekep;
    private javax.swing.JComboBox<String> cmbJenisPembayaran;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdSiswa;
    private javax.swing.JLabel lblIdTekep;
    private javax.swing.JLabel lblJenisPembayaran;
    private javax.swing.JLabel lblNominal;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JTable tblPembayaran;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNominal;
    private javax.swing.JTextField txtTanggal;
    // End of variables declaration//GEN-END:variables
}
