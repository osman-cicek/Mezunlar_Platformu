package com.mezunlar.servlet;

import com.mezunlar.dao.UserDAO;
import com.mezunlar.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * LoginServlet - Kullanıcı giriş işlemleri
 */
public class LoginServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Form verilerini al
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // Validation (Doğrulama)
        if (email == null || email.trim().isEmpty() || 
            password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Email ve şifre boş olamaz!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }
        
        // Veritabanında kullanıcıyı bul
        User user = userDAO.getUserByEmailAndPassword(email, password);
        
        if (user != null) {
            // Login başarılı - Session oluştur
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("userName", user.getFullName());
            session.setAttribute("isAdmin", user.isAdmin());
            
            // Anasayfaya yönlendir
            response.sendRedirect("index.jsp");
        } else {
            // Login başarısız
            request.setAttribute("error", "Email veya şifre hatalı!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // GET isteğinde login sayfasına yönlendir
        response.sendRedirect("login.jsp");
    }
}


