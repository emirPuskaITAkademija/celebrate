package com.academy.celebrate.two;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Kada više klijenata:
 * <li>1. Gorica sa svog PC1 gađa ovaj servlet</li>
 * <li>2. Elmir sa svog PC2 gađa ovaj servlet</li>
 * <li>2. Stefan sa svog PC3 gađa ovaj servlet</li>
 *
 * paralelno pristupaju servletu ConcurrentAccessServlet kreira se TAČNO JEDAN servlet objekat.
 *
 * Svaki request (RequestHandler) obrađuje RAZLIČIT thread.
 *
 * <p>
 *     ZAKLJUČAK:
 *     TAČNO 1 servlet objekat + više threadova koji obrađuju zahtjeve(HTTP requests)
 *
 *     POSLJEDICA: Servlet mora biti Thread safe
 * </p>
 *
 * Na nivou servleta(SVAKOG servleta= postoje tzv. sigurni repozitorijumi.
 * Npr. ZADATAK: Kako da izbrojimo koliko je Gorica pristupila puta, koliko je Elmir pristupio
 * puta na moj servlet, Koliko je Stefan pristupio puta...
 *
 * Kako da izbrojimo ukupan broj posjeta ?
 *
 * Kako da izbrojimo pojedinačan posjeta ?
 *
 * <p>
 *     Postoje sigurni reposiziorijumi na nivou:
 *     <li>1. APLIKACIJE</li>
 *     <li>2. SESIJE</li>
 *     <li>3. Nivo web stranice - mi skačemo sa stranica na stranicu ali dok smo na toj stranici
 *     imamo mogućnost skladištiti neke podatke </li>
 *     <li>4. Nivo Request - najniži nivo</li>
 * </p>
 *
 * <p>
 *     ZADATAK:
 *     Izračunati UKUPAN BROJ POSJETA = totalVisits
 *     Izračunati BROJ POSJETA TOKOM JEDNE SESIJE = sessionVisits
 *     Izračunati BROH POSJETA OD USER-a = visitsByUser
 * </p>
 *
 * <p>
 *     HttpServlet
 *     HttpServletRequest
 *     HttpServletResponse
 *     HttpSession
 * </p>
 */
//http://localhost:8080/celebrate/pristup?name=Gorica
// http://localhost:8080/celebrate/pristup?name=Elmir
// http://localhost:8080/celebrate/pristup?name=Aleksandar
// http://localhost:8080/celebrate/pristup?name=Stefan
@WebServlet("/pristup")
public class ConcurrentAccessServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String name = request.getParameter("name");
        if (name == null || name.isBlank()) {
            name="Nepoznat Korisnik";
        }

        //1. APPLICATION LEVEL objekat : /celebrate
        // attrName: attrValue
        // String: Object (AtomicInteger)
        ServletContext servletContext = getServletContext();
        AtomicInteger totalVisits = (AtomicInteger) servletContext.getAttribute("totalVisits");
        if(totalVisits == null){
            totalVisits = new AtomicInteger(0);
            servletContext.setAttribute("totalVisits", totalVisits);
        }
        totalVisits.incrementAndGet();

        //2. SESSION SCOPE sessionId, sessionId2, sessionId3..sessionId4
        HttpSession session = request.getSession();
        Integer sessionVisits = (Integer) session.getAttribute("sessionVisits");
        if(sessionVisits == null){
            sessionVisits = 0;
        }
        sessionVisits++;
        session.setAttribute("sessionVisits", sessionVisits);
        session.setAttribute("name", totalVisits);

        PrintWriter out = response.getWriter();
        String threadName = Thread.currentThread().getName();
        out.println("""
                <h1>Ukupan broj posjeta = '%s'</h1>
                <h2> Broj posjeta od strane '%s' = '%s'</h2>
                <h3> Ime Threada koji obrađuje ovaj zahtjev = '%s'</h3>
                """.formatted(totalVisits.get(), name, sessionVisits+"", threadName));
    }
}
