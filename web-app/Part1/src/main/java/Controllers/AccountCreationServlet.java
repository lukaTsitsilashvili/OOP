package Controllers;
import Model.AccountManager;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AccountCreationServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException,
                                                                                            IOException {
        RequestDispatcher rd = request.getRequestDispatcher("createAccount.jsp");
        rd.forward(request,response);
    }



    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,
                                                                                            IOException {
        AccountManager am = (AccountManager) request.getServletContext().getAttribute("accountManager");
        if (am.exists(request.getParameter("name"))) {
            RequestDispatcher rd = request.getRequestDispatcher("existedAccount.jsp");
            rd.forward(request, response);
        }else{
            am.createAccount(request.getParameter("name"), request.getParameter("password"));
            RequestDispatcher rd = request.getRequestDispatcher("successfulLogin.jsp");
            rd.forward(request, response);
        }
    }
}
