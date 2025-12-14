package com.mezunlar.servlet;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * AuthFilter - Session kontrolü
 * Giriş yapmamış kullanıcıları login sayfasına yönlendirir
 */
public class AuthFilter implements Filter {
    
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
        
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);
        
        if (isLoggedIn) {
            // Kullanıcı giriş yapmış, devam et
            chain.doFilter(request, response);
        } else {
            // Kullanıcı giriş yapmamış, login sayfasına yönlendir
            httpResponse.sendRedirect("login.jsp");
        }
    }
    
    @Override
    public void destroy() {
        // Filter temizleme
    }
}


