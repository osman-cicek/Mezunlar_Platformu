package com.mezunlar.dao;

import com.mezunlar.model.Comment;
import com.mezunlar.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * CommentDAO - Yorum Data Access Object
 * Fotoğraf, video ve profil yorumları için kullanılır
 */
public class CommentDAO {
    
    /**
     * Fotoğrafa yorum ekle
     */
    public boolean addPhotoComment(Comment comment) {
        String sql = "INSERT INTO photo_comments (photo_id, user_id, comment_text) VALUES (?, ?, ?)";
        return insertComment(sql, comment);
    }
    
    /**
     * Videoya yorum ekle
     */
    public boolean addVideoComment(Comment comment) {
        String sql = "INSERT INTO video_comments (video_id, user_id, comment_text) VALUES (?, ?, ?)";
        return insertComment(sql, comment);
    }
    
    /**
     * Profile yorum ekle
     */
    public boolean addProfileComment(Comment comment) {
        String sql = "INSERT INTO profile_comments (profile_user_id, commenter_id, comment_text) VALUES (?, ?, ?)";
        return insertComment(sql, comment);
    }
    
    /**
     * Genel yorum ekleme metodu
     */
    private boolean insertComment(String sql, Comment comment) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, comment.getRelatedId());
            pstmt.setInt(2, comment.getUserId());
            pstmt.setString(3, comment.getCommentText());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Fotoğraf yorumlarını getir
     */
    public List<Comment> getPhotoComments(int photoId) {
        String sql = "SELECT pc.comment_id, pc.photo_id as related_id, pc.user_id, pc.comment_text, pc.created_at, " +
                     "u.first_name || ' ' || u.last_name as user_name, u.profile_photo as user_photo " +
                     "FROM photo_comments pc " +
                     "JOIN users u ON pc.user_id = u.user_id " +
                     "WHERE pc.photo_id = ? " +
                     "ORDER BY pc.created_at DESC";
        
        return getComments(sql, photoId);
    }
    
    /**
     * Video yorumlarını getir
     */
    public List<Comment> getVideoComments(int videoId) {
        String sql = "SELECT vc.comment_id, vc.video_id as related_id, vc.user_id, vc.comment_text, vc.created_at, " +
                     "u.first_name || ' ' || u.last_name as user_name, u.profile_photo as user_photo " +
                     "FROM video_comments vc " +
                     "JOIN users u ON vc.user_id = u.user_id " +
                     "WHERE vc.video_id = ? " +
                     "ORDER BY vc.created_at DESC";
        
        return getComments(sql, videoId);
    }
    
    /**
     * Profil yorumlarını getir
     */
    public List<Comment> getProfileComments(int profileUserId) {
        String sql = "SELECT pc.comment_id, pc.profile_user_id as related_id, pc.commenter_id as user_id, " +
                     "pc.comment_text, pc.created_at, " +
                     "u.first_name || ' ' || u.last_name as user_name, u.profile_photo as user_photo " +
                     "FROM profile_comments pc " +
                     "JOIN users u ON pc.commenter_id = u.user_id " +
                     "WHERE pc.profile_user_id = ? " +
                     "ORDER BY pc.created_at DESC";
        
        return getComments(sql, profileUserId);
    }
    
    /**
     * Genel yorum getirme metodu
     */
    private List<Comment> getComments(String sql, int id) {
        List<Comment> comments = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Comment comment = new Comment();
                comment.setCommentId(rs.getInt("comment_id"));
                comment.setRelatedId(rs.getInt("related_id"));
                comment.setUserId(rs.getInt("user_id"));
                comment.setCommentText(rs.getString("comment_text"));
                comment.setCreatedAt(rs.getTimestamp("created_at"));
                comment.setUserName(rs.getString("user_name"));
                comment.setUserPhoto(rs.getString("user_photo"));
                comments.add(comment);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return comments;
    }
}


