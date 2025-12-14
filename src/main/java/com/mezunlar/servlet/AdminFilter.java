package com.mezunlar.servlet;

import com.mezunlar.model.User;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * AdminFilter - Admin yetkisi kontrolü
 * Sadece admin kullanıcıların erişimine izin verir
 */
public class AdminFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Filter başlatma
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        HttpSession session = httpRequest.getSession(false);
        
        if (session != null) {
            User user = (User) session.getAttribute("user");
            
            if (user != null && user.isAdmin()) {
                // Kullanıcı admin, devam et
                chain.doFilter(request, response);
                return;
            }
        }
        
        // Admin değil, anasayfaya yönlendir
        httpResponse.sendRedirect("index.jsp");
    }
    
    @Override
    public void destroy() {
        // Filter temizleme
    }
}


