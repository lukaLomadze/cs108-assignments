package javas;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class ProductsDAO {
    HashMap<String, Product> products ;
    private BasicDataSource bds;
    public ProductsDAO(  BasicDataSource bds) {
        products = new HashMap<>();
        this.bds = bds;
        readTable();
    }

    public List<Product> getAll() {
        return  new ArrayList<>(products.values());
    }
    public Product getById(String productId) {
        return products.get(productId);
    }
    private void readTable() {
        try (Connection connection = bds.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement("select * from products");
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                String name = rs.getString("name");
                String productId = rs.getString("productid");
                String imageFile = rs.getString("imagefile");
                double price = rs.getDouble("price");
                //System.out.println("." + productId+".");
                products.put(productId.trim(), new Product( productId,name, imageFile, price));
            }
        } catch (SQLException e) {
        }

    }
}
