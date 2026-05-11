package com.academy.celebrate.one;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Šta je to Servlet ?
 * ODGOVOR:
 * Obična Java klasa koja ispunjava neke uslove i koja ima namjenu.
 * <p>
 *     Uslovi su:
 *     <li>1. extends jakarta.servlet.http.HttpServlet</li>
 *     <li>2. izložena na nekoj adresi URL-u
 *             <li>2.1 stari: web.xml</li>
 *     </li>
 * </p>
 *
 * <p>
 *     web.xml -> deployment descriptor
 *     Glavni konfiguracioni FAJL u koji će prvo gledati GlassFish kada bude instalirao na
 *     SEBE vašu aplikaciju zvanu "celebrate".
 *     Njegova svrha postojanja je da konfigurišete kako će GlassFish isntalirati vašu aplikaciju:
 *      1. koje servlet klase postoje
 *      2. na kojim URL-ovima/adresama treba da budu izložene
 *      3. filteri koji se trigeruju prije nego se pozove njihov kod.....
 *      4. error page
 *      5. welcome page
 * </p>
 */
public class HelloServlet extends HttpServlet {


    // chrome -> localhost:8080/celebrate/hello
    // http://localhost:8080/app/hello

    //HelloServlet helloServlet = new..
    //helloServlet.doGet(
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("""
                <!DOCTYPE html>
                <html>
                <head>
                </head>
                <body>
                <h1>Hello World!</h1>
                </body>
                </html>")
                """);
    }
}
