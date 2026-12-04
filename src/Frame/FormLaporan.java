package Frame;

import CRUD.loginCrud;
import java.io.File;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.text.MessageFormat;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;

public class FormLaporan extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormLaporan.class.getName());

    private loginCrud crud;
    private javax.swing.Timer timerStatus;
    private String role = "ADMIN";
    private String idSiswa = "";
    private boolean sedangIsi = false;

    public FormLaporan(loginCrud crud) {
        this.crud = crud;
        initComponents();
        tblLaporan.setDefaultEditor(Object.class, null);
        tblLaporan.setRowHeight(24);

        timerStatus = new javax.swing.Timer(3000, e -> lblStatus.setText(""));
        timerStatus.setRepeats(false);
        muatUlang();
    }

    // siswa hanya boleh melihat data miliknya sendiri
    public void bukaSebagai(String role, String idPengguna) {
        this.role = role;
        sedangIsi = true;
        if ("SISWA".equals(role)) {
            idSiswa = idPengguna;
            cmbJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Nilai Siswa", "Pembayaran"}));
            cmbKelas.setEnabled(false);
        } else {
            idSiswa = "";
            cmbJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{"Data Siswa", "Nilai Siswa", "Pembayaran"}));
            cmbKelas.setEnabled(true);
        }
        sedangIsi = false;
        muatUlang();
    }

    public void tampilkanJenis(String jenis) {
        cmbJenis.setSelectedItem(jenis);
        muatUlang();
    }

    public void muatUlang() {
        sedangIsi = true;
        javax.swing.DefaultComboBoxModel<String> kelas = new javax.swing.DefaultComboBoxModel<>();
        kelas.addElement("0 - Semua kelas");
        javax.swing.DefaultComboBoxModel<String> dariDb = crud.pilihanKelas();
        for (int i = 0; i < dariDb.getSize(); i++) {
            kelas.addElement(dariDb.getElementAt(i));
        }
        cmbKelas.setModel(kelas);
        sedangIsi = false;
        tampilData();
    }

    private void tampilData() {
        if (sedangIsi || cmbJenis.getSelectedItem() == null) {
            return;
        }
        int idKelas = 0;
        if (!Bantu.idPilihan(cmbKelas).isEmpty()) {
            idKelas = Integer.parseInt(Bantu.idPilihan(cmbKelas));
        }
        tblLaporan.setModel(crud.laporan(cmbJenis.getSelectedItem().toString(), idKelas, idSiswa));
        tampilStatus(tblLaporan.getRowCount() + " baris");
    }

    private void tampilStatus(String pesan) {
        lblStatus.setText(pesan);
        timerStatus.restart();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelJudul = new javax.swing.JLabel();
        jLabelInfo = new javax.swing.JLabel();
        lblJenis = new javax.swing.JLabel();
        cmbJenis = new javax.swing.JComboBox<>();
        lblKelas = new javax.swing.JLabel();
        cmbKelas = new javax.swing.JComboBox<>();
        btnTampil = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        btnEkspor = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLaporan = new javax.swing.JTable();

        jLabelJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabelJudul.setText("Laporan");

        jLabelInfo.setText("Pilih jenis laporan dan kelas, lalu tekan Tampilkan. Hasilnya bisa dicetak atau diekspor ke CSV (dibuka dengan Excel).");

        lblJenis.setText("Jenis laporan");

        cmbJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Data Siswa", "Nilai Siswa", "Pembayaran" }));

        lblKelas.setText("Kelas");

        cmbKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {  }));

        btnTampil.setText("Tampilkan");
        btnTampil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTampilActionPerformed(evt);
            }
        });

        btnCetak.setText("Cetak");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });

        btnEkspor.setText("Ekspor CSV");
        btnEkspor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEksporActionPerformed(evt);
            }
        });

        lblStatus.setForeground(new java.awt.Color(46, 125, 50));

        jScrollPane1.setViewportView(tblLaporan);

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
                            .addComponent(lblJenis)
                            .addGap(12, 12, 12)
                            .addComponent(cmbJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(28, 28, 28)
                            .addComponent(lblKelas)
                            .addGap(12, 12, 12)
                            .addComponent(cmbKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(btnTampil)
                            .addGap(8, 8, 8)
                            .addComponent(btnCetak)
                            .addGap(8, 8, 8)
                            .addComponent(btnEkspor)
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
                        .addComponent(lblJenis)
                        .addComponent(cmbJenis)
                        .addComponent(lblKelas)
                        .addComponent(cmbKelas))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnTampil)
                        .addComponent(btnCetak)
                        .addComponent(btnEkspor)
                        .addComponent(lblStatus))
                    .addGap(16, 16, 16)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnTampilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTampilActionPerformed
        tampilData();
    }//GEN-LAST:event_btnTampilActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        if (tblLaporan.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Tidak ada data untuk dicetak");
            return;
        }
        try {
            String judul = "Laporan " + cmbJenis.getSelectedItem() + " - " + cmbKelas.getSelectedItem().toString().replaceFirst("^\\d+ - ", "");
            tblLaporan.print(javax.swing.JTable.PrintMode.FIT_WIDTH, new MessageFormat(judul), new MessageFormat("Halaman {0}"));
        } catch (java.awt.print.PrinterException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnCetakActionPerformed

    private void btnEksporActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEksporActionPerformed
        if (tblLaporan.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Tidak ada data untuk diekspor");
            return;
        }
        JFileChooser pilih = new JFileChooser();
        pilih.setSelectedFile(new File("laporan " + cmbJenis.getSelectedItem().toString().toLowerCase() + ".csv"));
        if (pilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        TableModel m = tblLaporan.getModel();
        try (PrintWriter tulis = new PrintWriter(new OutputStreamWriter(new java.io.FileOutputStream(pilih.getSelectedFile()), "UTF-8"))) {
            tulis.print('\uFEFF');
            StringBuilder baris = new StringBuilder();
            for (int c = 0; c < m.getColumnCount(); c++) {
                baris.append(c > 0 ? ";" : "").append(csv(m.getColumnName(c)));
            }
            tulis.println(baris);
            for (int r = 0; r < m.getRowCount(); r++) {
                baris.setLength(0);
                for (int c = 0; c < m.getColumnCount(); c++) {
                    Object isi = m.getValueAt(r, c);
                    baris.append(c > 0 ? ";" : "").append(csv(isi == null ? "" : isi.toString()));
                }
                tulis.println(baris);
            }
            tampilStatus("Tersimpan: " + pilih.getSelectedFile().getName());
        } catch (java.io.IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan file: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnEksporActionPerformed

    private String csv(String teks) {
        return "\"" + teks.replace("\"", "\"\"") + "\"";
    }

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
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes FormLaporan");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            jendela.add(new FormLaporan(new loginCrud()));
            jendela.pack();
            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnEkspor;
    private javax.swing.JButton btnTampil;
    private javax.swing.JComboBox<String> cmbJenis;
    private javax.swing.JComboBox<String> cmbKelas;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelJudul;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJenis;
    private javax.swing.JLabel lblKelas;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTable tblLaporan;
    // End of variables declaration//GEN-END:variables
}
