<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kişiler - Mezunlar Platformu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <h1>👥 Mezunlar (${users.size()} kişi)</h1>
        
        <!-- Thumbnail Grid -->
        <div class="users-grid">
            <c:forEach var="user" items="${users}">
                <div class="user-card">
                    <a href="kisi?id=${user.userId}">
                        <div class="user-thumbnail">
                            <c:choose>
                                <c:when test="${not empty user.profilePhoto}">
                                    <img src="${user.profilePhoto}" alt="${user.fullName}">
                                </c:when>
                                <c:otherwise>
                                    <div class="default-avatar">
                                        ${user.firstName.substring(0,1)}${user.lastName.substring(0,1)}
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        
                        <div class="user-info">
                            <h3>${user.fullName}</h3>
                            <p class="user-year">${user.graduationYear}</p>
                            <p class="user-department">${user.department}</p>
                            <c:if test="${not empty user.city}">
                                <p class="user-location">📍 ${user.city}</p>
                            </c:if>
                        </div>
                    </a>
                </div>
            </c:forEach>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


