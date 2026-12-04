package Frame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

public class KartuData extends JPanel {

    private static final Border BORDER_BIASA = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(205, 205, 205)),
            BorderFactory.createEmptyBorder(8, 8, 8, 8));
    private static final Border BORDER_SOROT = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 120, 200), 2),
            BorderFactory.createEmptyBorder(7, 7, 7, 7));

    public KartuData(String nama, String keterangan, String ringkasan, String namaGambar, Runnable aksiKlik) {
        setLayout(new BorderLayout(10, 0));
        setBackground(Color.WHITE);
        setBorder(BORDER_BIASA);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // gambar hanya ditampilkan jika ada (data akademik umumnya tidak punya gambar)
        ImageIcon ikon = muatGambar(namaGambar, 110, 80);
        if (ikon != null) {
            JLabel foto = new JLabel("", SwingConstants.CENTER);
            foto.setPreferredSize(new Dimension(110, 80));
            foto.setBorder(BorderFactory.createLineBorder(new Color(225, 225, 225)));
            foto.setIcon(ikon);
            add(foto, BorderLayout.WEST);
        }

        JPanel teks = new JPanel();
        teks.setOpaque(false);
        teks.setLayout(new BoxLayout(teks, BoxLayout.Y_AXIS));

        JLabel lblNama = new JLabel(nama);
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 15));
        teks.add(lblNama);

        if (!keterangan.isEmpty()) {
            JLabel lblKeterangan = new JLabel(keterangan);
            lblKeterangan.setForeground(new Color(90, 90, 90));
            teks.add(lblKeterangan);
        }
        if (!ringkasan.isEmpty()) {
            JLabel lblRingkasan = new JLabel(potong(ringkasan, 55));
            lblRingkasan.setForeground(Color.GRAY);
            teks.add(lblRingkasan);
        }
        add(teks, BorderLayout.CENTER);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                aksiKlik.run();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                setBorder(BORDER_SOROT);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBorder(BORDER_BIASA);
            }
        });
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension ukuran = super.getPreferredSize();
        return new Dimension(Math.min(ukuran.width, 400), ukuran.height);
    }

    public static ImageIcon muatGambar(String namaFile, int maksLebar, int maksTinggi) {
        if (namaFile == null || namaFile.isEmpty()) {
            return null;
        }
        File file = new File("gambar/" + namaFile);
        if (!file.exists()) {
            return null;
        }
        ImageIcon ikon = new ImageIcon(file.getPath());
        if (ikon.getIconWidth() <= 0) {
            return null;
        }
        double skala = Math.min((double) maksLebar / ikon.getIconWidth(),
                (double) maksTinggi / ikon.getIconHeight());
        Image kecil = ikon.getImage().getScaledInstance(
                Math.max(1, (int) (ikon.getIconWidth() * skala)),
                Math.max(1, (int) (ikon.getIconHeight() * skala)),
                Image.SCALE_SMOOTH);
        return new ImageIcon(kecil);
    }

    private static String potong(String teks, int maks) {
        return teks.length() <= maks ? teks : teks.substring(0, maks) + "...";
    }
}
