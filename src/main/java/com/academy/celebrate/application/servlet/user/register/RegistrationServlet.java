package com.academy.celebrate.application.servlet.user.register;

import com.academy.celebrate.application.ejb.town.Town;
import com.academy.celebrate.application.ejb.town.TownServiceLocal;
import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/registration")
public class RegistrationServlet extends HttpServlet {
    @Inject
    private TownServiceLocal townServiceLocal;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Town> towns = townServiceLocal.findAll();
        request.setAttribute("towns", towns);
        request.setAttribute("message", "");
        RequestDispatcher requestDispatcher = request.getRequestDispatcher("/WEB-INF/register/registration.jsp");
        requestDispatcher.forward(request, response);
    }
}
