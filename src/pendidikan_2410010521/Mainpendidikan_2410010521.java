/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pendidikan_2410010521;

import CRUD.loginCrud;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Uji koneksi database lewat console. Untuk membuka aplikasi, jalankan Frame/FormDashboard.java
 * (Run Project juga langsung membuka FormDashboard).
 */
public class Mainpendidikan_2410010521 {
    public static void main(String[] args) throws SQLException {
        loginCrud crud = new loginCrud();

        System.out.println(crud.duplicateKey("kelas", "id_kelas", "1"));
        System.out.println(crud.duplicateKey("kelas", "id_kelas", "9999"));

        Statement stmt = crud.getKoneksi().createStatement();
        ResultSet hasil = stmt.executeQuery("select * from kelas");
        while (hasil.next()) {
            System.out.println(hasil.getInt("id_kelas") + "  "
                    + hasil.getString("nama_kelas"));
        }
        hasil.close();
        stmt.close();

        crud.tutupKoneksi();
    }

}
