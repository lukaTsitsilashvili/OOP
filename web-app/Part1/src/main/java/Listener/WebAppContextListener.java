package Listener;

import Model.AccountManager;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class WebAppContextListener implements ServletContextListener{

    @Override
    public void contextInitialized(ServletContextEvent event) {
        AccountManager accountManager = new AccountManager();
        ServletContext servletContext = event.getServletContext();
        servletContext.setAttribute("accountManager", accountManager);
    }
}
