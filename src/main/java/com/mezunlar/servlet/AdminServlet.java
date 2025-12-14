package com.mezunlar.servlet;

import com.mezunlar.dao.ForumMessageDAO;
import com.mezunlar.dao.UserDAO;
import com.mezunlar.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * AdminServlet - Admin işlemleri
 * Kullanıcıyı admin yapma, mesaj silme
 */
public class AdminServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    private ForumMessageDAO messageDAO = new ForumMessageDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Tüm kullanıcıları getir
        List<User> users = userDAO.getAllUsers();
        
        request.setAttribute("users", users);
        request.getRequestDispatcher("admin.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User admin = (User) session.getAttribute("user");
        
        if (admin == null || !admin.isAdmin()) {
            response.sendRedirect("index.jsp");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("makeAdmin".equals(action)) {
            String userIdStr = request.getParameter("userId");
            if (userIdStr != null) {
                try {
                    int userId = Integer.parseInt(userIdStr);
                    userDAO.makeAdmin(userId);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        } else if ("deleteMessage".equals(action)) {
            String messageIdStr = request.getParameter("messageId");
            if (messageIdStr != null) {
                try {
                    int messageId = Integer.parseInt(messageIdStr);
                    messageDAO.deleteMessage(messageId);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        }
        
        response.sendRedirect("admin");
    }
}


