package com.academy.celebrate.one;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 *  * Šta je to Servlet ?
 *  * ODGOVOR:
 *  * Obična Java klasa koja ispunjava neke uslove i koja ima namjenu.
 *  * <p>
 *  *     Uslovi su:
 *  *     <li>1. extends jakarta.servlet.http.HttpServlet</li>
 *  *     <li>2. izložena na nekoj adresi URL-u
 *  *             <li>2.1 stari: web.xml</li>
 *                <li>2.2  Anotacije</li>
 *  *     </li>
 *  * </p>
 */

@WebServlet("/sumator")
public class SumatorServlet extends HttpServlet {

    //http://localhost:8080/celebrate/sumator  GET
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int a =  Integer.parseInt(request.getParameter("a"));
        int b = Integer.parseInt(request.getParameter("b"));
        int suma =  a+b;
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("""
                <h1>Suma = %s</h1>
                """.formatted(suma));
    }

    //http://localhost:8080/celebrate/sumator  POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int a =  Integer.parseInt(request.getParameter("a"));
        int b = Integer.parseInt(request.getParameter("b"));
        int suma =  a+b;
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("""
                <h1>Suma = %s</h1>
                """.formatted(suma));
    }
}
