package com.mezunlar.servlet;

import com.mezunlar.dao.PhotoDAO;
import com.mezunlar.model.Photo;
import com.mezunlar.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * FotolarServlet - Fotoğraf yükleme ve listeleme
 */
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 1024 * 1024 * 10,
    maxRequestSize = 1024 * 1024 * 20
)
public class FotolarServlet extends HttpServlet {
    
    private PhotoDAO photoDAO = new PhotoDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Tüm fotoğrafları getir
        List<Photo> photos = photoDAO.getAllPhotos();
        
        request.setAttribute("photos", photos);
        request.getRequestDispatcher("fotolar.jsp").forward(request, response);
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
        Part filePart = request.getPart("photoFile");
        
        if (title == null || title.trim().isEmpty() || 
            filePart == null || filePart.getSize() == 0) {
            request.setAttribute("error", "Başlık ve fotoğraf zorunludur!");
            doGet(request, response);
            return;
        }
        
        try {
            // Dosya yükleme
            String fileName = getFileName(filePart);
            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
            
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            String uniqueFileName = System.currentTimeMillis() + "_" + fileName;
            String filePath = uploadPath + File.separator + uniqueFileName;
            
            filePart.write(filePath);
            
            // Veritabanına kaydet
            Photo photo = new Photo();
            photo.setUserId(user.getUserId());
            photo.setTitle(title);
            photo.setDescription(description);
            photo.setFilePath("uploads/" + uniqueFileName);
            
            int photoId = photoDAO.insertPhoto(photo);
            
            if (photoId > 0) {
                response.sendRedirect("fotolar");
            } else {
                request.setAttribute("error", "Fotoğraf yüklenirken hata oluştu!");
                doGet(request, response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Hata: " + e.getMessage());
            doGet(request, response);
        }
    }
    
    private String getFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        String[] tokens = contentDisposition.split(";");
        for (String token : tokens) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return "";
    }
}


