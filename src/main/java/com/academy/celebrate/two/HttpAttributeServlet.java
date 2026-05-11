package com.academy.celebrate.two;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Enumeration;

//URL: http://localhost:8080/celebrate/http/attributes
@WebServlet("/http/attributes")
public class HttpAttributeServlet extends HttpServlet {


    //HTT request forma: HEADER + BODY
    // HTTP GET : HEADER + EMPTY BODY
    // name:value
    // name2: value2

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        PrintWriter out = response.getWriter();
        out.println("""
                <!DOCTYPE html>
                <html>
                <head>
                <title>HTTP Headers</title>
                <style>
                 table{
                    border-collapse: collapse;
                    width: 80%;
                 }
                 th,td{
                    border: 1px solid black;
                    padding: 8px;
                    text-align: left;
                 }
                 th{
                    background-color: #f2f2f2;
                 }
                 </style>
                </head>
                <body>
                <h1> HTTP Request Headers</h1>
                <table>
                    <tr>
                        <th>Header Name</th>
                        <th>Header Value</th>
                    </tr>
                """);
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            String headerValue = request.getHeader(headerName);
            out.println("""
                    <tr>
                        <td>%s</td>
                        <td>%s</td>
                    </tr>
                    """.formatted(headerName, headerValue));
        }

        out.println("""
                </table>
                </body>
                </html>
                """);
    }
}
