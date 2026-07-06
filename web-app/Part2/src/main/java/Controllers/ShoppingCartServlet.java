package Controllers;

import Model.Product;
import Model.ProductCatalog;
import Model.ShoppingCart;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class ShoppingCartServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ShoppingCart cart = (ShoppingCart)  request.getSession().getAttribute("cart");
        ProductCatalog productCatalog = (ProductCatalog)  getServletContext().getAttribute("productCatalog");

        String action = request.getParameter("action");

        if(action.equals("add")) {
            cart.addItem(request.getParameter("productId"));
        }else if(action.equals("update")) {
            for(String bla: request.getParameterMap().keySet()) {
                if(bla.startsWith("number_")) {
                    String[] values = request.getParameterMap().get(bla);

                    if(values.length>0){
                        String id = bla.substring("number_".length());
                        int quantity = Integer.parseInt(values[0]);
                        cart.updateQuantity(id, quantity);
                    }
                }
            }
        }

        request.setAttribute("cart", cart);
        request.setAttribute("productCatalog", productCatalog);
        RequestDispatcher rd = request.getRequestDispatcher("shoppingCart.jsp");
        rd.forward(request, response);
    }
}
