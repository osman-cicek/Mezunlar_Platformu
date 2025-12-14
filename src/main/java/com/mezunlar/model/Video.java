package com.mezunlar.model;

import java.sql.Timestamp;

/**
 * Video Model Sınıfı
 * Veritabanındaki 'videos' tablosunu temsil eder
 */
public class Video {
    
    private int videoId;
    private int userId;
    private String title;
    private String description;
    private String youtubeUrl;
    private String youtubeVideoId;
    private Timestamp uploadDate;
    private int viewCount;
    
    // İlişkili User bilgisi
    private String userName;
    private String userPhoto;

    // Boş Constructor
    public Video() {
    }

    // Parametreli Constructor
    public Video(int userId, String title, String description, String youtubeUrl) {
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.youtubeUrl = youtubeUrl;
        this.youtubeVideoId = extractYoutubeVideoId(youtubeUrl);
    }

    // YouTube URL'den video ID çıkarma
    private String extractYoutubeVideoId(String url) {
        if (url == null || url.isEmpty()) {
            return "";
        }
        
        // https://www.youtube.com/watch?v=VIDEO_ID
        if (url.contains("watch?v=")) {
            int startIndex = url.indexOf("watch?v=") + 8;
            int endIndex = url.indexOf("&", startIndex);
            if (endIndex == -1) {
                return url.substring(startIndex);
            } else {
                return url.substring(startIndex, endIndex);
            }
        }
        
        // https://youtu.be/VIDEO_ID
        if (url.contains("youtu.be/")) {
            int startIndex = url.indexOf("youtu.be/") + 9;
            return url.substring(startIndex);
        }
        
        return "";
    }

    // Getter ve Setter metodları
    
    public int getVideoId() {
        return videoId;
    }

    public void setVideoId(int videoId) {
        this.videoId = videoId;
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

    public String getYoutubeUrl() {
        return youtubeUrl;
    }

    public void setYoutubeUrl(String youtubeUrl) {
        this.youtubeUrl = youtubeUrl;
        this.youtubeVideoId = extractYoutubeVideoId(youtubeUrl);
    }

    public String getYoutubeVideoId() {
        return youtubeVideoId;
    }

    public void setYoutubeVideoId(String youtubeVideoId) {
        this.youtubeVideoId = youtubeVideoId;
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
        return "Video{" +
                "videoId=" + videoId +
                ", userId=" + userId +
                ", title='" + title + '\'' +
                ", youtubeVideoId='" + youtubeVideoId + '\'' +
                '}';
    }
}


