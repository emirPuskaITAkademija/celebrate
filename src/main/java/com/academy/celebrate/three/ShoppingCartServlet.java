package com.academy.celebrate.three;

import com.academy.celebrate.three.model.ShoppingCart;
import com.academy.celebrate.three.model.ShoppingCartItem;
import com.academy.celebrate.two.shop.model.Product;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "shoppingCartServlet", urlPatterns = {"/cart"})
public class ShoppingCartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    // http get/post http://localhost:8080/celebrate/cart ...
    private void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        //Ovaj session objekat predstavlja skladište podatak koje je user/session based skladište
        HttpSession session = request.getSession();

        ShoppingCart shoppingCart = (ShoppingCart) session.getAttribute("shoppingCart");
        if (shoppingCart == null) {
            shoppingCart = new ShoppingCart();
            session.setAttribute("shoppingCart", shoppingCart);
        }

        ServletContext servletContext = getServletContext();
        List<Product> products = (List<Product>) servletContext.getAttribute("products");
        Product product = products != null && !products.isEmpty() ?
                products
                        .stream()
                        .filter(p -> p.getId() == productId)
                        .findFirst()
                        .orElse(null)
                : null;


        shoppingCart.addItem(product, quantity);

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            String shoppingCartHtml = renderShoppingCartPage(shoppingCart);
            out.println(shoppingCartHtml);
        }
    }

    private String renderShoppingCartPage(ShoppingCart shoppingCart) {

        String tableRows = shoppingCart
                .getItems()
                .stream()
                .map(this::renderCartItemRow)
                .reduce("", String::concat);

        return """
                <!DOCTYPE html>
                <html>
                <head>
                <title>Shopping Cart</title>
                </head>
                <body>
                <h1>Shopping Cart</h1>
                <table border='1' style='border-collapse:collapse;'>
                   <tr>
                     <th>Proizvod</th>
                     <th>Količina</th>
                     <th>Cijena</th>
                     <th>Ukupna Cijena</th>
                     %s
                   </tr>
                </table>
                </body>
                </html>
                """.formatted(tableRows);
    }

    private String renderCartItemRow(ShoppingCartItem item) {

        String productName = item.getProduct().getName();
        int cartItemQuantity = item.getQuantity();
        double unitPrice = item.getProduct().getPrice();
        double totalPrice = item.total();
        return """
                <tr>
                  <td>%s</td>
                  <td>%s</td>
                  <td>%s</td>
                  <td>%s</td>
                </tr>
                """.formatted(productName, cartItemQuantity, unitPrice, totalPrice);
    }
}
