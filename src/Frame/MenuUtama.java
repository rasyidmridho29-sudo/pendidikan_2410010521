package Frame;

import CRUD.loginCrud;
import java.awt.CardLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;

public class MenuUtama extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuUtama.class.getName());

    private FormDashboard utama;
    private loginCrud crud;
    private FormSiswa panelSiswa;
    private FormKelas panelKelas;
    private FormMapel panelMapel;
    private FormKependidikan panelTekep;
    private FormJabatan panelJabatan;
    private FormNilai panelNilai;
    private FormPembayaran panelPembayaran;
    private FormLaporan panelLaporan;
    private JButton[] tombolMenu;
    private String role = "";

    public MenuUtama(FormDashboard utama, loginCrud crud) {
        this.utama = utama;
        this.crud = crud;
        initComponents();

        panelSiswa = new FormSiswa(crud);
        panelKelas = new FormKelas(crud);
        panelMapel = new FormMapel(crud);
        panelTekep = new FormKependidikan(crud);
        panelJabatan = new FormJabatan(crud);
        panelNilai = new FormNilai(crud);
        panelPembayaran = new FormPembayaran(crud);
        panelLaporan = new FormLaporan(crud);

        panelKonten.add(panelSiswa, "siswa");
        panelKonten.add(panelKelas, "kelas");
        panelKonten.add(panelMapel, "mapel");
        panelKonten.add(panelTekep, "tekep");
        panelKonten.add(panelJabatan, "jabatan");
        panelKonten.add(panelNilai, "nilai");
        panelKonten.add(panelPembayaran, "pembayaran");
        panelKonten.add(panelLaporan, "laporan");

        tombolMenu = new JButton[]{btnSiswa, btnKelas, btnMapel, btnTekep, btnJabatan, btnNilai, btnPembayaran,
            btnLaporan, btnNilaiSaya, btnBayarSaya};
    }

    // hak akses sesuai journal: admin (semua data), guru (input nilai + laporan),
    // pimpinan/staf (lihat dan cetak laporan), siswa (nilai dan pembayaran sendiri)
    public void masuk(String[] pengguna) {
        role = pengguna[0];
        lblSapa.setText("Masuk sebagai: " + pengguna[2] + " (" + pengguna[3] + ")");

        boolean admin = role.equals("ADMIN");
        boolean guru = role.equals("GURU");
        boolean siswa = role.equals("SISWA");
        lblData.setVisible(admin);
        btnSiswa.setVisible(admin);
        btnKelas.setVisible(admin);
        btnMapel.setVisible(admin);
        btnTekep.setVisible(admin);
        btnJabatan.setVisible(admin);
        btnNilai.setVisible(admin || guru);
        btnPembayaran.setVisible(admin);
        btnLaporan.setVisible(!siswa);
        btnNilaiSaya.setVisible(siswa);
        btnBayarSaya.setVisible(siswa);
        lblAkademik.setVisible(true);

        panelNilai.bukaSebagai(role, pengguna[1]);
        panelPembayaran.bukaSebagai(role, pengguna[1]);
        panelLaporan.bukaSebagai(role, pengguna[1]);

        if (admin) {
            btnSiswaActionPerformed(null);
        } else if (guru) {
            btnNilaiActionPerformed(null);
        } else if (siswa) {
            btnNilaiSayaActionPerformed(null);
        } else {
            btnLaporanActionPerformed(null);
        }
    }

    private void tampilkan(String namaKartu, JButton tombolAktif) {
        CardLayout kartu = (CardLayout) panelKonten.getLayout();
        kartu.show(panelKonten, namaKartu);
        for (JButton tombol : tombolMenu) {
            tombol.setFont(tombol.getFont().deriveFont(java.awt.Font.PLAIN));
        }
        tombolAktif.setFont(tombolAktif.getFont().deriveFont(java.awt.Font.BOLD));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblSapa = new javax.swing.JLabel();
        lblData = new javax.swing.JLabel();
        btnSiswa = new javax.swing.JButton();
        btnKelas = new javax.swing.JButton();
        btnMapel = new javax.swing.JButton();
        btnTekep = new javax.swing.JButton();
        btnJabatan = new javax.swing.JButton();
        lblAkademik = new javax.swing.JLabel();
        btnNilai = new javax.swing.JButton();
        btnPembayaran = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();
        btnNilaiSaya = new javax.swing.JButton();
        btnBayarSaya = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        panelKonten = new javax.swing.JPanel();

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblJudul.setText("Menu Akademik");

        lblSapa.setText("Masuk sebagai: -");

        lblData.setFont(new java.awt.Font("Segoe UI", 1, 13));
        lblData.setText("Kelola data");

        btnSiswa.setText("Siswa");
        btnSiswa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSiswaActionPerformed(evt);
            }
        });

        btnKelas.setText("Kelas");
        btnKelas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKelasActionPerformed(evt);
            }
        });

        btnMapel.setText("Mata Pelajaran");
        btnMapel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMapelActionPerformed(evt);
            }
        });

        btnTekep.setText("Tenaga Kependidikan");
        btnTekep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTekepActionPerformed(evt);
            }
        });

        btnJabatan.setText("Jabatan");
        btnJabatan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnJabatanActionPerformed(evt);
            }
        });

        lblAkademik.setFont(new java.awt.Font("Segoe UI", 1, 13));
        lblAkademik.setText("Akademik");

        btnNilai.setText("Nilai");
        btnNilai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNilaiActionPerformed(evt);
            }
        });

        btnPembayaran.setText("Pembayaran (SPP)");
        btnPembayaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPembayaranActionPerformed(evt);
            }
        });

        btnLaporan.setText("Laporan");
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        btnNilaiSaya.setText("Nilai Saya");
        btnNilaiSaya.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNilaiSayaActionPerformed(evt);
            }
        });

        btnBayarSaya.setText("Pembayaran Saya");
        btnBayarSaya.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBayarSayaActionPerformed(evt);
            }
        });

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        panelKonten.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblJudul)
                        .addComponent(lblSapa)
                        .addComponent(lblData)
                        .addComponent(btnSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnMapel, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnTekep, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblAkademik)
                        .addComponent(btnNilai, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNilaiSaya, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnBayarSaya, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addComponent(panelKonten, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(lblJudul)
                    .addGap(2, 2, 2)
                    .addComponent(lblSapa)
                    .addGap(16, 16, 16)
                    .addComponent(lblData)
                    .addGap(6, 6, 6)
                    .addComponent(btnSiswa, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnKelas, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnMapel, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnTekep, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblAkademik)
                    .addGap(6, 6, 6)
                    .addComponent(btnNilai, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnNilaiSaya, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnBayarSaya, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16))
                .addComponent(panelKonten, javax.swing.GroupLayout.DEFAULT_SIZE, 540, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnSiswaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiswaActionPerformed
        tampilkan("siswa", btnSiswa);
        panelSiswa.muatUlang();
    }//GEN-LAST:event_btnSiswaActionPerformed

    private void btnKelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKelasActionPerformed
        tampilkan("kelas", btnKelas);
        panelKelas.muatUlang();
    }//GEN-LAST:event_btnKelasActionPerformed

    private void btnMapelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMapelActionPerformed
        tampilkan("mapel", btnMapel);
        panelMapel.muatUlang();
    }//GEN-LAST:event_btnMapelActionPerformed

    private void btnTekepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTekepActionPerformed
        tampilkan("tekep", btnTekep);
        panelTekep.muatUlang();
    }//GEN-LAST:event_btnTekepActionPerformed

    private void btnJabatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJabatanActionPerformed
        tampilkan("jabatan", btnJabatan);
        panelJabatan.muatUlang();
    }//GEN-LAST:event_btnJabatanActionPerformed

    private void btnNilaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNilaiActionPerformed
        tampilkan("nilai", btnNilai);
        panelNilai.muatUlang();
    }//GEN-LAST:event_btnNilaiActionPerformed

    private void btnPembayaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPembayaranActionPerformed
        tampilkan("pembayaran", btnPembayaran);
        panelPembayaran.muatUlang();
    }//GEN-LAST:event_btnPembayaranActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        tampilkan("laporan", btnLaporan);
        panelLaporan.muatUlang();
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnNilaiSayaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNilaiSayaActionPerformed
        tampilkan("laporan", btnNilaiSaya);
        panelLaporan.tampilkanJenis("Nilai Siswa");
    }//GEN-LAST:event_btnNilaiSayaActionPerformed

    private void btnBayarSayaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBayarSayaActionPerformed
        tampilkan("laporan", btnBayarSaya);
        panelLaporan.tampilkanJenis("Pembayaran");
    }//GEN-LAST:event_btnBayarSayaActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int jawab = JOptionPane.showConfirmDialog(this, "Yakin logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if (jawab == JOptionPane.YES_OPTION && utama != null) {
            utama.keluarPengguna();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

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
            javax.swing.JFrame jendela = new javax.swing.JFrame("Tes MenuUtama");
            jendela.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
            MenuUtama menu = new MenuUtama(null, new loginCrud());
            menu.masuk(new String[]{"ADMIN", "", "Tes", "Admin"});
            jendela.add(menu);
            jendela.pack();
            jendela.setLocationRelativeTo(null);
            jendela.setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBayarSaya;
    private javax.swing.JButton btnJabatan;
    private javax.swing.JButton btnKelas;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMapel;
    private javax.swing.JButton btnNilai;
    private javax.swing.JButton btnNilaiSaya;
    private javax.swing.JButton btnPembayaran;
    private javax.swing.JButton btnSiswa;
    private javax.swing.JButton btnTekep;
    private javax.swing.JLabel lblAkademik;
    private javax.swing.JLabel lblData;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblSapa;
    private javax.swing.JPanel panelKonten;
    // End of variables declaration//GEN-END:variables
}
