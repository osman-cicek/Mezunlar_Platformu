# 🚀 KURULUM REHBERİ - Adım Adım

Bu rehber, hiçbir bilgisi olmayan bir öğrencinin projeyi çalıştırması için detaylı adımları içerir.

---

## 📋 1. GEREKLİ YAZILIMLARI YÜKLE

### 1.1 Java Development Kit (JDK) 11

1. [Oracle JDK 11](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html) adresine git
2. İşletim sistemine uygun sürümü indir (Windows x64)
3. Kurulumu yap
4. Kontrol et:
   ```bash
   java -version
   ```
   Çıktı: `java version "11.x.x"` görmelisin

### 1.2 Apache Maven

1. [Maven İndirme](https://maven.apache.org/download.cgi) sayfasına git
2. `apache-maven-3.x.x-bin.zip` dosyasını indir
3. `C:\Program Files\` altına çıkart
4. Ortam değişkenlerine ekle:
   - `MAVEN_HOME` = `C:\Program Files\apache-maven-3.x.x`
   - `Path` içine ekle: `%MAVEN_HOME%\bin`
5. Kontrol et:
   ```bash
   mvn -version
   ```

### 1.3 PostgreSQL

1. [PostgreSQL İndirme](https://www.postgresql.org/download/windows/) sayfasına git
2. Windows installer'ı indir (PostgreSQL 14 veya 15)
3. Kurulum sırasında:
   - Port: `5432` (varsayılan)
   - Superuser şifresi: `postgres` (kendi şifreni belirle)
4. pgAdmin 4 otomatik yüklenir

### 1.4 Apache Tomcat 9

1. [Tomcat İndirme](https://tomcat.apache.org/download-90.cgi) sayfasına git
2. `apache-tomcat-9.x.xx.zip` indir
3. `C:\Program Files\` altına çıkart

### 1.5 IDE (Opsiyonel ama Önerilen)

**Seçenek 1: Eclipse**
- [Eclipse IDE for Enterprise Java](https://www.eclipse.org/downloads/packages/)

**Seçenek 2: IntelliJ IDEA**
- [IntelliJ IDEA Community Edition](https://www.jetbrains.com/idea/download/)

**Seçenek 3: VS Code**
- [Visual Studio Code](https://code.visualstudio.com/)
- Extension Pack for Java eklentisini yükle

---

## 📂 2. PROJEYİ İNDİR

### Git ile (Önerilen)

```bash
git clone https://github.com/kullanici/mezunlar-platformu.git
cd mezunlar-platformu
```

### ZIP ile

1. GitHub'dan "Code" → "Download ZIP"
2. ZIP'i çıkart
3. Klasöre terminalde gir

---

## 🗄️ 3. VERİTABANINI OLUŞTUR

### 3.1 pgAdmin 4'ü Aç

1. Windows'ta pgAdmin 4'ü çalıştır
2. Sol panelde "Servers" → "PostgreSQL 14" → sağ tık
3. "Connect to Server" tıkla
4. Şifreni gir (`postgres`)

### 3.2 Query Tool'u Aç

1. Sol panelde "PostgreSQL 14" üzerinde sağ tık
2. "Query Tool" seç

### 3.3 SQL Dosyasını Çalıştır

1. Query Tool'da "Open File" ikonu tıkla
2. `database/schema.sql` dosyasını seç
3. "Execute/Refresh" (F5) butonu tıkla
4. Sol panelde "Databases" altında `mezunlar_db` görünmeli

### 3.4 Alternatif: Terminal İle

```bash
psql -U postgres
\i C:/Users/KULLANICI/SAB/database/schema.sql
\q
```

### 3.5 Kontrol Et

```sql
-- pgAdmin Query Tool'da çalıştır
SELECT * FROM users;
```

Örnek kullanıcıları görmelisin (admin@mezunlar.com, ahmet@email.com vb.)

---

## ⚙️ 4. VERİTABANI BAĞLANTISINI AYARLA

1. `src/main/java/com/mezunlar/util/DatabaseConnection.java` dosyasını aç
2. Şu satırları kendi ayarlarına göre değiştir:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/mezunlar_db";
private static final String USERNAME = "postgres";
private static final String PASSWORD = "KENDI_ŞİFRENİ_YAZ";  // <-- BURASI
```

---

## 🔧 5. MAVEN BAĞIMLILIKLORINI İNDİR

Proje klasöründe terminalde:

```bash
mvn clean install
```

Bu işlem:
- Tüm gerekli kütüphaneleri indirir (PostgreSQL driver, Servlet API, JSTL vb.)
- Projeyi derler
- WAR dosyası oluşturur

**İlk çalıştırmada biraz sürebilir (5-10 dakika).**

---

## 🚀 6. PROJEYİ ÇALIŞTIR

### Yöntem 1: Maven ile Hızlı Başlatma (ÖNERİLEN)

```bash
mvn tomcat7:run
```

Tarayıcıda aç: `http://localhost:8080/mezunlar`

**Durdurma:** Terminal'de `Ctrl + C`

### Yöntem 2: WAR Dosyası ile Tomcat Deploy

1. WAR dosyası oluştur:
   ```bash
   mvn clean package
   ```

2. `target/mezunlar-platformu.war` dosyasını kopyala

3. Tomcat'in `webapps` klasörüne yapıştır:
   ```
   C:\Program Files\apache-tomcat-9.x.xx\webapps\
   ```

4. Tomcat'i başlat:
   ```bash
   cd C:\Program Files\apache-tomcat-9.x.xx\bin
   startup.bat
   ```

5. Tarayıcıda aç: `http://localhost:8080/mezunlar-platformu`

**Durdurma:**
```bash
cd C:\Program Files\apache-tomcat-9.x.xx\bin
shutdown.bat
```

### Yöntem 3: Eclipse ile

1. Eclipse'i aç
2. **File** → **Import** → **Existing Maven Projects**
3. Proje klasörünü seç
4. **Window** → **Preferences** → **Server** → **Runtime Environments**
5. **Add** → **Apache Tomcat v9.0** → Tomcat klasörünü göster
6. Projeye sağ tık → **Run As** → **Run on Server**
7. Tomcat seç → **Finish**

### Yöntem 4: IntelliJ IDEA ile

1. IntelliJ'i aç
2. **Open** → Proje klasörünü seç
3. Sağ üstte **Add Configuration** tıkla
4. **+** → **Tomcat Server** → **Local**
5. Tomcat klasörünü göster
6. **Deployment** tab → **+** → **Artifact** → WAR seç
7. **Run** butonu tıkla

---

## ✅ 7. PROJEYE ERİŞ VE TEST ET

### 7.1 Anasayfa

Tarayıcıda: `http://localhost:8080/mezunlar`

Hoş geldin ekranını görmelisin.

### 7.2 Giriş Yap

1. Sağ üstte **Giriş** tıkla
2. Test hesabı:
   ```
   Email: admin@mezunlar.com
   Şifre: admin123
   ```
3. Giriş yap

### 7.3 Özellikleri Test Et

- ✅ **Forum:** Mesaj ekle, listele
- ✅ **Kişiler:** Tüm mezunları gör
- ✅ **Fotoğraflar:** Fotoğraf yükle
- ✅ **Videolar:** YouTube linki ekle
- ✅ **Kim Nerede:** Tablo görünümü
- ✅ **Harita:** Leaflet haritası
- ✅ **Admin Panel:** (admin hesabı ile)

---

## 🐛 8. SIKÇA KARŞILAŞILAN HATALAR

### Hata 1: Port Zaten Kullanımda

```
Address already in use: bind
```

**Çözüm:** Port değiştir

`pom.xml` dosyasında:

```xml
<configuration>
    <port>8081</port>  <!-- 8080 yerine 8081 -->
</configuration>
```

### Hata 2: Veritabanı Bağlantı Hatası

```
Connection refused: connect
```

**Çözümler:**
1. PostgreSQL çalışıyor mu kontrol et:
   ```bash
   pg_ctl status
   ```
2. Şifre doğru mu kontrol et (`DatabaseConnection.java`)
3. Veritabanı oluşturulmuş mu kontrol et (pgAdmin'de bak)

### Hata 3: Maven Bağımlılıkları İndirilmiyor

```
Failed to execute goal
```

**Çözüm:**
1. Maven repository temizle:
   ```bash
   mvn clean
   ```
2. Tekrar indir:
   ```bash
   mvn install -U
   ```

### Hata 4: Uploads Klasörü Bulunamadı

```
FileNotFoundException: uploads
```

**Çözüm:**
Klasör manuel oluştur:
```
src/main/webapp/uploads/
```

### Hata 5: JSP Sayfası Bulunamadı

```
HTTP Status 404
```

**Çözümler:**
1. URL'yi kontrol et (büyük/küçük harf)
2. `web.xml` servlet mapping'leri kontrol et
3. Tomcat'i yeniden başlat

---

## 📊 9. ÖRNEK VERI EKLEME

Örnek veriler `schema.sql` dosyasında zaten mevcut:

- **4 kullanıcı** (1 admin, 3 normal)
- **3 forum mesajı**
- **2 profil yorumu**

Daha fazla veri eklemek için:

1. pgAdmin Query Tool'u aç
2. Şu SQL'i çalıştır:

```sql
INSERT INTO users (email, password, first_name, last_name, graduation_year, department)
VALUES ('test@email.com', 'e10adc3949ba59abbe56e057f20f883e', 'Test', 'Kullanıcı', 2022, 'Test Bölümü');
```

(Şifre: `123456` - MD5 hash'i)

---

## 🎯 10. SONRAKİ ADIMLAR

Proje çalıştıktan sonra:

1. ✅ Kendi hesabını oluştur (register.jsp)
2. ✅ Profil fotoğrafı yükle
3. ✅ Forum'a mesaj yaz
4. ✅ Fotoğraf paylaş
5. ✅ Video ekle
6. ✅ Admin panelini keşfet

---

## 📚 11. DAHA FAZLA ÖĞRENMEK İÇİN

### JSP & Servlet
- [JSP Tutorial - Oracle](https://docs.oracle.com/javaee/7/tutorial/servlets.htm)
- [Servlet Tutorial](https://www.tutorialspoint.com/servlets/)

### PostgreSQL
- [PostgreSQL Tutorial](https://www.postgresqltutorial.com/)
- [SQL Komutları](https://www.w3schools.com/sql/)

### Maven
- [Maven Getting Started](https://maven.apache.org/guides/getting-started/)

### Git
- [Git Basics](https://git-scm.com/book/tr/v2)

---

## 📧 12. YARDIM AL

Sorun yaşarsan:

1. **Hata mesajını** tam olarak kopyala
2. **Console/Terminal çıktısına** bak
3. **Tomcat logs** klasörüne bak:
   - `logs/catalina.out` (Linux/Mac)
   - `logs/catalina.yyyy-mm-dd.log` (Windows)

---

## ✅ KONTROL LİSTESİ

Kurulum tamamlandığında bu listeyi kontrol et:

- [ ] JDK 11 yüklü (`java -version` çalışıyor)
- [ ] Maven yüklü (`mvn -version` çalışıyor)
- [ ] PostgreSQL yüklü ve çalışıyor
- [ ] `mezunlar_db` veritabanı oluşturuldu
- [ ] `DatabaseConnection.java` ayarları doğru
- [ ] `mvn clean install` başarılı
- [ ] Proje çalışıyor (`http://localhost:8080/mezunlar`)
- [ ] Login başarılı (admin@mezunlar.com)
- [ ] Tüm sayfalar açılıyor

---

**🎉 TEBRİKLER! Projen başarıyla çalışıyor!**

Artık kodları inceleyebilir, değiştirebilir ve öğrenmeye başlayabilirsin!


