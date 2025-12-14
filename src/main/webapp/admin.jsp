<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Panel - Mezunlar Platformu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <h1>⚙️ Admin Paneli</h1>
        
        <div class="admin-panel">
            
            <!-- Kullanıcı Yönetimi -->
            <div class="admin-section">
                <h2>👥 Kullanıcı Yönetimi</h2>
                
                <table class="admin-table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Ad Soyad</th>
                            <th>Email</th>
                            <th>Admin</th>
                            <th>İşlemler</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="user" items="${users}">
                            <tr>
                                <td>${user.userId}</td>
                                <td>${user.fullName}</td>
                                <td>${user.email}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${user.admin}">
                                            ✅ Admin
                                        </c:when>
                                        <c:otherwise>
                                            ❌ Kullanıcı
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <c:if test="${!user.admin}">
                                        <form action="admin" method="post" style="display: inline;">
                                            <input type="hidden" name="action" value="makeAdmin">
                                            <input type="hidden" name="userId" value="${user.userId}">
                                            <button type="submit" class="btn btn-small"
                                                    onclick="return confirm('Bu kullanıcıyı admin yapmak istediğinize emin misiniz?')">
                                                🔑 Admin Yap
                                            </button>
                                        </form>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
            
            <!-- İstatistikler -->
            <div class="admin-section">
                <h2>📊 Platform İstatistikleri</h2>
                <div class="stats-grid">
                    <div class="stat-card">
                        <h3>${users.size()}</h3>
                        <p>Toplam Kullanıcı</p>
                    </div>
                    <div class="stat-card">
                        <h3>
                            <c:set var="adminCount" value="0"/>
                            <c:forEach var="user" items="${users}">
                                <c:if test="${user.admin}">
                                    <c:set var="adminCount" value="${adminCount + 1}"/>
                                </c:if>
                            </c:forEach>
                            ${adminCount}
                        </h3>
                        <p>Admin Kullanıcı</p>
                    </div>
                </div>
            </div>
            
            <!-- Not -->
            <div class="admin-note">
                <h3>ℹ️ Yönetici Notları</h3>
                <ul>
                    <li>Admin yetkisi verilen kullanıcılar forum mesajlarını silebilir</li>
                    <li>Admin paneline sadece admin kullanıcılar erişebilir</li>
                    <li>Kullanıcı silme işlemi şu an devre dışı (güvenlik için)</li>
                </ul>
            </div>
            
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


