package com.mezunlar.util;

import org.apache.commons.codec.digest.DigestUtils;

/**
 * PasswordUtil - Şifre İşlemleri Yardımcı Sınıfı
 * Şifreleri MD5 hash'leyerek güvenli hale getirir
 * NOT: Gerçek projelerde BCrypt kullanılmalı, MD5 öğrenci projesi için basit örnek
 */
public class PasswordUtil {
    
    /**
     * Şifreyi MD5 hash'le
     * @param plainPassword Düz metin şifre
     * @return Hash'lenmiş şifre
     */
    public static String hashPassword(String plainPassword) {
        return DigestUtils.md5Hex(plainPassword);
    }
    
    /**
     * Şifre doğrulama
     * @param plainPassword Kullanıcının girdiği şifre
     * @param hashedPassword Veritabanındaki hash'lenmiş şifre
     * @return true/false
     */
    public static boolean verifyPassword(String plainPassword, String hashedPassword) {
        String hashedInput = hashPassword(plainPassword);
        return hashedInput.equals(hashedPassword);
    }
    
    /**
     * Test metodu
     */
    public static void main(String[] args) {
        String password = "123456";
        String hashed = hashPassword(password);
        System.out.println("Düz Şifre: " + password);
        System.out.println("Hash'lenmiş: " + hashed);
        System.out.println("Doğrulama: " + verifyPassword(password, hashed));
    }
}


