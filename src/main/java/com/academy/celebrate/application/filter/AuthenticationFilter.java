package com.academy.celebrate.application.filter;

import com.academy.celebrate.application.ejb.user.User;
import com.academy.celebrate.application.ejb.user.UserServiceLocal;
import jakarta.inject.Inject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * <li>
 *     1. Kroz tzv. Filter implementacije ja izvršim doFilter blok koda kada god neko
 *     pošalje zahtjev(HTTP zahtjev) na URL koji odgovara urlPattern-u definiramo u @WebFilter
 *
 * </li>
 * <li>
 *     2.1 Mi kažemo da će se izvršiti doFilter method na način da ukoliko ne postoji session i user u sesiji mi redirectamo
 *     korisnika na /login page
 *
 *     2.2 Ukoliko postoji user u sesiji onda ga propustimo na URL koji vodi ka nekom servletu koji obrađuje neki zahtjev
 *     na tom url-u !!
 * </li>
 */
@WebFilter(urlPatterns = {"/index.html", "/dashboard/*"})
public class AuthenticationFilter implements Filter {

//    @Inject
//    private UserServiceLocal userService;


    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

//        String uri = request.getRequestURI();
//        if(uri.endsWith("/login.jsp") || uri.endsWith("/register.jsp")) {
//            filterChain.doFilter(servletRequest, servletResponse);
//            return;
//        }


        // **** BLOKIRA poziv i redirect radi na /login page
        HttpSession session = request.getSession(false);
        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        User user = (User) session.getAttribute("user");
        if (user == null) {
            String requestContextPath = request.getContextPath();
            response.sendRedirect(requestContextPath + "/login");
            return;
        }
        //*****
        //PROPUŠTA poziv
        filterChain.doFilter(request, response);
    }
}
