package com.mezunlar.servlet;

import com.mezunlar.dao.CommentDAO;
import com.mezunlar.dao.VideoDAO;
import com.mezunlar.model.Comment;
import com.mezunlar.model.User;
import com.mezunlar.model.Video;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * VideoGorServlet - Video detay, yorum, autoplay
 */
public class VideoGorServlet extends HttpServlet {
    
    private VideoDAO videoDAO = new VideoDAO();
    private CommentDAO commentDAO = new CommentDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String videoIdStr = request.getParameter("id");
        
        if (videoIdStr == null) {
            response.sendRedirect("videolar");
            return;
        }
        
        try {
            int videoId = Integer.parseInt(videoIdStr);
            
            // Videoyu getir
            Video video = videoDAO.getVideoById(videoId);
            
            if (video == null) {
                response.sendRedirect("videolar");
                return;
            }
            
            // Görüntülenme sayısını artır
            videoDAO.incrementViewCount(videoId);
            
            // Yorumları getir
            List<Comment> comments = commentDAO.getVideoComments(videoId);
            
            // JSP'ye gönder
            request.setAttribute("video", video);
            request.setAttribute("comments", comments);
            request.getRequestDispatcher("videoGor.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect("videolar");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        String videoIdStr = request.getParameter("videoId");
        String commentText = request.getParameter("commentText");
        
        if (videoIdStr != null && commentText != null && !commentText.trim().isEmpty()) {
            try {
                int videoId = Integer.parseInt(videoIdStr);
                
                Comment comment = new Comment();
                comment.setRelatedId(videoId);
                comment.setUserId(user.getUserId());
                comment.setCommentText(commentText);
                
                commentDAO.addVideoComment(comment);
                
                response.sendRedirect("videoGor?id=" + videoId);
                
            } catch (NumberFormatException e) {
                response.sendRedirect("videolar");
            }
        } else {
            response.sendRedirect("videolar");
        }
    }
}


