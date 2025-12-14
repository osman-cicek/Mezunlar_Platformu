<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fotoğraflar - Mezunlar Platformu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <h1>📸 Fotoğraflar</h1>
        
        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>
        
        <!-- Fotoğraf Yükleme Formu -->
        <div class="upload-form">
            <h3>Yeni Fotoğraf Yükle</h3>
            <form action="fotolar" method="post" enctype="multipart/form-data">
                <div class="form-group">
                    <input type="text" name="title" placeholder="Başlık" required>
                </div>
                <div class="form-group">
                    <textarea name="description" rows="2" placeholder="Açıklama..."></textarea>
                </div>
                <div class="form-group">
                    <input type="file" name="photoFile" accept="image/*" required>
                </div>
                <button type="submit" class="btn btn-primary">Fotoğraf Yükle</button>
            </form>
        </div>
        
        <!-- Fotoğraf Galerisi -->
        <div class="photos-grid">
            <c:forEach var="photo" items="${photos}">
                <div class="photo-card">
                    <a href="fotoGor?id=${photo.photoId}">
                        <img src="${photo.filePath}" alt="${photo.title}">
                        <div class="photo-overlay">
                            <h4>${photo.title}</h4>
                            <p>👤 ${photo.userName}</p>
                            <p>👁️ ${photo.viewCount} görüntülenme</p>
                        </div>
                    </a>
                </div>
            </c:forEach>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


