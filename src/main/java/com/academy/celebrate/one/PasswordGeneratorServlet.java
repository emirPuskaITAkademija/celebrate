package com.academy.celebrate.one;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

@WebServlet("/password/generate")
public class PasswordGeneratorServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        String generatedPassword = generatePassword();
        String html = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>Servlet PasswordGeneratorServlet</title>
                </head>
                <body>
                    <h1>Servlet PasswordGeneratorServlet</h1>
                    <h2>Generisana lozinka '%s'</h2>
                </body>
                </html>
                """.formatted(generatedPassword);

        PrintWriter out = response.getWriter();
        out.println(html);
    }

    private String generatePassword() {
        // 0 do length
        String passwordCharacters = "abcdefghrjklmnoprsuvzyq123456789";
        Random random = new Random();
        //svaki put drugačija dužina lozinke između 5 i 15
        int duzinaLozinke = 5 + random.nextInt(11);// duzina lozinke koja varira od 5 - 15
        StringBuilder lozinka = new StringBuilder();
        for(int i = 0; i < duzinaLozinke; i++) {
            int slucajnaPozicija = random.nextInt(passwordCharacters.length());
            char slucajniCharacter = passwordCharacters.charAt(slucajnaPozicija);
            lozinka.append(slucajniCharacter);
        }
        return lozinka.toString();
    }
}
