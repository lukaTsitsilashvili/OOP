package Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShoppingCartTest {
    private ShoppingCart cart;

    @BeforeEach
    public void setUp()
    {
        cart = new ShoppingCart();
    }

    @Test
    public void test1(){
        assertTrue(cart.getItems().isEmpty());
        cart.addItem("HC");
        assertEquals(1, cart.getItems().get("HC"));
        cart.addItem("HC");
        assertEquals(2, cart.getItems().get("HC"));
    }

    @Test
    public void test2(){
        cart.addItem("HC");
        cart.removeItem("HC");
        assertFalse(cart.getItems().containsKey("HC"));
    }

    @Test
    public void test3(){
        cart.addItem("HC");
        cart.updateQuantity("HC", 5);
        assertEquals(5, cart.getItems().get("HC"));
        cart.updateQuantity("HC", 0);
        assertFalse(cart.getItems().containsKey("HC"));
        cart.addItem("HC");
        cart.updateQuantity("HC", -2);
        assertFalse(cart.getItems().containsKey("HC"));
    }

    @Test
    public void test4() throws SQLException, ClassNotFoundException {
        ProductCatalog catalog = new ProductCatalog();
        cart.addItem("HC");
        cart.addItem("AKy");
        double total = cart.getTotalPrice(catalog);
        assertEquals(42.95, total, 0.000001);
    }
}
