<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<header class="header">
    <nav class="navbar">
        <div class="container">
            <a href="index.jsp" class="logo">🎓 Mezunlar Platformu</a>
            
            <ul class="nav-menu">
                <li><a href="index.jsp">Anasayfa</a></li>
                
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <li><a href="forum">Forum</a></li>
                        <li><a href="kisiler">Kişiler</a></li>
                        <li><a href="fotolar">Fotoğraflar</a></li>
                        <li><a href="videolar">Videolar</a></li>
                        <li><a href="kimNerede">Kim Nerede</a></li>
                        
                        <c:if test="${sessionScope.isAdmin}">
                            <li><a href="admin" class="admin-link">⚙️ Admin</a></li>
                        </c:if>
                        
                        <li class="user-info">
                            <span>Hoş geldin, ${sessionScope.userName}!</span>
                        </li>
                        <li><a href="logout" class="btn-logout">Çıkış</a></li>
                    </c:when>
                    <c:otherwise>
                        <li><a href="login.jsp" class="btn-login">Giriş</a></li>
                        <li><a href="register.jsp" class="btn-register">Kayıt Ol</a></li>
                    </c:otherwise>
                </c:choose>
            </ul>
        </div>
    </nav>
</header>


