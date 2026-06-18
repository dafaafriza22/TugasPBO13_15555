package tugaspbo13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
        // Memanggil driver secara eksplisit (wajib untuk mac / konektor baru)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver MySQL tidak ditemukan!");
        }
        
        // Menambahkan serverTimezone agar tidak ditolak MySQL
        String url = "jdbc:mysql://127.0.0.1:3306/db_nilai_mhs?serverTimezone=Asia/Jakarta";
        String user = "root";
        String pass = ""; 
        
        return DriverManager.getConnection(url, user, pass);
    }
}