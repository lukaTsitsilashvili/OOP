package Model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductTest {

    @Test
    public void test1(){
        Product p = new Product("Classic Hoodie", "HC", "Hoodie.jpg", 40.00);
        assertEquals("Classic Hoodie", p.getName());
        assertEquals("HC", p.getId());
        assertEquals("Hoodie.jpg", p.getImageUrl());
        assertEquals(40.00, p.getPrice());
    }
}
