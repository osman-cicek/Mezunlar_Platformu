package com.mezunlar.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection - Veritabanı Bağlantı Sınıfı
 * PostgreSQL veritabanına bağlanmak için kullanılır
 * Singleton pattern kullanır (tek örnek)
 */
public class DatabaseConnection {
    
    // Veritabanı bağlantı bilgileri
    private static final String URL = "jdbc:postgresql://localhost:5432/mezunlar_db";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "postgres";
    
    // JDBC Driver'ı yükle (static block - sadece bir kez çalışır)
    static {
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("PostgreSQL JDBC Driver yüklendi.");
        } catch (ClassNotFoundException e) {
            System.err.println("PostgreSQL JDBC Driver bulunamadı!");
            e.printStackTrace();
        }
    }
    
    /**
     * Veritabanı bağlantısı al
     * @return Connection nesnesi
     * @throws SQLException
     */
    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        System.out.println("Veritabanı bağlantısı başarılı!");
        return conn;
    }
    
    /**
     * Bağlantıyı kapat
     * @param conn Connection nesnesi
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Veritabanı bağlantısı kapatıldı.");
            } catch (SQLException e) {
                System.err.println("Bağlantı kapatılırken hata oluştu!");
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Bağlantıyı test et
     * @return true/false
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Bağlantı testi başarısız!");
            e.printStackTrace();
            return false;
        }
    }
}


