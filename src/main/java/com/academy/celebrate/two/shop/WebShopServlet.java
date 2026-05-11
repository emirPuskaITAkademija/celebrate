package com.academy.celebrate.two.shop;

import com.academy.celebrate.two.shop.model.Product;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Mi ne možemo kreirati objekat po šablonu ove klase ?
 * Ovo ne radimo inače iako možemo teorijski ?
 * Kada Jakarta EE kontejner bude kreirao objekat(JEDAN JEDINI) po šablonu ove klase
 * mi možemo deifinirati neki blok koda koji se trigeruje jednom  po kreiranju.
 * <p>
 * init(){
 * <p>
 * }
 * <p>
 * destroy(){
 * c
 * }
 */
@WebServlet(name = "webShopServlet", urlPatterns = {"/shop", "/web/shop"})
public class WebShopServlet extends HttpServlet {

    @Override
    public void init() throws ServletException {
        //1. Application level - dijele ga svi servleti
        ServletContext servletContext = getServletContext();
        String productsPath = servletContext.getRealPath("/WEB-INF/products.txt");
        try (BufferedReader br = new BufferedReader(new FileReader(productsPath))) {
            List<Product> productList = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) {
                String[] productData = line.split(";");
                int id = Integer.parseInt(productData[0]);
                String name = productData[1];
                double price = Double.parseDouble(productData[2]);
                Product product = new Product(id, name, price);
                productList.add(product);
            }
            servletContext.setAttribute("products", productList);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }


    // HTTP GET
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    //HTTP POST
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    // HTTP GET/POST http://localhost:8080/celebrate/shop
    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ServletContext servletContext = getServletContext();
        List<Product> products = (List<Product>) servletContext.getAttribute("products");
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String productHtmlPage = renderPage(products);
            out.println(productHtmlPage);
        }
    }


    private String renderPage(List<Product> products) {
        String content = products == null || products.isEmpty() ?
                renderEmptyProductPage() : renderProductTablePage(products);
        return """
                <!DOCTYPE html>
                <html>
                <head>
                <title>Web Shop</title>
                </head>
                <body>
                    <h1>Web Shop Proizvodi</h1>
                    %s
                </body>
                """.formatted(content);
    }

    private String renderProductTablePage(List<Product> products) {
        String tableRows = products
                .stream()
                .map(this::renderProductRow)
                .reduce("", String::concat);
        return """
                <h3>Raspoloživi proizvodi</h3>
                <table border='1' style='border-collapse:collapse;'>
                    <tr>
                        <th>Naziv</th>
                        <th>Cijena</th>
                        <th>Količina</th>
                    </tr>
                    %s
                """.formatted(tableRows);
    }

    private String renderProductRow(Product product) {
        return """
                <tr>
                    <td>%s</td>
                    <td>%s</td>
                    <td>
                        <form action="cart" method="get">
                           <input type="hidden" name="productId" value="%s"/>
                           <input type="number" name="quantity"/>
                           <input type="submit" value="Dodaj"/>
                        </form>
                    </td>
                </tr>
                """.formatted(product.getName(), product.getPrice(), product.getId());
    }

    private String renderEmptyProductPage() {
        return """
                        <p>
                            Trenutno ne možemo prikazati proizvode.
                            Molimo Vas za strpljenje. Radimo na tome da ponudimo nove proizvode u web shopu.
                        </p>
                """;
    }
}
