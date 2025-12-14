<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${photo.title} - Fotoğraf</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <div class="photo-detail">
            
            <h1>${photo.title}</h1>
            <p class="photo-meta">
                👤 ${photo.userName} | 
                👁️ ${photo.viewCount} görüntülenme
            </p>
            
            <!-- Fotoğraf (Image Map ile kişi etiketleme) -->
            <div class="photo-container" id="photoContainer">
                <img src="${photo.filePath}" alt="${photo.title}" id="mainPhoto">
                
                <!-- Etiketler dinamik olarak JavaScript ile eklenecek -->
                <c:forEach var="tag" items="${tags}">
                    <div class="photo-tag" style="left: ${tag.xCoordinate}%; top: ${tag.yCoordinate}%;">
                        <span>${tag.taggedUserName}</span>
                    </div>
                </c:forEach>
            </div>
            
            <c:if test="${not empty photo.description}">
                <p class="photo-description">${photo.description}</p>
            </c:if>
            
            <!-- Kişi Etiketleme (Basit versiyon) -->
            <div class="tagging-section">
                <p><strong>Fotoğrafta kişi etiketlemek için fotoğrafa tıklayın!</strong></p>
            </div>
            
            <!-- Yorumlar -->
            <div class="photo-comments">
                <h3>Yorumlar (${comments.size()})</h3>
                
                <!-- Yorum Ekleme -->
                <form action="fotoGor" method="post">
                    <input type="hidden" name="action" value="addComment">
                    <input type="hidden" name="photoId" value="${photo.photoId}">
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
    
    <script>
        // Image Map - Kişi etiketleme
        $(document).ready(function() {
            $('#mainPhoto').on('click', function(e) {
                var offset = $(this).offset();
                var x = ((e.pageX - offset.left) / $(this).width() * 100).toFixed(2);
                var y = ((e.pageY - offset.top) / $(this).height() * 100).toFixed(2);
                
                // Basit prompt ile kullanıcı ID al (gerçek uygulamada modal kullanılmalı)
                var userId = prompt('Etiketlenecek kullanıcı ID:');
                
                if (userId) {
                    // AJAX ile etiketi kaydet
                    $.post('fotoGor', {
                        action: 'addTag',
                        photoId: ${photo.photoId},
                        taggedUserId: userId,
                        xCoord: x,
                        yCoord: y
                    }, function(response) {
                        if (response.success) {
                            location.reload();
                        }
                    }, 'json');
                }
            });
        });
    </script>
</body>
</html>


