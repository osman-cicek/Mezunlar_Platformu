package com.mezunlar.model;

import java.sql.Timestamp;

/**
 * Comment (Yorum) Model Sınıfı
 * Fotoğraf, video ve profil yorumları için kullanılır
 */
public class Comment {
    
    private int commentId;
    private int relatedId; // photo_id, video_id veya profile_user_id
    private int userId; // Yorum yapan kullanıcı
    private String commentText;
    private Timestamp createdAt;
    
    // İlişkili User bilgisi
    private String userName;
    private String userPhoto;

    // Boş Constructor
    public Comment() {
    }

    // Parametreli Constructor
    public Comment(int relatedId, int userId, String commentText) {
        this.relatedId = relatedId;
        this.userId = userId;
        this.commentText = commentText;
    }

    // Getter ve Setter metodları
    
    public int getCommentId() {
        return commentId;
    }

    public void setCommentId(int commentId) {
        this.commentId = commentId;
    }

    public int getRelatedId() {
        return relatedId;
    }

    public void setRelatedId(int relatedId) {
        this.relatedId = relatedId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserPhoto() {
        return userPhoto;
    }

    public void setUserPhoto(String userPhoto) {
        this.userPhoto = userPhoto;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "commentId=" + commentId +
                ", relatedId=" + relatedId +
                ", userId=" + userId +
                ", commentText='" + commentText + '\'' +
                '}';
    }
}


