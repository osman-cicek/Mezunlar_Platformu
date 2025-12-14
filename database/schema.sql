-- ===============================================
-- ÜNİVERSİTE MEZUNLAR PLATFORMU - VERİTABANI
-- PostgreSQL 12+ için
-- ===============================================

-- Varsa veritabanını sil ve yeniden oluştur
DROP DATABASE IF EXISTS mezunlar_db;
CREATE DATABASE mezunlar_db
    WITH ENCODING 'UTF8'
    LC_COLLATE = 'tr_TR.UTF-8'
    LC_CTYPE = 'tr_TR.UTF-8'
    TEMPLATE = template0;

-- Veritabanına bağlan
\c mezunlar_db;

-- ===============================================
-- 1. KULLANICILAR TABLOSU
-- ===============================================
CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    graduation_year INTEGER NOT NULL,
    department VARCHAR(100),
    gender VARCHAR(10), -- Erkek, Kadın, Diğer
    phone VARCHAR(20),
    city VARCHAR(50),
    country VARCHAR(50),
    job_title VARCHAR(100),
    company VARCHAR(100),
    profile_photo VARCHAR(255),
    bio TEXT,
    hobbies TEXT[], -- PostgreSQL array tipi (checkbox için)
    is_admin BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===============================================
-- 2. FORUM MESAJLARI TABLOSU
-- ===============================================
CREATE TABLE forum_messages (
    message_id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_deleted BOOLEAN DEFAULT FALSE
);

-- ===============================================
-- 3. FOTOĞRAFLAR TABLOSU
-- ===============================================
CREATE TABLE photos (
    photo_id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    title VARCHAR(200),
    description TEXT,
    file_path VARCHAR(255) NOT NULL,
    upload_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    view_count INTEGER DEFAULT 0
);

