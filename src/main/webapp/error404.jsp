<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true"%>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>404 - Sayfa Bulunamadı</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .error-page {
            text-align: center;
            padding: 100px 20px;
        }
        .error-code {
            font-size: 120px;
            font-weight: bold;
            color: #667eea;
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
            <div class="error-code">404</div>
            <div class="error-message">😞 Sayfa Bulunamadı</div>
            <p class="error-description">
                Aradığınız sayfa mevcut değil veya taşınmış olabilir.
            </p>
            <a href="index.jsp" class="btn btn-primary">🏠 Anasayfaya Dön</a>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


