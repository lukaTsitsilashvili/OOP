package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class ProductCatalog{


    public List<Product> getProducts()throws SQLException, ClassNotFoundException {
        List<Product> products = new ArrayList<>();
        Connection con = DBconnector.getConnection();
        PreparedStatement stmt = con.prepareStatement("SELECT * FROM products");
        ResultSet rs = stmt.executeQuery();
        while(rs.next()){
            products.add(new Product(rs.getString("name"),
                    rs.getString("productid"),
                    rs.getString("imagefile"),
                    rs.getDouble("price")));
        }
        con.close();
        return products;
    }

    public Product getProduct(String Id) throws SQLException, ClassNotFoundException {
        Connection con = DBconnector.getConnection();
        PreparedStatement stmt = con.prepareStatement("SELECT * FROM products WHERE productid = ?");
        stmt.setString(1, Id);
        ResultSet rs = stmt.executeQuery();
        Product p = null;
        if(rs.next()){
            p = new Product(rs.getString("name"),
                    rs.getString("productid"),
                    rs.getString("imagefile"),
                    rs.getDouble("price"));
        }
        con.close();
        return p;
    }
}
