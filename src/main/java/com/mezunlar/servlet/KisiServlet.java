package com.mezunlar.servlet;

import com.mezunlar.dao.CommentDAO;
import com.mezunlar.dao.UserDAO;
import com.mezunlar.model.Comment;
import com.mezunlar.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * KisiServlet - Kullanıcı profili ve yorumlar
 */
public class KisiServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    private CommentDAO commentDAO = new CommentDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String userIdStr = request.getParameter("id");
        
        if (userIdStr == null) {
            response.sendRedirect("kisiler");
            return;
        }
        
        try {
            int userId = Integer.parseInt(userIdStr);
            
            // Kullanıcıyı getir
            User user = userDAO.getUserById(userId);
            
            if (user == null) {
                response.sendRedirect("kisiler");
                return;
            }
            
            // Profil yorumlarını getir
            List<Comment> comments = commentDAO.getProfileComments(userId);
            
            // JSP'ye gönder
            request.setAttribute("profileUser", user);
            request.setAttribute("comments", comments);
            request.getRequestDispatcher("kisi.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect("kisiler");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("user");
        
        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String profileUserIdStr = request.getParameter("profileUserId");
        String commentText = request.getParameter("commentText");
        
        if (profileUserIdStr != null && commentText != null && !commentText.trim().isEmpty()) {
            try {
                int profileUserId = Integer.parseInt(profileUserIdStr);
                
                Comment comment = new Comment();
                comment.setRelatedId(profileUserId); // profile_user_id
                comment.setUserId(currentUser.getUserId()); // commenter_id
                comment.setCommentText(commentText);
                
                commentDAO.addProfileComment(comment);
                
                response.sendRedirect("kisi?id=" + profileUserId);
                
            } catch (NumberFormatException e) {
                response.sendRedirect("kisiler");
            }
        } else {
            response.sendRedirect("kisiler");
        }
    }
}


