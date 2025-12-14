# 🎓 Üniversite Mezunlar Platformu

**JSP + Java Servlet + PostgreSQL** ile geliştirilmiş tam özellikli bir web uygulaması.

---

## 📋 İçindekiler

- [Proje Hakkında](#proje-hakkında)
- [Özellikler](#özellikler)
- [Teknolojiler](#teknolojiler)
- [Kurulum](#kurulum)
- [Veritabanı Kurulumu](#veritabanı-kurulumu)
- [Çalıştırma](#çalıştırma)
- [Proje Yapısı](#proje-yapısı)
- [Sayfalar](#sayfalar)
- [Admin İşlemleri](#admin-işlemleri)
- [Test Hesapları](#test-hesapları)
- [Ekran Görüntüleri](#ekran-görüntüleri)

---

## 🎯 Proje Hakkında

Bu proje, üniversite mezunlarının birbirleriyle bağlantıda kalabileceği, anılarını paylaşabileceği ve iletişim kurabileceği bir sosyal platform uygulamasıdır.

**Amaç:** JSP, Servlet ve PostgreSQL teknolojilerini öğrenmek ve tam özellikli bir web uygulaması geliştirmek.

---

## ✨ Özellikler

### Kullanıcı İşlemleri
- ✅ Kullanıcı kaydı (Email, şifre, profil fotoğrafı, hobiler vb.)
- ✅ Giriş / Çıkış (Session yönetimi)
- ✅ Profil görüntüleme ve düzenleme
- ✅ Profil fotoğrafı yükleme

### Forum
- ✅ Mesaj gönderme
- ✅ Mesaj listeleme (Sayfalama ile)
- ✅ Tarih-saat gösterimi (Sunucu saati → İstemci saati)
- ✅ Admin mesaj silme

### Fotoğraf İşlemleri
- ✅ Fotoğraf yükleme
- ✅ Fotoğraf listeleme (Thumbnail grid)
- ✅ Fotoğraf detay sayfası
- ✅ Image Map ile kişi etiketleme
- ✅ Fotoğraflara yorum yapma
- ✅ Görüntülenme sayacı

### Video İşlemleri
- ✅ YouTube video ekleme
- ✅ Video listeleme
- ✅ YouTube Embed ile video oynatma (Autoplay)
- ✅ Videolara yorum yapma
- ✅ Görüntülenme sayacı

### Diğer Özellikler
- ✅ Tüm mezunları listeleme (Thumbnail görünüm)
- ✅ Kişi profil sayfası ve yorumlar
- ✅ Kim Nerede tablosu (Filtreleme ile)
- ✅ Türkiye haritası (Leaflet.js - Pan & Zoom)
- ✅ Admin paneli (Kullanıcı yönetimi)
- ✅ Responsive tasarım
- ✅ Modern ve kullanıcı dostu arayüz

---

## 🛠 Teknolojiler

### Backend
- **Java 11**
- **JSP (JavaServer Pages)**
- **Java Servlet 4.0**
- **JDBC** (Veritabanı bağlantısı)

### Frontend
- **HTML5**
- **CSS3** (Modern ve responsive tasarım)
- **JavaScript**
- **jQuery 3.6.0**

### Veritabanı
- **PostgreSQL 12+**

### Kütüphaneler & Araçlar
- **Maven** (Dependency management)
- **Apache Tomcat 9** (Web server)
- **JSTL** (JSP Standard Tag Library)
- **Apache Commons FileUpload** (Dosya yükleme)
- **Google Gson** (JSON işlemleri)
- **Leaflet.js** (Harita gösterimi)

---

## 📦 Kurulum

### Gereksinimler

1. **JDK 11+** - [İndir](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html)
2. **Apache Maven 3.6+** - [İndir](https://maven.apache.org/download.cgi)
3. **PostgreSQL 12+** - [İndir](https://www.postgresql.org/download/)
4. **Apache Tomcat 9** - [İndir](https://tomcat.apache.org/download-90.cgi)
5. **IDE** (Eclipse, IntelliJ IDEA veya VS Code önerilir)

### Adım 1: Projeyi Klonlayın

```bash
git clone https://github.com/kullanici/mezunlar-platformu.git
cd mezunlar-platformu
```

### Adım 2: Maven Bağımlılıklarını İndirin

```bash
mvn clean install
```

---

## 🗄️ Veritabanı Kurulumu

### 1. PostgreSQL'i Başlatın

```bash
# Windows
pg_ctl start

# Linux/Mac
sudo service postgresql start
```

### 2. Veritabanını Oluşturun

```bash
psql -U postgres
```

PostgreSQL konsolunda:

```sql
\i database/schema.sql
```

Veya manuel olarak:

```bash
psql -U postgres -f database/schema.sql
```

### 3. Veritabanı Ayarlarını Kontrol Edin

`src/main/java/com/mezunlar/util/DatabaseConnection.java` dosyasındaki bağlantı bilgilerini kontrol edin:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/mezunlar_db";
private static final String USERNAME = "postgres";
private static final String PASSWORD = "postgres";
```

---

## 🚀 Çalıştırma

### Yöntem 1: Maven Tomcat Plugin

```bash
mvn tomcat7:run
```

Tarayıcıda açın: `http://localhost:8080/mezunlar`

### Yöntem 2: WAR Dosyası Oluştur ve Tomcat'e Deploy Et

```bash
mvn clean package
```

Oluşan `target/mezunlar-platformu.war` dosyasını Tomcat'in `webapps` klasörüne kopyalayın.

```bash
# Tomcat'i başlat
cd apache-tomcat-9.x/bin
./startup.sh  # Linux/Mac
startup.bat   # Windows
```

Tarayıcıda açın: `http://localhost:8080/mezunlar-platformu`

### Yöntem 3: IDE ile Çalıştırma

1. **Eclipse / IntelliJ IDEA**'da projeyi açın
2. **Tomcat Server** yapılandırın
3. Projeyi **Run/Debug** edin

---

## 📁 Proje Yapısı

```
mezunlar-platformu/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── mezunlar/
│       │           ├── model/          # Veri sınıfları (User, Message, Photo...)
│       │           ├── dao/            # Veritabanı işlemleri
│       │           ├── servlet/        # Controller katmanı
│       │           └── util/           # Yardımcı sınıflar
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml            # Servlet konfigürasyonu
│           ├── css/
│           │   └── style.css
│           ├── js/
│           │   └── main.js
│           ├── images/
│           ├── uploads/               # Kullanıcı yüklemeleri
│           ├── includes/
│           │   ├── header.jsp
│           │   └── footer.jsp
│           ├── index.jsp
│           ├── login.jsp
│           ├── register.jsp
│           ├── forum.jsp
│           ├── kisiler.jsp
│           ├── kisi.jsp
│           ├── fotolar.jsp
│           ├── fotoGor.jsp
│           ├── videolar.jsp
│           ├── videoGor.jsp
│           ├── kimNerede.jsp
│           ├── harita.jsp
│           └── admin.jsp
│
├── database/
│   └── schema.sql                     # Veritabanı tabloları
│
├── pom.xml                            # Maven bağımlılıkları
└── README.md
```

---

## 📄 Sayfalar

| Sayfa | URL | Açıklama |
|-------|-----|----------|
| Anasayfa | `/index.jsp` | Hoş geldin ekranı ve özellikler |
| Kayıt Ol | `/register.jsp` | Kullanıcı kaydı (Radio, Checkbox, Select, File Upload) |
| Giriş | `/login.jsp` | Kullanıcı girişi (Session oluşturma) |
| Forum | `/forum` | Mesaj ekleme, listeleme, sayfalama |
| Kişiler | `/kisiler` | Tüm mezunlar (Thumbnail grid) |
| Profil | `/kisi?id=X` | Kullanıcı profili ve yorumlar |
| Fotoğraflar | `/fotolar` | Fotoğraf yükleme ve listeleme |
| Fotoğraf Detay | `/fotoGor?id=X` | Fotoğraf, yorumlar, kişi etiketleme |
| Videolar | `/videolar` | YouTube video ekleme ve listeleme |
| Video Detay | `/videoGor?id=X` | YouTube embed, autoplay, yorumlar |
| Kim Nerede | `/kimNerede` | Tablo halinde üye bilgileri |
| Harita | `/harita.jsp` | Türkiye haritası (Pan & Zoom) |
| Admin Panel | `/admin` | Kullanıcı ve mesaj yönetimi |

---

## 👨‍💼 Admin İşlemleri

Admin kullanıcılar:
- ✅ Forum mesajlarını silebilir
- ✅ Normal kullanıcıları admin yapabilir
- ✅ Platform istatistiklerini görüntüleyebilir

Admin paneline erişim: `http://localhost:8080/mezunlar/admin`

---

## 🔑 Test Hesapları

### Admin Hesabı
```
Email: admin@mezunlar.com
Şifre: admin123
```

### Normal Kullanıcı Hesapları
```
Email: ahmet@email.com
Şifre: 123456

Email: ayse@email.com
Şifre: 123456
```

---

## 📸 Ekran Görüntüleri

*(Ekran görüntüleri buraya eklenebilir)*

---

## 🔒 Güvenlik Notları

- Şifreler **MD5** ile hashlenmiştir (Eğitim amaçlı, gerçek projelerde **BCrypt** kullanın)
- SQL Injection'a karşı **PreparedStatement** kullanılmıştır
- Session yönetimi ile yetkilendirme kontrolleri yapılmıştır
- File upload boyut sınırlamaları mevcuttur

---

## 🎓 Öğrenme Hedefleri

Bu proje ile öğrenilenler:
1. ✅ JSP (JavaServer Pages) kullanımı
2. ✅ Java Servlet mimarisi
3. ✅ MVC (Model-View-Controller) pattern
4. ✅ JDBC ile veritabanı işlemleri
5. ✅ DAO (Data Access Object) pattern
6. ✅ Session yönetimi
7. ✅ File upload işlemleri
8. ✅ Form işlemleri (Radio, Checkbox, Select, File)
9. ✅ AJAX kullanımı (jQuery)
10. ✅ Responsive web tasarımı

---

## 📝 Notlar

### Form Elemanları
- **Radio Button:** Cinsiyet seçimi (register.jsp)
- **Checkbox:** Hobi seçimi (register.jsp)
- **Select:** Mezuniyet yılı (register.jsp, kimNerede.jsp)
- **File Upload:** Profil fotoğrafı, fotoğraf yükleme

### Özel Özellikler
- **Session:** Login/Logout yönetimi
- **Tarih-Saat:** Sunucu saati → İstemci saati dönüşümü (JavaScript)
- **Sayfalama:** Forum mesajları için pagination
- **Image Map:** Fotoğraflarda kişi etiketleme
- **YouTube Embed:** Video oynatma (Autoplay)
- **Pan & Zoom:** Leaflet.js ile interaktif harita

---

## 🐛 Bilinen Sorunlar

- [ ] Profil düzenleme sayfası eklenmemiş (ödev olarak eklenebilir)
- [ ] Şifre sıfırlama özelliği yok
- [ ] Email doğrulama yok
- [ ] Gerçek zamanlı bildirimler yok

---

## 🚧 Geliştirme Fikirleri

- [ ] BCrypt ile güvenli şifre hashleme
- [ ] REST API desteği
- [ ] WebSocket ile gerçek zamanlı bildirimler
- [ ] Spring Framework'e geçiş
- [ ] Unit test'ler ekleme
- [ ] Docker konteynerizasyonu
- [ ] CI/CD pipeline kurulumu

---

## 📚 Kaynaklar

- [JSP Documentation](https://docs.oracle.com/javaee/7/tutorial/servlets.htm)
- [Servlet Documentation](https://javaee.github.io/tutorial/servlets.html)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [jQuery Documentation](https://api.jquery.com/)
- [Leaflet.js Documentation](https://leafletjs.com/)

---

## 👨‍💻 Geliştirici

**Öğrenci Projesi**
- JSP + Servlet + PostgreSQL ile geliştirilmiştir
- Eğitim amaçlı hazırlanmıştır

---

## 📄 Lisans

Bu proje eğitim amaçlıdır ve MIT lisansı altındadır.

---

## 🤝 Katkıda Bulunma

1. Fork yapın
2. Feature branch oluşturun (`git checkout -b feature/YeniOzellik`)
3. Commit yapın (`git commit -m 'Yeni özellik eklendi'`)
4. Push yapın (`git push origin feature/YeniOzellik`)
5. Pull Request açın

---

## ❓ Sık Sorulan Sorular

### Tomcat portu zaten kullanımda hatası
`pom.xml` dosyasında portu değiştirin:
```xml
<configuration>
    <port>8081</port>
</configuration>
```

### Veritabanı bağlantı hatası
`DatabaseConnection.java` dosyasındaki bağlantı bilgilerini kontrol edin.

### Upload klasörü oluşturulamıyor
`src/main/webapp/uploads` klasörünün yazma izinleri olduğundan emin olun.

---

## 📧 İletişim

Sorularınız için: `ornek@email.com`

---

**⭐ Projeyi beğendiyseniz yıldız vermeyi unutmayın!**


