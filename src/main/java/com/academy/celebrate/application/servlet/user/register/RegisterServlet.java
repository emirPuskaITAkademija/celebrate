package com.academy.celebrate.application.servlet.user.register;

import com.academy.celebrate.application.ejb.user.User;
import com.academy.celebrate.application.ejb.user.UserServiceLocal;
import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Inject
    private UserServiceLocal userServiceLocal;


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");//stefan.ko
        String plainPassword = request.getParameter("password");
        String name = request.getParameter("firstName");
        String surname = request.getParameter("surname");
        String email = request.getParameter("email");
        String contact = request.getParameter("contact");
        String town = request.getParameter("town");//Loznica[14]

        RegistrationModel registrationModel = new RegistrationModel(name,
                surname,
                email,
                username,
                plainPassword,
                town,
                contact);

        User registeredUser = userServiceLocal.register(registrationModel);

        if (registeredUser != null) {
            RequestDispatcher requestDispatcher = request.getRequestDispatcher("/login");
            requestDispatcher.forward(request, response);
        } else {
            RequestDispatcher requestDispatcher = request.getRequestDispatcher("/registration");
            request.setAttribute("message", "Not succesfully registered");
            requestDispatcher.forward(request, response);
        }
    }
}
