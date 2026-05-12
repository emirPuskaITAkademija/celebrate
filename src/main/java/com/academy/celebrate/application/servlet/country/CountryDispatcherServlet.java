package com.academy.celebrate.application.servlet.country;

import com.academy.celebrate.application.ejb.country.Country;
import com.academy.celebrate.application.ejb.country.CountryServiceLocal;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * MVC - Model View Controller
 *
 * Servlet : maločas kreirao i view(html) i controller
 *
 * Servlet Dispatcher : samo kontroller
 *
 *
 * VIEW(JSP countries.jsp) -> MODEL(podaci) List<Country>
 */
@WebServlet(name = "countryDispatcherServlet", urlPatterns = {"/dispatcher/countries"})
public class CountryDispatcherServlet extends HttpServlet {
    //1. "Razdvoji kreiranje objekata od njihovog korištenja"
    //2. "Dependent upon abstraction not upon concrete impl"..Pravi zavisnost od interfejsa/aabstract klase
    @Inject
    private CountryServiceLocal countryService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }


    /**
     * <li>1. Browser HTTP GET: http://localhost:8080/celebrate/dispatcher/countries</li>
     * <li>2. Jakarta Servlet HTTP request: request Java objekat HttpServletRequest</li>
     *
     * <li>3. CountryDispatcherServlet : CONTROLLER
     *        3.1 Dovuče podatke: MODEL
     *        3.2 Pošalje ka VIEW podatke(MODEL)
     * </li>
     * <li>4. VIEW  countries.jsp --translacije-->countries_jsp.java---compile--> countries_jsp.class
     *
     * </li>
     */
    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Country> countries = countryService.findAll();
        request.setAttribute("countries", countries);
        request
                .getRequestDispatcher("/WEB-INF/countries.jsp")
                .forward(request, response);
    }
}
