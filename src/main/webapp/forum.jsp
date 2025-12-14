<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Forum - Mezunlar Platformu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <h1>💬 Forum</h1>
        
        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>
        
        <!-- Yeni Mesaj Formu -->
        <div class="forum-post-form">
            <h3>Yeni Mesaj Ekle</h3>
            <form action="forum" method="post">
                <input type="hidden" name="action" value="add">
                
                <div class="form-group">
                    <input type="text" name="title" placeholder="Başlık" required>
                </div>
                
                <div class="form-group">
                    <textarea name="content" rows="4" placeholder="Mesajınız..." required></textarea>
                </div>
                
                <button type="submit" class="btn btn-primary">Mesaj Gönder</button>
            </form>
        </div>
        
        <!-- Mesaj Listesi -->
        <div class="forum-messages">
            <h3>Mesajlar (${totalMessages} mesaj)</h3>
            
            <c:forEach var="message" items="${messages}">
                <div class="forum-message">
                    <div class="message-header">
                        <h4>${message.title}</h4>
                        <span class="message-date">
                            <!-- Sunucu saatini göster -->
                            <fmt:formatDate value="${message.createdAt}" pattern="dd.MM.yyyy HH:mm" />
                        </span>
                    </div>
                    
                    <div class="message-body">
                        <p>${message.content}</p>
                    </div>
                    
                    <div class="message-footer">
                        <span class="message-author">👤 ${message.userName}</span>
                        
                        <!-- Admin silme butonu -->
                        <c:if test="${sessionScope.isAdmin}">
                            <form action="forum" method="post" style="display: inline;">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="messageId" value="${message.messageId}">
                                <button type="submit" class="btn btn-delete" 
                                        onclick="return confirm('Bu mesajı silmek istediğinize emin misiniz?')">
                                    🗑️ Sil
                                </button>
                            </form>
                        </c:if>
                    </div>
                </div>
            </c:forEach>
        </div>
        
        <!-- Sayfalama (Pagination) -->
        <div class="pagination">
            <c:if test="${currentPage > 1}">
                <a href="forum?page=${currentPage - 1}" class="btn">« Önceki</a>
            </c:if>
            
            <span>Sayfa ${currentPage} / ${totalPages}</span>
            
            <c:if test="${currentPage < totalPages}">
                <a href="forum?page=${currentPage + 1}" class="btn">Sonraki »</a>
            </c:if>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
    
    <script>
        // Sunucu saatini istemci saatine çevir (JavaScript)
        $(document).ready(function() {
            $('.message-date').each(function() {
                var serverTime = $(this).text().trim();
                // Basit örnek - gerçek uygulamada moment.js kullanılabilir
                // Bu kısım opsiyonel - JSP formatDate zaten gösteriyor
            });
        });
    </script>
</body>
</html>


