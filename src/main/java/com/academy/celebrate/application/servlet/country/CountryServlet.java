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
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "countryServlet", urlPatterns = {"/countries"})
public class CountryServlet extends HttpServlet {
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

    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Country> countries = countryService.findAll();
        String countryRows = countries
                .stream()
                .map(this::mapCountryToTableRow)
                .reduce("", String::concat);
        String htmlResponse = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Countries</title>
                    <style>
                      body {
                        font-family: Arial, Helvetica, sans-serif;
                        margin: 40px;
                      }
                      
                      table{
                        border-collapse: collapse;
                        width: 500px;
                      }
                      
                      th,td{
                        border: 1px solid #ccc;
                        padding: 10px
                      }
                      
                      th{
                        background-color: #f4f4f4;
                      }
                    </style>
                </head>
                <body>
                <h1>Countries</h1>
                <table>
                   <thead>
                     <tr>ID</tr>
                     <tr>Name</tr>
                   </thead>
                   <tbody>
                      %s
                   </tbody>
                 </table>
                 </body>
                 </html>
                """.formatted(countryRows);

        try (PrintWriter out = response.getWriter()) {
            out.print(htmlResponse);
        }
    }

    private String mapCountryToTableRow(Country country) {
        return """
                 <tr>
                    <td>%s</td>
                    <td>%s</td>
                 </tr>
                """.formatted(country.getId(), country.getName());
    }
}
