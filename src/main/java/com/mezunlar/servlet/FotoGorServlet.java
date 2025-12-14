package com.mezunlar.servlet;

import com.google.gson.Gson;
import com.mezunlar.dao.CommentDAO;
import com.mezunlar.dao.PhotoDAO;
import com.mezunlar.model.Comment;
import com.mezunlar.model.Photo;
import com.mezunlar.model.PhotoTag;
import com.mezunlar.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * FotoGorServlet - Fotoğraf detay, yorum, kişi etiketleme (image map)
 */
public class FotoGorServlet extends HttpServlet {
    
    private PhotoDAO photoDAO = new PhotoDAO();
    private CommentDAO commentDAO = new CommentDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String photoIdStr = request.getParameter("id");
        String action = request.getParameter("action");
        
        if (photoIdStr == null) {
            response.sendRedirect("fotolar");
            return;
        }
        
        try {
            int photoId = Integer.parseInt(photoIdStr);
            
            // AJAX isteği - etiketleri JSON olarak döndür
            if ("getTags".equals(action)) {
                List<PhotoTag> tags = photoDAO.getPhotoTags(photoId);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                PrintWriter out = response.getWriter();
                out.print(new Gson().toJson(tags));
                out.flush();
                return;
            }
            
            // Fotoğrafı getir
            Photo photo = photoDAO.getPhotoById(photoId);
            
            if (photo == null) {
                response.sendRedirect("fotolar");
                return;
            }
            
            // Görüntülenme sayısını artır
            photoDAO.incrementViewCount(photoId);
            
            // Yorumları getir
            List<Comment> comments = commentDAO.getPhotoComments(photoId);
            
            // Etiketleri getir
            List<PhotoTag> tags = photoDAO.getPhotoTags(photoId);
            
            // JSP'ye gönder
            request.setAttribute("photo", photo);
            request.setAttribute("comments", comments);
            request.setAttribute("tags", tags);
            request.getRequestDispatcher("fotoGor.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect("fotolar");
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
        
        String action = request.getParameter("action");
        String photoIdStr = request.getParameter("photoId");
        
        if (photoIdStr == null) {
            response.sendRedirect("fotolar");
            return;
        }
        
        int photoId = Integer.parseInt(photoIdStr);
        
        // Yorum ekleme
        if ("addComment".equals(action)) {
            String commentText = request.getParameter("commentText");
            
            if (commentText != null && !commentText.trim().isEmpty()) {
                Comment comment = new Comment();
                comment.setRelatedId(photoId);
                comment.setUserId(user.getUserId());
                comment.setCommentText(commentText);
                
                commentDAO.addPhotoComment(comment);
            }
            
            response.sendRedirect("fotoGor?id=" + photoId);
        }
        // Kişi etiketleme (AJAX)
        else if ("addTag".equals(action)) {
            String taggedUserIdStr = request.getParameter("taggedUserId");
            String xCoordStr = request.getParameter("xCoord");
            String yCoordStr = request.getParameter("yCoord");
            
            if (taggedUserIdStr != null && xCoordStr != null && yCoordStr != null) {
                try {
                    int taggedUserId = Integer.parseInt(taggedUserIdStr);
                    double xCoord = Double.parseDouble(xCoordStr);
                    double yCoord = Double.parseDouble(yCoordStr);
                    
                    PhotoTag tag = new PhotoTag();
                    tag.setPhotoId(photoId);
                    tag.setTaggedUserId(taggedUserId);
                    tag.setxCoordinate(xCoord);
                    tag.setyCoordinate(yCoord);
                    
                    boolean success = photoDAO.addPhotoTag(tag);
                    
                    response.setContentType("application/json");
                    PrintWriter out = response.getWriter();
                    out.print("{\"success\": " + success + "}");
                    out.flush();
                    
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}


