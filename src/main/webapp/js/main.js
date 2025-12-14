/**
 * ÜNİVERSİTE MEZUNLAR PLATFORMU - MAIN.JS
 * jQuery ve vanilla JavaScript kullanımı
 */

$(document).ready(function() {
    console.log("Mezunlar Platformu JavaScript yüklendi!");
    
    // ==========================================
    // 1. SUNUCU SAATİNİ İSTEMCİ SAATİNE ÇEVİRME
    // ==========================================
    
    /**
     * Tarih formatlarını dönüştür
     * JSP'den gelen sunucu saatini kullanıcının yerel saatine çevirir
     */
    function convertServerTimeToLocal() {
        $('.message-date, .comment-date').each(function() {
            var dateText = $(this).text().trim();
            
            // Eğer tarih formatı uygunsa dönüştür
            // Örnek format: "14.12.2025 10:30"
            if (dateText.match(/\d{2}\.\d{2}\.\d{4} \d{2}:\d{2}/)) {
                var parts = dateText.split(' ');
                var dateParts = parts[0].split('.');
                var timeParts = parts[1].split(':');
                
                // Date objesi oluştur (ay 0-11 arası olduğu için -1)
                var serverDate = new Date(
                    parseInt(dateParts[2]),
                    parseInt(dateParts[1]) - 1,
                    parseInt(dateParts[0]),
                    parseInt(timeParts[0]),
                    parseInt(timeParts[1])
                );
                
                // Yerel saat farkını hesapla
                var localDate = new Date(serverDate.toLocaleString());
                
                // Relative time (kaç dakika/saat önce)
                var relativeTime = getRelativeTime(localDate);
                
                $(this).attr('title', dateText); // Orijinal tarihi tooltip olarak göster
                $(this).html(relativeTime);
            }
        });
    }
    
    /**
     * Relative time hesapla (örn: "5 dakika önce")
     */
    function getRelativeTime(date) {
        var now = new Date();
        var diff = Math.floor((now - date) / 1000); // Saniye cinsinden fark
        
        if (diff < 60) {
            return 'Az önce';
        } else if (diff < 3600) {
            var minutes = Math.floor(diff / 60);
            return minutes + ' dakika önce';
        } else if (diff < 86400) {
            var hours = Math.floor(diff / 3600);
            return hours + ' saat önce';
        } else if (diff < 604800) {
            var days = Math.floor(diff / 86400);
            return days + ' gün önce';
        } else {
            return date.toLocaleDateString('tr-TR');
        }
    }
    
    // Sayfa yüklendiğinde tarihleri dönüştür
    convertServerTimeToLocal();
    
    
    // ==========================================
    // 2. FORM VALİDASYONU
    // ==========================================
    
    /**
     * Kayıt formunda şifre kontrolü
     */
    $('form[action="register"]').on('submit', function(e) {
        var password = $('#password').val();
        var confirmPassword = $('#confirmPassword').val();
        
        if (password !== confirmPassword) {
            e.preventDefault();
            alert('Şifreler eşleşmiyor!');
            $('#confirmPassword').focus();
            return false;
        }
        
        if (password.length < 6) {
            e.preventDefault();
            alert('Şifre en az 6 karakter olmalıdır!');
            $('#password').focus();
            return false;
        }
    });
    
    
    // ==========================================
    // 3. AJAX YORUM EKLEME (Opsiyonel)
    // ==========================================
    
    /**
     * AJAX ile yorum ekleme (sayfa yenilenmeden)
     * Not: Şu an form submit kullanıyoruz, bu opsiyonel
     */
    $('.comment-form-ajax').on('submit', function(e) {
        e.preventDefault();
        
        var form = $(this);
        var formData = form.serialize();
        
        $.post(form.attr('action'), formData, function(response) {
            if (response.success) {
                // Yorumu listeye ekle
                $('.comments-list').prepend(response.commentHtml);
                form.find('textarea').val('');
                alert('Yorum eklendi!');
            } else {
                alert('Hata: ' + response.message);
            }
        }, 'json').fail(function() {
            alert('Bir hata oluştu!');
        });
    });
    
    
    // ==========================================
    // 4. FOTOĞRAF ÖNİZLEME
    // ==========================================
    
    /**
     * Dosya seçildiğinde önizleme göster
     */
    $('input[type="file"]').on('change', function() {
        var input = this;
        var preview = $(input).siblings('.file-preview');
        
        if (input.files && input.files[0]) {
            var reader = new FileReader();
            
            reader.onload = function(e) {
                if (!preview.length) {
                    preview = $('<img class="file-preview" style="max-width: 200px; margin-top: 10px;">');
                    $(input).after(preview);
                }
                preview.attr('src', e.target.result);
            };
            
            reader.readAsDataURL(input.files[0]);
        }
    });
    
    
    // ==========================================
    // 5. SMOOTH SCROLL
    // ==========================================
    
    /**
     * Anchor linklerde yumuşak kaydırma
     */
    $('a[href^="#"]').on('click', function(e) {
        var target = $(this.getAttribute('href'));
        
        if (target.length) {
            e.preventDefault();
            $('html, body').stop().animate({
                scrollTop: target.offset().top - 80
            }, 800);
        }
    });
    
    
    // ==========================================
    // 6. ONAY DİYALOGLARI
    // ==========================================
    
    /**
     * Silme işlemleri için onay
     */
    $('.btn-delete').on('click', function(e) {
        if (!confirm('Silmek istediğinize emin misiniz?')) {
            e.preventDefault();
            return false;
        }
    });
    
    
    // ==========================================
    // 7. KARAKTER SAYACI (Textarea)
    // ==========================================
    
    /**
     * Textarea'da karakter sayısını göster
     */
    $('textarea').each(function() {
        var maxLength = $(this).attr('maxlength');
        
        if (maxLength) {
            var counter = $('<div class="char-counter" style="text-align: right; font-size: 0.85rem; color: #999;"></div>');
            $(this).after(counter);
            
            $(this).on('input', function() {
                var length = $(this).val().length;
                counter.text(length + ' / ' + maxLength);
                
                if (length > maxLength * 0.9) {
                    counter.css('color', '#e74c3c');
                } else {
                    counter.css('color', '#999');
                }
            });
            
            $(this).trigger('input');
        }
    });
    
    
    // ==========================================
    // 8. LAZY LOADING (Görsel yükleme optimizasyonu)
    // ==========================================
    
    /**
     * Görselleri sayfa scroll edildiğinde yükle
     */
    function lazyLoadImages() {
        $('img[data-src]').each(function() {
            var img = $(this);
            var rect = this.getBoundingClientRect();
            
            if (rect.top < window.innerHeight + 200) {
                img.attr('src', img.attr('data-src'));
                img.removeAttr('data-src');
            }
        });
    }
    
    $(window).on('scroll', lazyLoadImages);
    lazyLoadImages(); // İlk yükleme
    
    
    // ==========================================
    // 9. TOOLTIP
    // ==========================================
    
    /**
     * Title attribute'u olan elemanlara tooltip ekle
     */
    $('[title]').each(function() {
        $(this).attr('data-title', $(this).attr('title'));
        $(this).removeAttr('title');
    });
    
    $('[data-title]').on('mouseenter', function(e) {
        var tooltip = $('<div class="custom-tooltip"></div>');
        tooltip.text($(this).attr('data-title'));
        tooltip.css({
            position: 'absolute',
            background: 'rgba(0,0,0,0.8)',
            color: 'white',
            padding: '5px 10px',
            borderRadius: '5px',
            fontSize: '0.85rem',
            zIndex: 9999,
            pointerEvents: 'none'
        });
        
        $('body').append(tooltip);
        
        var updatePosition = function(e) {
            tooltip.css({
                left: e.pageX + 10,
                top: e.pageY + 10
            });
        };
        
        updatePosition(e);
        $(this).on('mousemove', updatePosition);
        
    }).on('mouseleave', function() {
        $('.custom-tooltip').remove();
        $(this).off('mousemove');
    });
    
    
    // ==========================================
    // 10. RESPONSIVE MENÜ (Mobile)
    // ==========================================
    
    /**
     * Mobil cihazlarda hamburger menü
     */
    var menuToggle = $('<button class="menu-toggle">☰</button>');
    menuToggle.css({
        display: 'none',
        background: 'none',
        border: 'none',
        color: 'white',
        fontSize: '2rem',
        cursor: 'pointer'
    });
    
    $('.navbar .container').prepend(menuToggle);
    
    function checkMobile() {
        if ($(window).width() < 768) {
            menuToggle.show();
        } else {
            menuToggle.hide();
            $('.nav-menu').show();
        }
    }
    
    menuToggle.on('click', function() {
        $('.nav-menu').slideToggle();
    });
    
    $(window).on('resize', checkMobile);
    checkMobile();
    
    
    // ==========================================
    // KONSOL MESAJI
    // ==========================================
    
    console.log('%c🎓 Üniversite Mezunlar Platformu', 'font-size: 20px; color: #667eea; font-weight: bold;');
    console.log('%cJSP + Servlet + PostgreSQL', 'font-size: 14px; color: #764ba2;');
    console.log('%cTüm JavaScript özellikleri yüklendi!', 'color: green;');
});


// ==========================================
// VANILLA JAVASCRIPT (jQuery olmadan)
// ==========================================

/**
 * Sayfa yüklendiğinde çalışacak fonksiyonlar
 */
window.addEventListener('DOMContentLoaded', function() {
    
    // Enter tuşu ile form submit
    document.querySelectorAll('input').forEach(function(input) {
        input.addEventListener('keypress', function(e) {
            if (e.key === 'Enter' && this.form) {
                this.form.submit();
            }
        });
    });
    
    // Loading animasyonu
    document.querySelectorAll('form').forEach(function(form) {
        form.addEventListener('submit', function() {
            var submitBtn = this.querySelector('button[type="submit"]');
            if (submitBtn) {
                submitBtn.innerHTML = '⏳ İşleniyor...';
                submitBtn.disabled = true;
            }
        });
    });
    
    console.log('Vanilla JavaScript events yüklendi!');
});


