<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kim Nerede - Mezunlar Platformu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <h1>📊 Kim Nerede?</h1>
        
        <!-- Filtreleme -->
        <div class="filter-section">
            <form action="kimNerede" method="get">
                <label for="year">Mezuniyet Yılı:</label>
                <select id="year" name="year" onchange="this.form.submit()">
                    <option value="">Tüm Yıllar</option>
                    <c:forEach var="year" begin="1970" end="2025">
                        <option value="${2025 - year + 1970}" 
                                ${selectedYear eq (2025 - year + 1970) ? 'selected' : ''}>
                            ${2025 - year + 1970}
                        </option>
                    </c:forEach>
                </select>
            </form>
        </div>
        
        <!-- Tablo -->
        <div class="table-container">
            <table class="users-table">
                <thead>
                    <tr>
                        <th>Ad Soyad</th>
                        <th>Mezuniyet Yılı</th>
                        <th>Bölüm</th>
                        <th>Meslek</th>
                        <th>Şirket</th>
                        <th>Şehir</th>
                        <th>Ülke</th>
                        <th>İletişim</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="user" items="${users}">
                        <tr>
                            <td>
                                <a href="kisi?id=${user.userId}">
                                    ${user.fullName}
                                </a>
                            </td>
                            <td>${user.graduationYear}</td>
                            <td>${user.department}</td>
                            <td>${user.jobTitle}</td>
                            <td>${user.company}</td>
                            <td>${user.city}</td>
                            <td>${user.country}</td>
                            <td>
                                <c:if test="${not empty user.email}">
                                    <a href="mailto:${user.email}">✉️</a>
                                </c:if>
                                <c:if test="${not empty user.phone}">
                                    <span title="${user.phone}">📞</span>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
        
        <!-- Özet İstatistikler -->
        <div class="stats-summary">
            <h3>Özet</h3>
            <p>Toplam ${users.size()} mezun görüntüleniyor.</p>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


