package com.mezunlar.dao;

import com.mezunlar.model.Video;
import com.mezunlar.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * VideoDAO - Video Data Access Object
 */
public class VideoDAO {
    
    /**
     * Yeni video ekle
     */
    public int insertVideo(Video video) {
        String sql = "INSERT INTO videos (user_id, title, description, youtube_url, youtube_video_id) " +
                     "VALUES (?, ?, ?, ?, ?) RETURNING video_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, video.getUserId());
            pstmt.setString(2, video.getTitle());
            pstmt.setString(3, video.getDescription());
            pstmt.setString(4, video.getYoutubeUrl());
            pstmt.setString(5, video.getYoutubeVideoId());
            
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("video_id");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return -1;
    }
    
    /**
     * Tüm videoları getir
     */
    public List<Video> getAllVideos() {
        List<Video> videos = new ArrayList<>();
        String sql = "SELECT v.*, u.first_name || ' ' || u.last_name as user_name, u.profile_photo as user_photo " +
                     "FROM videos v " +
                     "JOIN users u ON v.user_id = u.user_id " +
                     "ORDER BY v.upload_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                videos.add(extractVideoFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return videos;
    }
    
    /**
     * ID'ye göre video getir
     */
    public Video getVideoById(int videoId) {
        String sql = "SELECT v.*, u.first_name || ' ' || u.last_name as user_name, u.profile_photo as user_photo " +
                     "FROM videos v " +
                     "JOIN users u ON v.user_id = u.user_id " +
                     "WHERE v.video_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, videoId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractVideoFromResultSet(rs);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null;
    }
    
    /**
     * Görüntülenme sayısını artır
     */
    public void incrementViewCount(int videoId) {
        String sql = "UPDATE videos SET view_count = view_count + 1 WHERE video_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, videoId);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * ResultSet'ten Video nesnesi oluştur
     */
    private Video extractVideoFromResultSet(ResultSet rs) throws SQLException {
        Video video = new Video();
        video.setVideoId(rs.getInt("video_id"));
        video.setUserId(rs.getInt("user_id"));
        video.setTitle(rs.getString("title"));
        video.setDescription(rs.getString("description"));
        video.setYoutubeUrl(rs.getString("youtube_url"));
        video.setYoutubeVideoId(rs.getString("youtube_video_id"));
        video.setUploadDate(rs.getTimestamp("upload_date"));
        video.setViewCount(rs.getInt("view_count"));
        video.setUserName(rs.getString("user_name"));
        video.setUserPhoto(rs.getString("user_photo"));
        return video;
    }
}