-- ===============================================
-- 4. FOTOĞRAF ÜZERİNDE KİŞİ ETİKETLEME (Image Map)
-- ===============================================
CREATE TABLE photo_tags (
    tag_id SERIAL PRIMARY KEY,
    photo_id INTEGER REFERENCES photos(photo_id) ON DELETE CASCADE,
    tagged_user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    x_coordinate DECIMAL(5,2), -- Yüzde cinsinden (0-100)
    y_coordinate DECIMAL(5,2), -- Yüzde cinsinden (0-100)
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===============================================
-- 5. FOTOĞRAF YORUMLARI
-- ===============================================
CREATE TABLE photo_comments (
    comment_id SERIAL PRIMARY KEY,
    photo_id INTEGER REFERENCES photos(photo_id) ON DELETE CASCADE,
    user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    comment_text TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===============================================
-- 6. VİDEOLAR TABLOSU (YouTube embed)
-- ===============================================
CREATE TABLE videos (
    video_id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    youtube_url VARCHAR(255) NOT NULL,
    youtube_video_id VARCHAR(50), -- Örn: dQw4w9WgXcQ
    upload_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    view_count INTEGER DEFAULT 0
);

-- ===============================================
-- 7. VİDEO YORUMLARI
-- ===============================================
CREATE TABLE video_comments (
    comment_id SERIAL PRIMARY KEY,
    video_id INTEGER REFERENCES videos(video_id) ON DELETE CASCADE,
    user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    comment_text TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===============================================
-- 8. PROFİL YORUMLARI (Kişi sayfası yorumları)
-- ===============================================
CREATE TABLE profile_comments (
    comment_id SERIAL PRIMARY KEY,
    profile_user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE, -- Profil sahibi
    commenter_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,    -- Yorum yapan
    comment_text TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ===============================================
-- 9. SESSION TABLOSU (Opsiyonel - session yönetimi için)
-- ===============================================
CREATE TABLE user_sessions (
    session_id VARCHAR(100) PRIMARY KEY,
    user_id INTEGER REFERENCES users(user_id) ON DELETE CASCADE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP NOT NULL
);

-- ===============================================
-- İNDEXLER (Performans için)
-- ===============================================
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_forum_messages_user ON forum_messages(user_id);
CREATE INDEX idx_forum_messages_created ON forum_messages(created_at DESC);
CREATE INDEX idx_photos_user ON photos(user_id);
CREATE INDEX idx_videos_user ON videos(user_id);
CREATE INDEX idx_photo_comments_photo ON photo_comments(photo_id);
CREATE INDEX idx_video_comments_video ON video_comments(video_id);
CREATE INDEX idx_profile_comments_profile ON profile_comments(profile_user_id);

-- ===============================================
-- ÖRNEK VERİLER (Test için)
-- ===============================================

-- Admin kullanıcı (şifre: admin123)
INSERT INTO users (email, password, first_name, last_name, graduation_year, department, gender, city, country, is_admin, bio)
VALUES ('admin@mezunlar.com', '0192023a7bbd73250516f069df18b500', 'Admin', 'Yönetici', 2020, 'Bilgisayar Mühendisliği', 'Erkek', 'İstanbul', 'Türkiye', TRUE, 'Platform yöneticisi');

-- Normal kullanıcılar (şifre: 123456)
INSERT INTO users (email, password, first_name, last_name, graduation_year, department, gender, city, country, job_title, company, bio, hobbies)
VALUES 
('ahmet@email.com', 'e10adc3949ba59abbe56e057f20f883e', 'Ahmet', 'Yılmaz', 2018, 'Bilgisayar Mühendisliği', 'Erkek', 'Ankara', 'Türkiye', 'Yazılım Geliştirici', 'ABC Teknoloji', 'Yazılım geliştirmeyi seviyorum.', ARRAY['Programlama', 'Müzik', 'Seyahat']),
('ayse@email.com', 'e10adc3949ba59abbe56e057f20f883e', 'Ayşe', 'Kaya', 2019, 'Makine Mühendisliği', 'Kadın', 'İzmir', 'Türkiye', 'Proje Yöneticisi', 'XYZ A.Ş.', 'Proje yönetimi ve inovasyon.', ARRAY['Kitap Okuma', 'Yoga', 'Fotoğrafçılık']),
('mehmet@email.com', 'e10adc3949ba59abbe56e057f20f883e', 'Mehmet', 'Demir', 2017, 'Elektrik-Elektronik Mühendisliği', 'Erkek', 'Bursa', 'Türkiye', 'Elektronik Mühendisi', '123 Elektronik', 'Elektronik tasarım uzmanı.', ARRAY['Elektronik', 'Müzik', 'Spor']),
('zeynep@email.com', 'e10adc3949ba59abbe56e057f20f883e', 'Zeynep', 'Çelik', 2020, 'İşletme', 'Kadın', 'Antalya', 'Türkiye', 'Pazarlama Uzmanı', 'DEF Ajans', 'Dijital pazarlama ve sosyal medya.', ARRAY['Sosyal Medya', 'Seyahat', 'Alışveriş']);

-- Örnek forum mesajları
INSERT INTO forum_messages (user_id, title, content)
VALUES 
(2, 'Merhaba Arkadaşlar!', 'Platformu çok beğendim. Herkese selamlar!'),
(3, 'Yeni İş İlanı', 'Şirketimizde yazılım geliştirici pozisyonu açık. İlgilenenler mesaj atabilir.'),
(4, 'Mezuniyet Yıldönümü Buluşması', '2017 mezunları için bir buluşma organize ediyoruz. Katılmak isteyen var mı?');

-- Örnek profil yorumları
INSERT INTO profile_comments (profile_user_id, commenter_id, comment_text)
VALUES 
(2, 3, 'Ahmet, seninle çalışmak harikaydı! Umarım yolun açık olur.'),
(3, 2, 'Ayşe, yeni işinde başarılar dilerim!');

-- ===============================================
-- AÇIKLAMALAR
-- ===============================================
-- 1. SERIAL: Otomatik artan ID (auto-increment)
-- 2. VARCHAR: Değişken uzunlukta metin
-- 3. TEXT: Sınırsız uzunlukta metin
-- 4. TIMESTAMP: Tarih ve saat
-- 5. BOOLEAN: TRUE/FALSE değer
-- 6. ARRAY: Çoklu değer saklama (checkbox için ideal)
-- 7. REFERENCES: Foreign key (ilişki)
-- 8. ON DELETE CASCADE: Ana kayıt silinince bağlı kayıtlar da silinir
-- 9. DEFAULT: Varsayılan değer
-- 10. INDEX: Sorgulama hızını artırır

-- Şifre hash formatı: MD5 (basit örnek, gerçek projede bcrypt kullanılmalı)
-- admin123 -> 0192023a7bbd73250516f069df18b500
-- 123456 -> e10adc3949ba59abbe56e057f20f883e


