package com.mezunlar.servlet;

import com.mezunlar.dao.UserDAO;
import com.mezunlar.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * KisilerServlet - Tüm öğrencileri thumbnail görünümde listeler
 */
public class KisilerServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Tüm kullanıcıları getir
        List<User> users = userDAO.getAllUsers();
        
        // JSP'ye gönder
        request.setAttribute("users", users);
        request.getRequestDispatcher("kisiler.jsp").forward(request, response);
    }
}


