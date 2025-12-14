package com.mezunlar.servlet;

import com.mezunlar.dao.UserDAO;
import com.mezunlar.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * RegisterServlet - Kullanıcı kayıt işlemleri
 * File upload desteği ile
 */
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,     // 1 MB
    maxFileSize = 1024 * 1024 * 5,       // 5 MB
    maxRequestSize = 1024 * 1024 * 10    // 10 MB
)
public class RegisterServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Türkçe karakter desteği
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        try {
            // Form verilerini al
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String confirmPassword = request.getParameter("confirmPassword");
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String graduationYearStr = request.getParameter("graduationYear");
            String department = request.getParameter("department");
            String gender = request.getParameter("gender"); // Radio button
            String phone = request.getParameter("phone");
            String city = request.getParameter("city");
            String country = request.getParameter("country");
            String jobTitle = request.getParameter("jobTitle");
            String company = request.getParameter("company");
            String bio = request.getParameter("bio");
            
            // Hobbies (Checkbox - multiple values)
            String[] hobbiesArray = request.getParameterValues("hobbies");
            List<String> hobbies = null;
            if (hobbiesArray != null) {
                hobbies = Arrays.asList(hobbiesArray);
            }
            
            // Validation
            if (email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty() ||
                firstName == null || firstName.trim().isEmpty() ||
                lastName == null || lastName.trim().isEmpty() ||
                graduationYearStr == null || graduationYearStr.trim().isEmpty()) {
                
                request.setAttribute("error", "Zorunlu alanları doldurunuz!");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }
            
            // Şifre kontrolü
            if (!password.equals(confirmPassword)) {
                request.setAttribute("error", "Şifreler eşleşmiyor!");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }
            
            int graduationYear = Integer.parseInt(graduationYearStr);
            
            // Email kontrolü
            if (userDAO.emailExists(email)) {
                request.setAttribute("error", "Bu email zaten kayıtlı!");
                request.getRequestDispatcher("register.jsp").forward(request, response);
                return;
            }
            
            // Profil fotoğrafı yükleme
            String profilePhotoPath = null;
            Part filePart = request.getPart("profilePhoto");
            
            if (filePart != null && filePart.getSize() > 0) {
                String fileName = getFileName(filePart);
                String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
                
                // Upload klasörü yoksa oluştur
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdirs();
                }
                
                // Benzersiz dosya ismi oluştur
                String uniqueFileName = System.currentTimeMillis() + "_" + fileName;
                String filePath = uploadPath + File.separator + uniqueFileName;
                
                filePart.write(filePath);
                profilePhotoPath = "uploads/" + uniqueFileName;
            }
            
            // User nesnesi oluştur
            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setGraduationYear(graduationYear);
            user.setDepartment(department);
            user.setGender(gender);
            user.setPhone(phone);
            user.setCity(city);
            user.setCountry(country);
            user.setJobTitle(jobTitle);
            user.setCompany(company);
            user.setProfilePhoto(profilePhotoPath);
            user.setBio(bio);
            user.setHobbies(hobbies);
            
            // Veritabanına kaydet
            boolean success = userDAO.insertUser(user);
            
            if (success) {
                request.setAttribute("success", "Kayıt başarılı! Giriş yapabilirsiniz.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "Kayıt sırasında hata oluştu!");
                request.getRequestDispatcher("register.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Bir hata oluştu: " + e.getMessage());
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
    
    /**
     * Dosya ismini al
     */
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
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("register.jsp");
    }
}


