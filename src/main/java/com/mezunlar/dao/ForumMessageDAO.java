package com.mezunlar.dao;

import com.mezunlar.model.ForumMessage;
import com.mezunlar.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ForumMessageDAO - Forum Mesajları Data Access Object
 */
public class ForumMessageDAO {
    
    /**
     * Yeni forum mesajı ekle
     * @param message ForumMessage nesnesi
     * @return Başarılı ise true
     */
    public boolean insertMessage(ForumMessage message) {
        String sql = "INSERT INTO forum_messages (user_id, title, content) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, message.getUserId());
            pstmt.setString(2, message.getTitle());
            pstmt.setString(3, message.getContent());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Tüm forum mesajlarını getir (sayfalama ile)
     * @param page Sayfa numarası (1'den başlar)
     * @param pageSize Sayfa başına kayıt sayısı
     * @return ForumMessage listesi
     */
    public List<ForumMessage> getAllMessages(int page, int pageSize) {
        List<ForumMessage> messages = new ArrayList<>();
        int offset = (page - 1) * pageSize;
        
        String sql = "SELECT fm.*, u.first_name || ' ' || u.last_name as user_name, u.profile_photo " +
                     "FROM forum_messages fm " +
                     "JOIN users u ON fm.user_id = u.user_id " +
                     "WHERE fm.is_deleted = false " +
                     "ORDER BY fm.created_at DESC " +
                     "LIMIT ? OFFSET ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, pageSize);
            pstmt.setInt(2, offset);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                messages.add(extractMessageFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return messages;
    }
    
    /**
     * Toplam mesaj sayısı
     * @return Mesaj sayısı
     */
    public int getTotalMessageCount() {
        String sql = "SELECT COUNT(*) FROM forum_messages WHERE is_deleted = false";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return 0;
    }
    
    /**
     * ID'ye göre mesaj getir
     * @param messageId Mesaj ID
     * @return ForumMessage nesnesi veya null
     */
    public ForumMessage getMessageById(int messageId) {
        String sql = "SELECT fm.*, u.first_name || ' ' || u.last_name as user_name, u.profile_photo " +
                     "FROM forum_messages fm " +
                     "JOIN users u ON fm.user_id = u.user_id " +
                     "WHERE fm.message_id = ? AND fm.is_deleted = false";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, messageId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractMessageFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Mesajı sil (soft delete - is_deleted = true)
     * @param messageId Mesaj ID
     * @return Başarılı ise true
     */
    public boolean deleteMessage(int messageId) {
        String sql = "UPDATE forum_messages SET is_deleted = true WHERE message_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, messageId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Kullanıcının mesajlarını getir
     * @param userId Kullanıcı ID
     * @return ForumMessage listesi
     */
    public List<ForumMessage> getMessagesByUserId(int userId) {
        List<ForumMessage> messages = new ArrayList<>();
        String sql = "SELECT fm.*, u.first_name || ' ' || u.last_name as user_name, u.profile_photo " +
                     "FROM forum_messages fm " +
                     "JOIN users u ON fm.user_id = u.user_id " +
                     "WHERE fm.user_id = ? AND fm.is_deleted = false " +
                     "ORDER BY fm.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                messages.add(extractMessageFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return messages;
    }
    
    /**
     * ResultSet'ten ForumMessage nesnesi oluştur
     */
    private ForumMessage extractMessageFromResultSet(ResultSet rs) throws SQLException {
        ForumMessage message = new ForumMessage();
        message.setMessageId(rs.getInt("message_id"));
        message.setUserId(rs.getInt("user_id"));
        message.setTitle(rs.getString("title"));
        message.setContent(rs.getString("content"));
        message.setCreatedAt(rs.getTimestamp("created_at"));
        message.setUpdatedAt(rs.getTimestamp("updated_at"));
        message.setDeleted(rs.getBoolean("is_deleted"));
        message.setUserName(rs.getString("user_name"));
        message.setUserPhoto(rs.getString("profile_photo"));
        return message;
    }
}


