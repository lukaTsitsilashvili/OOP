package Listeners;

import Model.ShoppingCart;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener implements HttpSessionListener {

    @Override
    public void sessionCreated(HttpSessionEvent e){
        ShoppingCart cart = new ShoppingCart();
        e.getSession().setAttribute("cart", cart);
    }
}
