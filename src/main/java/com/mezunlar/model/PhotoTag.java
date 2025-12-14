package com.mezunlar.model;

import java.sql.Timestamp;

/**
 * PhotoTag (Fotoğraf Etiketi) Model Sınıfı
 * Fotoğraf üzerindeki kişi etiketlemelerini temsil eder (Image Map)
 */
public class PhotoTag {
    
    private int tagId;
    private int photoId;
    private int taggedUserId;
    private double xCoordinate; // Yüzde cinsinden (0-100)
    private double yCoordinate; // Yüzde cinsinden (0-100)
    private Timestamp createdAt;
    
    // İlişkili User bilgisi
    private String taggedUserName;

    // Boş Constructor
    public PhotoTag() {
    }

    // Parametreli Constructor
    public PhotoTag(int photoId, int taggedUserId, double xCoordinate, double yCoordinate) {
        this.photoId = photoId;
        this.taggedUserId = taggedUserId;
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    // Getter ve Setter metodları
    
    public int getTagId() {
        return tagId;
    }

    public void setTagId(int tagId) {
        this.tagId = tagId;
    }

    public int getPhotoId() {
        return photoId;
    }

    public void setPhotoId(int photoId) {
        this.photoId = photoId;
    }

    public int getTaggedUserId() {
        return taggedUserId;
    }

    public void setTaggedUserId(int taggedUserId) {
        this.taggedUserId = taggedUserId;
    }

    public double getxCoordinate() {
        return xCoordinate;
    }

    public void setxCoordinate(double xCoordinate) {
        this.xCoordinate = xCoordinate;
    }

    public double getyCoordinate() {
        return yCoordinate;
    }

    public void setyCoordinate(double yCoordinate) {
        this.yCoordinate = yCoordinate;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public String getTaggedUserName() {
        return taggedUserName;
    }

    public void setTaggedUserName(String taggedUserName) {
        this.taggedUserName = taggedUserName;
    }

    @Override
    public String toString() {
        return "PhotoTag{" +
                "tagId=" + tagId +
                ", photoId=" + photoId +
                ", taggedUserId=" + taggedUserId +
                ", xCoordinate=" + xCoordinate +
                ", yCoordinate=" + yCoordinate +
                '}';
    }
}


