<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${video.title} - Video</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <div class="video-detail">
            
            <h1>${video.title}</h1>
            <p class="video-meta">
                👤 ${video.userName} | 
                👁️ ${video.viewCount} görüntülenme
            </p>
            
            <!-- YouTube Embed (Autoplay) -->
            <div class="video-player">
                <iframe width="100%" height="500" 
                        src="https://www.youtube.com/embed/${video.youtubeVideoId}?autoplay=1" 
                        frameborder="0" 
                        allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" 
                        allowfullscreen>
                </iframe>
            </div>
            
            <c:if test="${not empty video.description}">
                <p class="video-description">${video.description}</p>
            </c:if>
            
            <!-- Yorumlar -->
            <div class="video-comments">
                <h3>Yorumlar (${comments.size()})</h3>
                
                <!-- Yorum Ekleme -->
                <form action="videoGor" method="post">
                    <input type="hidden" name="videoId" value="${video.videoId}">
                    <textarea name="commentText" rows="3" placeholder="Yorum yaz..." required></textarea>
                    <button type="submit" class="btn btn-primary">Yorum Ekle</button>
                </form>
                
                <!-- Yorum Listesi -->
                <div class="comments-list">
                    <c:forEach var="comment" items="${comments}">
                        <div class="comment">
                            <div class="comment-header">
                                <strong>${comment.userName}</strong>
                                <span class="comment-date">
                                    <fmt:formatDate value="${comment.createdAt}" pattern="dd.MM.yyyy HH:mm" />
                                </span>
                            </div>
                            <div class="comment-body">
                                <p>${comment.commentText}</p>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </div>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


