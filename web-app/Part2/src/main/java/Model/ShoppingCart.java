package Model;

import java.sql.SQLException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private HashMap<String, Integer> items;

    public ShoppingCart() {
        items = new HashMap<>();
    }

    public void addItem(String id) {
        if(items.containsKey(id)){
            items.put(id, items.get(id) + 1);
        }else{
            items.put(id, 1);
        }

    }

    public void removeItem(String id) { items.remove(id); }

    public Map<String, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }
    public void updateQuantity(String id, int quantity) {
        if(quantity <= 0) {
            removeItem(id);
            return;
        }

        items.put(id, quantity);
    }

    public double getTotalPrice(ProductCatalog catalog) throws SQLException, ClassNotFoundException {
        double ans = 0;
        for(String x : items.keySet()){
            Product product = catalog.getProduct(x);
            if(product != null) {
                ans += product.getPrice()* items.get(x);
            }
        }
        return ans;
    }
}
