<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>500 - Sunucu Hatası</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .error-page {
            text-align: center;
            padding: 100px 20px;
        }
        .error-code {
            font-size: 120px;
            font-weight: bold;
            color: #e74c3c;
            margin: 0;
        }
        .error-message {
            font-size: 24px;
            color: #666;
            margin: 20px 0;
        }
        .error-description {
            font-size: 16px;
            color: #999;
            margin-bottom: 40px;
        }
    </style>
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <div class="error-page">
            <div class="error-code">500</div>
            <div class="error-message">🔧 Sunucu Hatası</div>
            <p class="error-description">
                Bir şeyler yanlış gitti. Lütfen daha sonra tekrar deneyin.
            </p>
            <a href="index.jsp" class="btn btn-primary">🏠 Anasayfaya Dön</a>
            
            <% if (exception != null) { %>
                <div style="margin-top: 40px; text-align: left; background: #f8f9fa; padding: 20px; border-radius: 8px;">
                    <h4>Hata Detayı:</h4>
                    <pre style="color: #e74c3c; overflow-x: auto;"><%= exception.getMessage() %></pre>
                </div>
            <% } %>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


