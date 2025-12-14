<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Üniversite Mezunlar Platformu - Anasayfa</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <div class="hero-section">
            <h1>🎓 Üniversite Mezunlar Platformu</h1>
            <p>Mezun arkadaşlarınızla bağlantıda kalın, anıları paylaşın!</p>
        </div>
        
        <div class="features">
            <div class="feature-card">
                <h3>👥 Mezunları Keşfet</h3>
                <p>Sınıf arkadaşlarınızı bulun ve iletişime geçin</p>
                <a href="kisiler" class="btn">Mezunları Gör</a>
            </div>
            
            <div class="feature-card">
                <h3>💬 Forum</h3>
                <p>Tartışmalara katılın, deneyimlerinizi paylaşın</p>
                <a href="forum" class="btn">Foruma Git</a>
            </div>
            
            <div class="feature-card">
                <h3>📸 Fotoğraflar</h3>
                <p>Mezuniyet anılarınızı paylaşın</p>
                <a href="fotolar" class="btn">Fotoğrafları Gör</a>
            </div>
            
            <div class="feature-card">
                <h3>🎥 Videolar</h3>
                <p>Anı videolarını izleyin</p>
                <a href="videolar" class="btn">Videoları Gör</a>
            </div>
        </div>
        
        <div class="stats-section">
            <h2>Platform İstatistikleri</h2>
            <div class="stats">
                <div class="stat-item">
                    <span class="stat-number">500+</span>
                    <span class="stat-label">Kayıtlı Mezun</span>
                </div>
                <div class="stat-item">
                    <span class="stat-number">50+</span>
                    <span class="stat-label">Mezuniyet Yılı</span>
                </div>
                <div class="stat-item">
                    <span class="stat-number">1000+</span>
                    <span class="stat-label">Paylaşılan Anı</span>
                </div>
            </div>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


