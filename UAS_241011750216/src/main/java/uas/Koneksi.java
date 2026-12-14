package uas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    private static final String DB_NAME = "UAS_241011750216"; // ganti: UAS_<NIM lu>
    private static final String HOST    = "localhost";
    private static final String PORT    = "3306";
    private static final String USER    = "root";
    private static final String PASS    = "";

    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}