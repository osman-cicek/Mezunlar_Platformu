<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Türkiye Haritası - Mezunlar Platformu</title>
    <link rel="stylesheet" href="css/style.css">
    
    <!-- Leaflet CSS (Interactive Map) -->
    <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css" />
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <h1>🗺️ Türkiye Haritası - Mezunların Konumları</h1>
        
        <p>Mezunlarımızın Türkiye'deki dağılımını harita üzerinde görebilirsiniz.</p>
        <p><strong>Pan & Zoom:</strong> Fare ile sürükleyin, scroll ile zoom yapın.</p>
        
        <!-- Harita Konteyneri -->
        <div id="map" style="height: 600px; width: 100%; margin-top: 20px;"></div>
        
        <div class="map-legend">
            <h3>Açıklama</h3>
            <ul>
                <li>🔵 Marker'lar mezunların şehirlerini gösterir</li>
                <li>Mouse ile haritayı hareket ettirebilirsiniz (Pan)</li>
                <li>Scroll veya +/- butonları ile yakınlaştırabilirsiniz (Zoom)</li>
            </ul>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
    
    <!-- Leaflet JS -->
    <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
    
    <script>
        // Türkiye haritası (Pan & Zoom)
        var map = L.map('map').setView([39.0, 35.0], 6); // Türkiye merkez koordinatları
        
        // OpenStreetMap tile layer
        L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
            attribution: '© OpenStreetMap contributors',
            maxZoom: 18,
            minZoom: 5
        }).addTo(map);
        
        // Şehir koordinatları (Örnek veriler)
        var cities = [
            { name: "İstanbul", lat: 41.0082, lon: 28.9784, count: 150 },
            { name: "Ankara", lat: 39.9334, lon: 32.8597, count: 120 },
            { name: "İzmir", lat: 38.4237, lon: 27.1428, count: 90 },
            { name: "Bursa", lat: 40.1885, lon: 29.0610, count: 50 },
            { name: "Antalya", lat: 36.8969, lon: 30.7133, count: 40 },
            { name: "Adana", lat: 37.0000, lon: 35.3213, count: 30 },
            { name: "Konya", lat: 37.8714, lon: 32.4846, count: 25 }
        ];
        
        // Marker'ları ekle
        cities.forEach(function(city) {
            var marker = L.marker([city.lat, city.lon]).addTo(map);
            marker.bindPopup("<b>" + city.name + "</b><br>" + city.count + " mezun");
        });
        
        // Harita kontrolleri
        console.log("Harita yüklendi. Pan (sürükle) ve Zoom (scroll) özellikleri aktif.");
    </script>
</body>
</html>


