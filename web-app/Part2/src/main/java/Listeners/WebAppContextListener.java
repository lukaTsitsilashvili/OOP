package Listeners;

import Model.ProductCatalog;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class WebAppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent e){
        ProductCatalog productCatalog = new ProductCatalog();
        ServletContext servletContext = e.getServletContext();
        servletContext.setAttribute("productCatalog", productCatalog);
    }

}
