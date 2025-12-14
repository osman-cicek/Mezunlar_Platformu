<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${profileUser.fullName} - Profil</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <div class="profile-page">
            
            <!-- Profil Bilgileri -->
            <div class="profile-header">
                <div class="profile-photo">
                    <c:choose>
                        <c:when test="${not empty profileUser.profilePhoto}">
                            <img src="${profileUser.profilePhoto}" alt="${profileUser.fullName}">
                        </c:when>
                        <c:otherwise>
                            <div class="default-avatar-large">
                                ${profileUser.firstName.substring(0,1)}${profileUser.lastName.substring(0,1)}
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
                
                <div class="profile-info">
                    <h1>${profileUser.fullName}</h1>
                    <p class="profile-year">🎓 Mezuniyet: ${profileUser.graduationYear}</p>
                    <p class="profile-department">📚 ${profileUser.department}</p>
                    
                    <c:if test="${not empty profileUser.jobTitle}">
                        <p class="profile-job">💼 ${profileUser.jobTitle} 
                            <c:if test="${not empty profileUser.company}">
                                @ ${profileUser.company}
                            </c:if>
                        </p>
                    </c:if>
                    
                    <c:if test="${not empty profileUser.city}">
                        <p class="profile-location">📍 ${profileUser.city}, ${profileUser.country}</p>
                    </c:if>
                    
                    <c:if test="${not empty profileUser.phone}">
                        <p class="profile-phone">📞 ${profileUser.phone}</p>
                    </c:if>
                    
                    <c:if test="${not empty profileUser.email}">
                        <p class="profile-email">✉️ ${profileUser.email}</p>
                    </c:if>
                </div>
            </div>
            
            <!-- Hakkında -->
            <c:if test="${not empty profileUser.bio}">
                <div class="profile-section">
                    <h3>Hakkında</h3>
                    <p>${profileUser.bio}</p>
                </div>
            </c:if>
            
            <!-- Hobiler -->
            <c:if test="${not empty profileUser.hobbies}">
                <div class="profile-section">
                    <h3>Hobiler</h3>
                    <div class="hobbies-tags">
                        <c:forEach var="hobby" items="${profileUser.hobbies}">
                            <span class="hobby-tag">${hobby}</span>
                        </c:forEach>
                    </div>
                </div>
            </c:if>
            
            <!-- Yorumlar -->
            <div class="profile-comments">
                <h3>Yorumlar (${comments.size()})</h3>
                
                <!-- Yorum Ekleme Formu -->
                <div class="comment-form">
                    <form action="kisi" method="post">
                        <input type="hidden" name="profileUserId" value="${profileUser.userId}">
                        <textarea name="commentText" rows="3" placeholder="Yorum yaz..." required></textarea>
                        <button type="submit" class="btn btn-primary">Yorum Ekle</button>
                    </form>
                </div>
                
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


