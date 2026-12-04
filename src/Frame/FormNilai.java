package Frame;

import CRUD.loginCrud;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormNilai extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormNilai.class.getName());

    private loginCrud crud;
    private javax.swing.Timer timerStatus;
    private boolean modeUbah = false;
    private String role = "ADMIN";
    private String idPengguna = "";

    public FormNilai(loginCrud crud) {
        this.crud = crud;
        initComponents();
        tblNilai.setDefaultEditor(Object.class, null);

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
        cmbIdMapel.setModel(crud.pilihanMapel());
        cmbIdSiswa.setModel(crud.pilihanSiswa());
        cmbIdTekep.setModel(crud.pilihanTekep());
    }

    private void tampilData() {
        tblNilai.setModel(crud.tampilNilai());
        sembunyikanKolom(tblNilai, "ID Mapel", "ID Tekep");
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
        if (cmbJenisNilai.getItemCount() > 0) {
            cmbJenisNilai.setSelectedIndex(0);
        }
        txtNilai.setText("");
        if (cmbIdMapel.getItemCount() > 0) {
            cmbIdMapel.setSelectedIndex(0);
        }
        if (cmbIdSiswa.getItemCount() > 0) {
            cmbIdSiswa.setSelectedIndex(0);
        }
        if (cmbIdTekep.getItemCount() > 0) {
            cmbIdTekep.setSelectedIndex(0);
        }

        tblNilai.clearSelection();
        kunciPetugas();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    private boolean isianTidakValid() {
        if (txtNilai.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nilai wajib diisi");
            txtNilai.requestFocus();
            return true;
        }
        if (!Bantu.angka0sampai100(txtNilai.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Nilai harus berupa angka 0 - 100");
            txtNilai.requestFocus();
            return true;
        }
        if (Bantu.idPilihan(cmbIdMapel).isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mata Pelajaran belum dipilih. Jika pilihan kosong, isi dulu datanya di menu terkait");
            return true;
        }
        if (Bantu.idPilihan(cmbIdSiswa).isEmpty()) {
            JOptionPane.showMessageDialog(this, "Siswa belum dipilih. Jika pilihan kosong, isi dulu datanya di menu terkait");
            return true;
        }
        if (Bantu.idPilihan(cmbIdTekep).isEmpty()) {
            JOptionPane.showMessageDialog(this, "Guru Penginput belum dipilih. Jika pilihan kosong, isi dulu datanya di menu terkait");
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
        lblJenisNilai = new javax.swing.JLabel();
        cmbJenisNilai = new javax.swing.JComboBox<>();
        lblNilai = new javax.swing.JLabel();
        txtNilai = new javax.swing.JTextField();
        lblIdMapel = new javax.swing.JLabel();
        cmbIdMapel = new javax.swing.JComboBox<>();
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
        tblNilai = new javax.swing.JTable();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabelJudul.setText("Data Nilai");

        jLabelInfo.setText("Pilih siswa, mata pelajaran, jenis nilai, lalu isi nilai (0 - 100). Guru yang login otomatis tercatat sebagai penginput.");

        lblId.setText("ID");

        txtId.setEditable(false);

        lblJenisNilai.setText("Jenis Nilai");

        cmbJenisNilai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tugas", "UTS", "UAS" }));

        lblNilai.setText("Nilai");

        lblIdMapel.setText("Mata Pelajaran");

        cmbIdMapel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        lblIdSiswa.setText("Siswa");

        cmbIdSiswa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        lblIdTekep.setText("Guru Penginput");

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

        jScrollPane1.setViewportView(tblNilai);

        tblNilai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblNilaiMouseClicked(evt);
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
                                .addComponent(lblNilai)
                                .addComponent(lblIdSiswa))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtNilai, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbIdSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(28, 28, 28)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblJenisNilai)
                                .addComponent(lblIdMapel)
                                .addComponent(lblIdTekep))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(cmbJenisNilai, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cmbIdMapel, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                        .addComponent(lblJenisNilai)
                        .addComponent(cmbJenisNilai))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblNilai)
                        .addComponent(txtNilai)
                        .addComponent(lblIdMapel)
                        .addComponent(cmbIdMapel))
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
        int id = crud.idBerikutnya("nilai", "id_nilai");
        if (crud.simpanNilai(id, String.valueOf(cmbJenisNilai.getSelectedItem()), Double.parseDouble(txtNilai.getText().trim().replace(',', '.')), Integer.parseInt(Bantu.idPilihan(cmbIdMapel)), Bantu.idPilihan(cmbIdSiswa), Bantu.idPilihan(cmbIdTekep))) {
            tampilData();
            bersihForm();
            tampilStatus("Nilai tersimpan");
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (belumPilihData() || isianTidakValid()) {
            return;
        }
        if (crud.ubahNilai(Integer.parseInt(txtId.getText().trim()), String.valueOf(cmbJenisNilai.getSelectedItem()), Double.parseDouble(txtNilai.getText().trim().replace(',', '.')), Integer.parseInt(Bantu.idPilihan(cmbIdMapel)), Bantu.idPilihan(cmbIdSiswa), Bantu.idPilihan(cmbIdTekep))) {
            tampilData();
            bersihForm();
            tampilStatus("Nilai diubah");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (belumPilihData()) {
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin hapus data \"" + txtNilai.getText() + "\"?",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            if (crud.hapusNilai(Integer.parseInt(txtId.getText().trim()))) {
                tampilData();
                bersihForm();
                tampilStatus("Nilai dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void tblNilaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblNilaiMouseClicked
        int baris = tblNilai.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(tblNilai, baris, "ID"));
        Bantu.pilihTeks(cmbJenisNilai, ambil(tblNilai, baris, "Jenis"));
        txtNilai.setText(ambil(tblNilai, baris, "Nilai"));
        Bantu.pilihId(cmbIdMapel, ambil(tblNilai, baris, "ID Mapel"));
        Bantu.pilihId(cmbIdSiswa, ambil(tblNilai, baris, "NIS"));
        Bantu.pilihId(cmbIdTekep, ambil(tblNilai, baris, "ID Tekep"));
        modeUbah = true;

    }//GEN-LAST:event_tblNilaiMouseClicked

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
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes FormNilai");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new FormNilai(new loginCrud()));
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
    private javax.swing.JComboBox<String> cmbIdMapel;
    private javax.swing.JComboBox<String> cmbIdSiswa;
    private javax.swing.JComboBox<String> cmbIdTekep;
    private javax.swing.JComboBox<String> cmbJenisNilai;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdMapel;
    private javax.swing.JLabel lblIdSiswa;
    private javax.swing.JLabel lblIdTekep;
    private javax.swing.JLabel lblJenisNilai;
    private javax.swing.JLabel lblNilai;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblNilai;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNilai;
    // End of variables declaration//GEN-END:variables
}
