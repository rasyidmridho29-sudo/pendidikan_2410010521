package Frame;

import javax.swing.JComboBox;

/** Fungsi kecil yang dipakai bersama oleh semua form. */
public class Bantu {

    // item combo berbentuk "id - nama", ambil id-nya saja
    public static String idPilihan(JComboBox<String> combo) {
        Object dipilih = combo.getSelectedItem();
        if (dipilih == null) {
            return "";
        }
        String teks = dipilih.toString();
        int pos = teks.indexOf(" - ");
        return pos < 0 ? teks : teks.substring(0, pos);
    }

    public static void pilihId(JComboBox<String> combo, String id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if (item.equals(id) || item.startsWith(id + " - ")) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    // pilih item berdasarkan teks, jika belum ada ditambahkan dulu
    public static void pilihTeks(JComboBox<String> combo, String teks) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).equalsIgnoreCase(teks)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
        if (!teks.isEmpty()) {
            combo.addItem(teks);
            combo.setSelectedItem(teks);
        }
    }

    public static boolean tanggalValid(String teks) {
        if (!teks.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }
        try {
            java.time.LocalDate.parse(teks);
            return true;
        } catch (java.time.format.DateTimeParseException e) {
            return false;
        }
    }

    public static boolean angka0sampai100(String teks) {
        try {
            double d = Double.parseDouble(teks.replace(',', '.'));
            return d >= 0 && d <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
