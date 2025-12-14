<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kayıt Ol - Mezunlar Platformu</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <%@ include file="includes/header.jsp" %>
    
    <div class="container">
        <div class="form-container">
            <h2>📝 Kayıt Ol</h2>
            
            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>
            
            <form action="register" method="post" enctype="multipart/form-data" class="form">
                
                <h3>Hesap Bilgileri</h3>
                
                <div class="form-group">
                    <label for="email">Email: *</label>
                    <input type="email" id="email" name="email" required>
                </div>
                
                <div class="form-group">
                    <label for="password">Şifre: *</label>
                    <input type="password" id="password" name="password" required>
                </div>
                
                <div class="form-group">
                    <label for="confirmPassword">Şifre Tekrar: *</label>
                    <input type="password" id="confirmPassword" name="confirmPassword" required>
                </div>
                
                <h3>Kişisel Bilgiler</h3>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="firstName">Ad: *</label>
                        <input type="text" id="firstName" name="firstName" required>
                    </div>
                    
                    <div class="form-group">
                        <label for="lastName">Soyad: *</label>
                        <input type="text" id="lastName" name="lastName" required>
                    </div>
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="graduationYear">Mezuniyet Yılı: * (Select)</label>
                        <select id="graduationYear" name="graduationYear" required>
                            <option value="">Seçiniz</option>
                            <c:forEach var="year" begin="1970" end="2025">
                                <option value="${2025 - year + 1970}">${2025 - year + 1970}</option>
                            </c:forEach>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label for="department">Bölüm:</label>
                        <input type="text" id="department" name="department" 
                               placeholder="Örn: Bilgisayar Mühendisliği">
                    </div>
                </div>
                
                <div class="form-group">
                    <label>Cinsiyet: (Radio Button)</label>
                    <div class="radio-group">
                        <label>
                            <input type="radio" name="gender" value="Erkek" checked> Erkek
                        </label>
                        <label>
                            <input type="radio" name="gender" value="Kadın"> Kadın
                        </label>
                        <label>
                            <input type="radio" name="gender" value="Diğer"> Diğer
                        </label>
                    </div>
                </div>
                
                <div class="form-group">
                    <label for="phone">Telefon:</label>
                    <input type="tel" id="phone" name="phone" placeholder="0555 123 4567">
                </div>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="city">Şehir:</label>
                        <input type="text" id="city" name="city" placeholder="İstanbul">
                    </div>
                    
                    <div class="form-group">
                        <label for="country">Ülke:</label>
                        <input type="text" id="country" name="country" value="Türkiye">
                    </div>
                </div>
                
                <h3>İş Bilgileri</h3>
                
                <div class="form-row">
                    <div class="form-group">
                        <label for="jobTitle">Meslek:</label>
                        <input type="text" id="jobTitle" name="jobTitle" 
                               placeholder="Yazılım Geliştirici">
                    </div>
                    
                    <div class="form-group">
                        <label for="company">Şirket:</label>
                        <input type="text" id="company" name="company" 
                               placeholder="ABC Teknoloji">
                    </div>
                </div>
                
                <div class="form-group">
                    <label>Hobiler: (Checkbox)</label>
                    <div class="checkbox-group">
                        <label>
                            <input type="checkbox" name="hobbies" value="Programlama"> Programlama
                        </label>
                        <label>
                            <input type="checkbox" name="hobbies" value="Müzik"> Müzik
                        </label>
                        <label>
                            <input type="checkbox" name="hobbies" value="Seyahat"> Seyahat
                        </label>
                        <label>
                            <input type="checkbox" name="hobbies" value="Spor"> Spor
                        </label>
                        <label>
                            <input type="checkbox" name="hobbies" value="Kitap Okuma"> Kitap Okuma
                        </label>
                        <label>
                            <input type="checkbox" name="hobbies" value="Fotoğrafçılık"> Fotoğrafçılık
                        </label>
                    </div>
                </div>
                
                <div class="form-group">
                    <label for="bio">Hakkında:</label>
                    <textarea id="bio" name="bio" rows="4" 
                              placeholder="Kendiniz hakkında kısa bilgi..."></textarea>
                </div>
                
                <div class="form-group">
                    <label for="profilePhoto">Profil Fotoğrafı: (File Upload)</label>
                    <input type="file" id="profilePhoto" name="profilePhoto" accept="image/*">
                    <small>Maksimum 5MB, jpg/png formatında</small>
                </div>
                
                <button type="submit" class="btn btn-primary">Kayıt Ol</button>
            </form>
            
            <p class="form-footer">
                Zaten hesabınız var mı? <a href="login.jsp">Giriş yapın</a>
            </p>
        </div>
    </div>
    
    <%@ include file="includes/footer.jsp" %>
</body>
</html>


