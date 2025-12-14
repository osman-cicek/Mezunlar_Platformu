<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Videolar - Mezunlar Platformu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <h1>🎥 Videolar</h1>
        
        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>
        
        <!-- Video Ekleme Formu -->
        <div class="upload-form">
            <h3>Yeni Video Ekle</h3>
            <form action="videolar" method="post">
                <div class="form-group">
                    <input type="text" name="title" placeholder="Başlık" required>
                </div>
                <div class="form-group">
                    <textarea name="description" rows="2" placeholder="Açıklama..."></textarea>
                </div>
                <div class="form-group">
                    <input type="url" name="youtubeUrl" 
                           placeholder="YouTube URL (örn: https://www.youtube.com/watch?v=...)" 
                           required>
                </div>
                <button type="submit" class="btn btn-primary">Video Ekle</button>
            </form>
        </div>
        
        <!-- Video Listesi -->
        <div class="videos-grid">
            <c:forEach var="video" items="${videos}">
                <div class="video-card">
                    <a href="videoGor?id=${video.videoId}">
                        <!-- YouTube Thumbnail -->
                        <img src="https://img.youtube.com/vi/${video.youtubeVideoId}/hqdefault.jpg" 
                             alt="${video.title}">
                        <div class="video-overlay">
                            <h4>${video.title}</h4>
                            <p>👤 ${video.userName}</p>
                            <p>👁️ ${video.viewCount} görüntülenme</p>
                        </div>
                    </a>
                </div>
            </c:forEach>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


