package com.mezunlar.servlet;

import com.mezunlar.dao.ForumMessageDAO;
import com.mezunlar.model.ForumMessage;
import com.mezunlar.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * ForumServlet - Forum mesajları işlemleri
 * Mesaj ekleme, listeleme, sayfalama
 */
public class ForumServlet extends HttpServlet {
    
    private ForumMessageDAO messageDAO = new ForumMessageDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Sayfalama parametreleri
        int page = 1;
        int pageSize = 10;
        
        String pageParam = request.getParameter("page");
        if (pageParam != null) {
            try {
                page = Integer.parseInt(pageParam);
            } catch (NumberFormatException e) {
                page = 1;
            }
        }
        
        // Mesajları getir
        List<ForumMessage> messages = messageDAO.getAllMessages(page, pageSize);
        int totalMessages = messageDAO.getTotalMessageCount();
        int totalPages = (int) Math.ceil((double) totalMessages / pageSize);
        
        // JSP'ye gönder
        request.setAttribute("messages", messages);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalMessages", totalMessages);
        
        request.getRequestDispatcher("forum.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            addMessage(request, response);
        } else if ("delete".equals(action)) {
            deleteMessage(request, response);
        } else {
            response.sendRedirect("forum");
        }
    }
    
    /**
     * Mesaj ekleme
     */
    private void addMessage(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        
        if (title == null || title.trim().isEmpty() ||
            content == null || content.trim().isEmpty()) {
            request.setAttribute("error", "Başlık ve içerik boş olamaz!");
            doGet(request, response);
            return;
        }
        
        ForumMessage message = new ForumMessage();
        message.setUserId(user.getUserId());
        message.setTitle(title);
        message.setContent(content);
        
        boolean success = messageDAO.insertMessage(message);
        
        if (success) {
            response.sendRedirect("forum");
        } else {
            request.setAttribute("error", "Mesaj eklenirken hata oluştu!");
            doGet(request, response);
        }
    }
    
    /**
     * Mesaj silme (Admin)
     */
    private void deleteMessage(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null || !user.isAdmin()) {
            response.sendRedirect("forum");
            return;
        }
        
        String messageIdStr = request.getParameter("messageId");
        
        if (messageIdStr != null) {
            try {
                int messageId = Integer.parseInt(messageIdStr);
                messageDAO.deleteMessage(messageId);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        
        response.sendRedirect("forum");
    }
}


