package Controllers;

import Model.Product;
import Model.ProductCatalog;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

public class ShowProductsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            String id =  request.getParameter("id");
            ProductCatalog productCatalog = (ProductCatalog) getServletContext().getAttribute("productCatalog");
            Product product = productCatalog.getProduct(id);
            if(product == null){
                response.sendError(404, "cant found");
                return;
            }else{
                request.setAttribute("product", product);
                RequestDispatcher rd = request.getRequestDispatcher("showProduct.jsp");
                rd.forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
