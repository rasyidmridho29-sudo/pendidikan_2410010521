package Frame;

import CRUD.loginCrud;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class FormDashboard extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormDashboard.class.getName());

    private loginCrud crud = new loginCrud();
    private FormLogin panelLogin;
    private MenuUtama panelMenu;

    public FormDashboard() {
        initComponents();

        panelLogin = new FormLogin(this, crud);
        JPanel bungkusLogin = new JPanel(new java.awt.GridBagLayout());
        bungkusLogin.add(panelLogin);
        panelUtama.add(bungkusLogin, "login");

        panelMenu = new MenuUtama(this, crud);
        panelUtama.add(panelMenu, "menu");

        panelUtama.setPreferredSize(null);
        pack();
        this.setLocationRelativeTo(null);

        for (JScrollPane sp : new JScrollPane[]{scrollKelas, scrollMapel, scrollTekep}) {
            sp.getVerticalScrollBar().setUnitIncrement(16);
        }

        tampilSemua();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                crud.tutupKoneksi();
            }
        });
    }

    private void tampilkanKartu(String namaKartu) {
        CardLayout kartu = (CardLayout) panelUtama.getLayout();
        kartu.show(panelUtama, namaKartu);
    }

    public void tampilkanPublik() {
        getRootPane().setDefaultButton(null);
        panelAtas.setVisible(true);
        setTitle("Sistem Informasi Akademik");
        tampilSemua();
        tampilkanKartu("daftar");
    }

    public void tampilkanLogin() {
        panelAtas.setVisible(false);
        setTitle("Login");
        tampilkanKartu("login");
        panelLogin.siapkan();
    }

    // pengguna = {role, id, nama, jabatan} dari loginCrud.cekLogin
    public void masukPengguna(String[] pengguna) {
        getRootPane().setDefaultButton(null);
        panelAtas.setVisible(false);
        setTitle("Menu - Sistem Informasi Akademik");
        panelMenu.masuk(pengguna);
        tampilkanKartu("menu");
    }

    public void keluarPengguna() {
        tampilkanPublik();
    }

    private void tampilSemua() {
        isiKartu(wadahKelas, "kelas", crud.tampilKelas());
        isiKartu(wadahMapel, "mapel", crud.tampilMapel());
        isiKartu(wadahTekep, "tekep", crud.tampilInfoTekep());
    }

    private void isiKartu(JPanel wadah, String kategori, DefaultTableModel model) {
        wadah.removeAll();
        if (model.getRowCount() == 0) {
            wadah.add(new JLabel("Belum ada data di kategori ini."), BorderLayout.NORTH);
        } else {
            JPanel grid = new JPanel(new GridLayout(0, 2, 12, 12));
            grid.setOpaque(false);
            for (int i = 0; i < model.getRowCount(); i++) {
                final int baris = i;
                grid.add(new KartuData(
                        namaData(kategori, model, baris),
                        keteranganData(kategori, model, baris),
                        ringkasanData(kategori, model, baris),
                        "",
                        () -> bukaDetail(kategori, model, baris)));
            }
            wadah.add(grid, BorderLayout.NORTH);
        }
        wadah.revalidate();
        wadah.repaint();
    }

    private String namaData(String kategori, DefaultTableModel model, int baris) {
        switch (kategori) {
            case "kelas":
                return nilai(model, baris, "Nama Kelas");
            case "mapel":
                return nilai(model, baris, "Nama Mapel");
            default:
                return nilai(model, baris, "Nama");
        }
    }

    private String keteranganData(String kategori, DefaultTableModel model, int baris) {
        switch (kategori) {
            case "kelas":
                return "Jumlah siswa: " + nilai(model, baris, "Jumlah Siswa");
            case "mapel":
                return "KKM: " + nilai(model, baris, "KKM");
            default:
                return nilai(model, baris, "Jabatan");
        }
    }

    private String ringkasanData(String kategori, DefaultTableModel model, int baris) {
        if (kategori.equals("tekep")) {
            String telepon = nilai(model, baris, "Telepon");
            return telepon.isEmpty() ? "" : "Telepon: " + telepon;
        }
        return "";
    }

    private String nilai(DefaultTableModel model, int baris, String kolom) {
        int k = model.findColumn(kolom);
        if (k == -1) {
            return "";
        }
        Object isi = model.getValueAt(baris, k);
        return isi == null ? "" : isi.toString();
    }

    private void bukaDetail(String kategori, DefaultTableModel model, int baris) {
        StringBuilder sb = new StringBuilder();
        sb.append(namaData(kategori, model, baris)).append("\n");
        sb.append(keteranganData(kategori, model, baris)).append("\n");
        String ringkas = ringkasanData(kategori, model, baris);
        if (!ringkas.isEmpty()) {
            sb.append(ringkas).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Detail", JOptionPane.INFORMATION_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelAtas = new javax.swing.JPanel();
        lblJudul = new javax.swing.JLabel();
        btnLogin = new javax.swing.JButton();
        panelUtama = new javax.swing.JPanel();
        panelDaftar = new javax.swing.JPanel();
        tabKategori = new javax.swing.JTabbedPane();
        scrollKelas = new javax.swing.JScrollPane();
        wadahKelas = new javax.swing.JPanel();
        scrollMapel = new javax.swing.JScrollPane();
        wadahMapel = new javax.swing.JPanel();
        scrollTekep = new javax.swing.JScrollPane();
        wadahTekep = new javax.swing.JPanel();
        lblPetunjuk = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistem Informasi Akademik");

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblJudul.setText("Sistem Informasi Akademik");

        btnLogin.setText("Login");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelAtasLayout = new javax.swing.GroupLayout(panelAtas);
        panelAtas.setLayout(panelAtasLayout);
        panelAtasLayout.setHorizontalGroup(
            panelAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAtasLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogin)
                .addGap(16, 16, 16))
        );
        panelAtasLayout.setVerticalGroup(
            panelAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAtasLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(panelAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudul)
                    .addComponent(btnLogin))
                .addGap(8, 8, 8))
        );

        getContentPane().add(panelAtas, java.awt.BorderLayout.PAGE_START);

        panelUtama.setPreferredSize(new java.awt.Dimension(960, 560));
        panelUtama.setLayout(new java.awt.CardLayout());

        panelDaftar.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 12, 16));
        panelDaftar.setLayout(new java.awt.BorderLayout(0, 6));

        wadahKelas.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        wadahKelas.setLayout(new java.awt.BorderLayout());
        scrollKelas.setViewportView(wadahKelas);

        tabKategori.addTab("Kelas", scrollKelas);

        wadahMapel.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        wadahMapel.setLayout(new java.awt.BorderLayout());
        scrollMapel.setViewportView(wadahMapel);

        tabKategori.addTab("Mata Pelajaran", scrollMapel);

        wadahTekep.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        wadahTekep.setLayout(new java.awt.BorderLayout());
        scrollTekep.setViewportView(wadahTekep);

        tabKategori.addTab("Tenaga Kependidikan", scrollTekep);

        panelDaftar.add(tabKategori, java.awt.BorderLayout.CENTER);

        lblPetunjuk.setText("Informasi umum sekolah. Login untuk mengelola atau melihat data akademik.");
        panelDaftar.add(lblPetunjuk, java.awt.BorderLayout.PAGE_END);

        panelUtama.add(panelDaftar, "daftar");

        getContentPane().add(panelUtama, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        tampilkanLogin();
    }//GEN-LAST:event_btnLoginActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> new FormDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblPetunjuk;
    private javax.swing.JPanel panelAtas;
    private javax.swing.JPanel panelDaftar;
    private javax.swing.JPanel panelUtama;
    private javax.swing.JScrollPane scrollKelas;
    private javax.swing.JScrollPane scrollMapel;
    private javax.swing.JScrollPane scrollTekep;
    private javax.swing.JTabbedPane tabKategori;
    private javax.swing.JPanel wadahKelas;
    private javax.swing.JPanel wadahMapel;
    private javax.swing.JPanel wadahTekep;
    // End of variables declaration//GEN-END:variables
}
