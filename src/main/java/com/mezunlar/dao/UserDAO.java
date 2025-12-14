package com.mezunlar.dao;

import com.mezunlar.model.User;
import com.mezunlar.util.DatabaseConnection;
import com.mezunlar.util.PasswordUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * UserDAO - User Data Access Object
 * Kullanıcı veritabanı işlemleri için
 */
public class UserDAO {
    
    /**
     * Yeni kullanıcı kaydet
     * @param user User nesnesi
     * @return Başarılı ise true
     */
    public boolean insertUser(User user) {
        String sql = "INSERT INTO users (email, password, first_name, last_name, graduation_year, " +
                     "department, gender, phone, city, country, job_title, company, profile_photo, bio, hobbies) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Parametreleri set et
            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, PasswordUtil.hashPassword(user.getPassword())); // Şifreyi hash'le
            pstmt.setString(3, user.getFirstName());
            pstmt.setString(4, user.getLastName());
            pstmt.setInt(5, user.getGraduationYear());
            pstmt.setString(6, user.getDepartment());
            pstmt.setString(7, user.getGender());
            pstmt.setString(8, user.getPhone());
            pstmt.setString(9, user.getCity());
            pstmt.setString(10, user.getCountry());
            pstmt.setString(11, user.getJobTitle());
            pstmt.setString(12, user.getCompany());
            pstmt.setString(13, user.getProfilePhoto());
            pstmt.setString(14, user.getBio());
            
            // Hobbies array'ini PostgreSQL array'ine çevir
            if (user.getHobbies() != null && !user.getHobbies().isEmpty()) {
                Array hobbiesArray = conn.createArrayOf("VARCHAR", user.getHobbies().toArray());
                pstmt.setArray(15, hobbiesArray);
            } else {
                pstmt.setArray(15, null);
            }
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Email ve şifre ile kullanıcı bul (Login)
     * @param email Email
     * @param password Düz metin şifre
     * @return User nesnesi veya null
     */
    public User getUserByEmailAndPassword(String email, String password) {
        String sql = "SELECT * FROM users WHERE email = ? AND is_active = true";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String hashedPassword = rs.getString("password");
                
                // Şifre doğrulama
                if (PasswordUtil.verifyPassword(password, hashedPassword)) {
                    return extractUserFromResultSet(rs);
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * ID'ye göre kullanıcı bul
     * @param userId Kullanıcı ID
     * @return User nesnesi veya null
     */
    public User getUserById(int userId) {
        String sql = "SELECT * FROM users WHERE user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractUserFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Tüm kullanıcıları getir
     * @return User listesi
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE is_active = true ORDER BY created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return users;
    }
    
    /**
     * Mezuniyet yılına göre kullanıcıları getir
     * @param year Mezuniyet yılı
     * @return User listesi
     */
    public List<User> getUsersByGraduationYear(int year) {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users WHERE graduation_year = ? AND is_active = true ORDER BY last_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, year);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                users.add(extractUserFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return users;
    }
    
    /**
     * Kullanıcıyı güncelle
     * @param user User nesnesi
     * @return Başarılı ise true
     */
    public boolean updateUser(User user) {
        String sql = "UPDATE users SET first_name = ?, last_name = ?, department = ?, " +
                     "gender = ?, phone = ?, city = ?, country = ?, job_title = ?, company = ?, " +
                     "profile_photo = ?, bio = ?, hobbies = ?, updated_at = CURRENT_TIMESTAMP " +
                     "WHERE user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getFirstName());
            pstmt.setString(2, user.getLastName());
            pstmt.setString(3, user.getDepartment());
            pstmt.setString(4, user.getGender());
            pstmt.setString(5, user.getPhone());
            pstmt.setString(6, user.getCity());
            pstmt.setString(7, user.getCountry());
            pstmt.setString(8, user.getJobTitle());
            pstmt.setString(9, user.getCompany());
            pstmt.setString(10, user.getProfilePhoto());
            pstmt.setString(11, user.getBio());
            
            if (user.getHobbies() != null && !user.getHobbies().isEmpty()) {
                Array hobbiesArray = conn.createArrayOf("VARCHAR", user.getHobbies().toArray());
                pstmt.setArray(12, hobbiesArray);
            } else {
                pstmt.setArray(12, null);
            }
            
            pstmt.setInt(13, user.getUserId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Kullanıcıyı admin yap
     * @param userId Kullanıcı ID
     * @return Başarılı ise true
     */
    public boolean makeAdmin(int userId) {
        String sql = "UPDATE users SET is_admin = true WHERE user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Email kontrolü (kayıt sırasında)
     * @param email Email
     * @return Varsa true
     */
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
    
    /**
     * ResultSet'ten User nesnesi oluştur
     * @param rs ResultSet
     * @return User nesnesi
     * @throws SQLException
     */
    private User extractUserFromResultSet(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt("user_id"));
        user.setEmail(rs.getString("email"));
        user.setPassword(rs.getString("password"));
        user.setFirstName(rs.getString("first_name"));
        user.setLastName(rs.getString("last_name"));
        user.setGraduationYear(rs.getInt("graduation_year"));
        user.setDepartment(rs.getString("department"));
        user.setGender(rs.getString("gender"));
        user.setPhone(rs.getString("phone"));
        user.setCity(rs.getString("city"));
        user.setCountry(rs.getString("country"));
        user.setJobTitle(rs.getString("job_title"));
        user.setCompany(rs.getString("company"));
        user.setProfilePhoto(rs.getString("profile_photo"));
        user.setBio(rs.getString("bio"));
        
        // PostgreSQL array'ini Java List'e çevir
        Array hobbiesArray = rs.getArray("hobbies");
        if (hobbiesArray != null) {
            String[] hobbies = (String[]) hobbiesArray.getArray();
            user.setHobbies(Arrays.asList(hobbies));
        }
        
        user.setAdmin(rs.getBoolean("is_admin"));
        user.setActive(rs.getBoolean("is_active"));
        user.setCreatedAt(rs.getTimestamp("created_at"));
        user.setUpdatedAt(rs.getTimestamp("updated_at"));
        
        return user;
    }
}


