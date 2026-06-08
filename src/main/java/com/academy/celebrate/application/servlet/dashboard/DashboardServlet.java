package com.academy.celebrate.application.servlet.dashboard;

import com.academy.celebrate.application.ejb.user.User;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    //1.Google Chrome poslao HTTP GET request na http://localhost:8080/celebrate/dashboard
    //2. HTTP GET request na http://localhost:8080/celebrate/dashboard procesira DashboardServlet instanca
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    //1. request bez sessionId/cookie
    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        if(session == null){
            response.sendRedirect("login");
            return;
        }
        User user = (User) session.getAttribute("user");
        if(user == null){
            response.sendRedirect("login");
            return;
        }
        RequestDispatcher requestDispatcher = request.getRequestDispatcher("/WEB-INF/dashboard/dashboard.jsp");
        requestDispatcher.forward(request, response);
    }
}
