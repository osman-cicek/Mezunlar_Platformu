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
 * KimNeredeServlet - Üye bilgilerini tablo halinde gösterir
 */
public class KimNeredeServlet extends HttpServlet {
    
    private UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String yearParam = request.getParameter("year");
        List<User> users;
        
        if (yearParam != null && !yearParam.trim().isEmpty()) {
            try {
                int year = Integer.parseInt(yearParam);
                users = userDAO.getUsersByGraduationYear(year);
            } catch (NumberFormatException e) {
                users = userDAO.getAllUsers();
            }
        } else {
            users = userDAO.getAllUsers();
        }
        
        request.setAttribute("users", users);
        request.setAttribute("selectedYear", yearParam);
        request.getRequestDispatcher("kimNerede.jsp").forward(request, response);
    }
}


