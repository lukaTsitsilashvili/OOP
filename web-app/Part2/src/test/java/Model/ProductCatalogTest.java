package Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.Assert.*;

public class ProductCatalogTest{

    private ProductCatalog catalog;

    @BeforeEach
    public void setUp() {
        catalog = new ProductCatalog();
    }

    @Test
    public void test1() throws SQLException, ClassNotFoundException {
        List<Product> p = catalog.getProducts();
        assertNotNull(p);
        assertFalse(p.isEmpty());
        assertEquals(14, p.size());
    }

    @Test
    public void test2() throws SQLException, ClassNotFoundException {
        Product p = catalog.getProduct("HC");
        assertEquals("Classic Hoodie", p.getName());
        assertEquals("HC", p.getId());
        assertEquals(40.0, p.getPrice(), 0.000001);
    }


}
