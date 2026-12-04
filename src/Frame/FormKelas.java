package Frame;

import CRUD.loginCrud;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormKelas extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormKelas.class.getName());

    private loginCrud crud;
    private javax.swing.Timer timerStatus;
    private boolean modeUbah = false;

    public FormKelas(loginCrud crud) {
        this.crud = crud;
        initComponents();
        tblKelas.setDefaultEditor(Object.class, null);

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
        // tidak ada pilihan dari tabel lain
    }

    private void tampilData() {
        tblKelas.setModel(crud.tampilKelas());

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
        txtNamaKelas.setText("");

        tblKelas.clearSelection();
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    private boolean isianTidakValid() {
        if (txtNamaKelas.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama Kelas wajib diisi");
            txtNamaKelas.requestFocus();
            return true;
        }
        if (txtNamaKelas.getText().trim().length() > 50) {
            JOptionPane.showMessageDialog(this, "Nama Kelas maksimal 50 karakter");
            txtNamaKelas.requestFocus();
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
        lblNamaKelas = new javax.swing.JLabel();
        txtNamaKelas = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKelas = new javax.swing.JTable();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabelJudul.setText("Data Kelas");

        jLabelInfo.setText("Isi form lalu tekan Simpan untuk data baru. Klik baris tabel untuk mengubah atau menghapus.");

        lblId.setText("ID");

        txtId.setEditable(false);

        lblNamaKelas.setText("Nama Kelas");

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

        jScrollPane1.setViewportView(tblKelas);

        tblKelas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKelasMouseClicked(evt);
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
                                .addComponent(lblId))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(28, 28, 28)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblNamaKelas))
                            .addGap(12, 12, 12)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtNamaKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                        .addComponent(lblNamaKelas)
                        .addComponent(txtNamaKelas))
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
        int id = crud.idBerikutnya("kelas", "id_kelas");
        if (crud.simpanKelas(id, txtNamaKelas.getText().trim())) {
            tampilData();
            bersihForm();
            tampilStatus("Kelas tersimpan");
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        if (belumPilihData() || isianTidakValid()) {
            return;
        }
        if (crud.ubahKelas(Integer.parseInt(txtId.getText().trim()), txtNamaKelas.getText().trim())) {
            tampilData();
            bersihForm();
            tampilStatus("Kelas diubah");
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        if (belumPilihData()) {
            return;
        }
        int jawab = JOptionPane.showConfirmDialog(this,
                "Yakin hapus data \"" + txtNamaKelas.getText() + "\"?",
                "Konfirmasi hapus", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION) {
            if (crud.hapusKelas(Integer.parseInt(txtId.getText().trim()))) {
                tampilData();
                bersihForm();
                tampilStatus("Kelas dihapus");
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihForm();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void tblKelasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKelasMouseClicked
        int baris = tblKelas.getSelectedRow();
        if (baris == -1) {
            return;
        }
        txtId.setText(ambil(tblKelas, baris, "ID"));
        txtNamaKelas.setText(ambil(tblKelas, baris, "Nama Kelas"));
        modeUbah = true;

    }//GEN-LAST:event_tblKelasMouseClicked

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
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes FormKelas");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new FormKelas(new loginCrud()));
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
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNamaKelas;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblKelas;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNamaKelas;
    // End of variables declaration//GEN-END:variables
}
