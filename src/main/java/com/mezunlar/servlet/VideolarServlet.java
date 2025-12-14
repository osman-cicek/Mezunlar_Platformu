package com.mezunlar.servlet;

import com.mezunlar.dao.VideoDAO;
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
 * VideolarServlet - Video ekleme ve listeleme
 */
public class VideolarServlet extends HttpServlet {
    
    private VideoDAO videoDAO = new VideoDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Tüm videoları getir
        List<Video> videos = videoDAO.getAllVideos();
        
        request.setAttribute("videos", videos);
        request.getRequestDispatcher("videolar.jsp").forward(request, response);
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
        
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String youtubeUrl = request.getParameter("youtubeUrl");
        
        if (title == null || title.trim().isEmpty() || 
            youtubeUrl == null || youtubeUrl.trim().isEmpty()) {
            request.setAttribute("error", "Başlık ve YouTube URL zorunludur!");
            doGet(request, response);
            return;
        }
        
        Video video = new Video(user.getUserId(), title, description, youtubeUrl);
        
        int videoId = videoDAO.insertVideo(video);
        
        if (videoId > 0) {
            response.sendRedirect("videolar");
        } else {
            request.setAttribute("error", "Video eklenirken hata oluştu!");
            doGet(request, response);
        }
    }
}


