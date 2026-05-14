package com.academy.celebrate.application.servlet.user.login;

import com.academy.celebrate.application.ejb.user.User;
import com.academy.celebrate.application.ejb.user.UserServiceLocal;
import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/authenticate")
public class AuthenticateServlet extends HttpServlet {

    @Inject
    private UserServiceLocal userServiceLocal;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String plainPassword = request.getParameter("password");
        //login metoda će vratiti null ako nije ispravna kombinacija username & plain password ili != null ako je ispravna
        User user = userServiceLocal.login(username, plainPassword);
        if(user==null){
            request.setAttribute("errorMessage", "Neispravna kombinacija korisničkog imena i šifre");
            RequestDispatcher requestDispatcher = request.getRequestDispatcher("/login");
            requestDispatcher.forward(request, response);
        }else{
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            RequestDispatcher requestDispatcher = request.getRequestDispatcher("/dashboard");
            requestDispatcher.forward(request, response);
        }
    }
}
