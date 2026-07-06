package Controllers;

import Model.AccountManager;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    public LoginServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException,
                                                                                    IOException {
        RequestDispatcher rd =req.getRequestDispatcher("homePage.jsp");
        rd.forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException,
                                                                                    IOException {
        AccountManager accountManager = (AccountManager) req.getServletContext().getAttribute("accountManager");
        if(accountManager.correctMatch(req.getParameter("name"), req.getParameter("password"))){
            RequestDispatcher rd =req.getRequestDispatcher("successfulLogin.jsp");
            rd.forward(req,resp);
        }else{
            RequestDispatcher rd =req.getRequestDispatcher("unsuccessfulLogin.jsp");
            rd.forward(req,resp);
        }
    }


}
