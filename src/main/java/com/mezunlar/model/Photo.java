package com.mezunlar.model;

import java.sql.Timestamp;

/**
 * Photo (Fotoğraf) Model Sınıfı
 * Veritabanındaki 'photos' tablosunu temsil eder
 */
public class Photo {
    
    private int photoId;
    private int userId;
    private String title;
    private String description;
    private String filePath;
    private Timestamp uploadDate;
    private int viewCount;
    
    // İlişkili User bilgisi
    private String userName;
    private String userPhoto;

    // Boş Constructor
    public Photo() {
    }

    // Parametreli Constructor
    public Photo(int userId, String title, String description, String filePath) {
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.filePath = filePath;
    }

    // Getter ve Setter metodları
    
    public int getPhotoId() {
        return photoId;
    }

    public void setPhotoId(int photoId) {
        this.photoId = photoId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public Timestamp getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(Timestamp uploadDate) {
        this.uploadDate = uploadDate;
    }

    public int getViewCount() {
        return viewCount;
    }

    public void setViewCount(int viewCount) {
        this.viewCount = viewCount;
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
        return "Photo{" +
                "photoId=" + photoId +
                ", userId=" + userId +
                ", title='" + title + '\'' +
                ", filePath='" + filePath + '\'' +
                '}';
    }
}


