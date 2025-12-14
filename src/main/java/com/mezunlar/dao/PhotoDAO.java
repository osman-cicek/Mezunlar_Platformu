package com.mezunlar.dao;

import com.mezunlar.model.Photo;
import com.mezunlar.model.PhotoTag;
import com.mezunlar.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * PhotoDAO - Fotoğraf Data Access Object
 */
public class PhotoDAO {
    
    /**
     * Yeni fotoğraf ekle
     */
    public int insertPhoto(Photo photo) {
        String sql = "INSERT INTO photos (user_id, title, description, file_path) VALUES (?, ?, ?, ?) RETURNING photo_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, photo.getUserId());
            pstmt.setString(2, photo.getTitle());
            pstmt.setString(3, photo.getDescription());
            pstmt.setString(4, photo.getFilePath());
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("photo_id");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return -1;
    }
    
    /**
     * Tüm fotoğrafları getir
     */
    public List<Photo> getAllPhotos() {
        List<Photo> photos = new ArrayList<>();
        String sql = "SELECT p.*, u.first_name || ' ' || u.last_name as user_name, u.profile_photo as user_photo " +
                     "FROM photos p " +
                     "JOIN users u ON p.user_id = u.user_id " +
                     "ORDER BY p.upload_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                photos.add(extractPhotoFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return photos;
    }
    
    /**
     * ID'ye göre fotoğraf getir
     */
    public Photo getPhotoById(int photoId) {
        String sql = "SELECT p.*, u.first_name || ' ' || u.last_name as user_name, u.profile_photo as user_photo " +
                     "FROM photos p " +
                     "JOIN users u ON p.user_id = u.user_id " +
                     "WHERE p.photo_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, photoId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractPhotoFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Görüntülenme sayısını artır
     */
    public void incrementViewCount(int photoId) {
        String sql = "UPDATE photos SET view_count = view_count + 1 WHERE photo_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, photoId);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Fotoğrafa kişi etiketi ekle
     */
    public boolean addPhotoTag(PhotoTag tag) {
        String sql = "INSERT INTO photo_tags (photo_id, tagged_user_id, x_coordinate, y_coordinate) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, tag.getPhotoId());
            pstmt.setInt(2, tag.getTaggedUserId());
            pstmt.setDouble(3, tag.getxCoordinate());
            pstmt.setDouble(4, tag.getyCoordinate());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Fotoğraftaki tüm etiketleri getir
     */
    public List<PhotoTag> getPhotoTags(int photoId) {
        List<PhotoTag> tags = new ArrayList<>();
        String sql = "SELECT pt.*, u.first_name || ' ' || u.last_name as tagged_user_name " +
                     "FROM photo_tags pt " +
                     "JOIN users u ON pt.tagged_user_id = u.user_id " +
                     "WHERE pt.photo_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, photoId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                PhotoTag tag = new PhotoTag();
                tag.setTagId(rs.getInt("tag_id"));
                tag.setPhotoId(rs.getInt("photo_id"));
                tag.setTaggedUserId(rs.getInt("tagged_user_id"));
                tag.setxCoordinate(rs.getDouble("x_coordinate"));
                tag.setyCoordinate(rs.getDouble("y_coordinate"));
                tag.setCreatedAt(rs.getTimestamp("created_at"));
                tag.setTaggedUserName(rs.getString("tagged_user_name"));
                tags.add(tag);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return tags;
    }
    
    /**
     * ResultSet'ten Photo nesnesi oluştur
     */
    private Photo extractPhotoFromResultSet(ResultSet rs) throws SQLException {
        Photo photo = new Photo();
        photo.setPhotoId(rs.getInt("photo_id"));
        photo.setUserId(rs.getInt("user_id"));
        photo.setTitle(rs.getString("title"));
        photo.setDescription(rs.getString("description"));
        photo.setFilePath(rs.getString("file_path"));
        photo.setUploadDate(rs.getTimestamp("upload_date"));
        photo.setViewCount(rs.getInt("view_count"));
        photo.setUserName(rs.getString("user_name"));
        photo.setUserPhoto(rs.getString("user_photo"));
        return photo;
    }
}


