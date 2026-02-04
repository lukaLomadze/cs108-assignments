import javas.Product;
import javas.ProductsDAO;
import junit.framework.TestCase;
import org.apache.commons.dbcp2.BasicDataSource;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class testProductsDAO extends TestCase {
    private static BasicDataSource ds;
    private ProductsDAO dao;

    @BeforeAll
    static void setupDS() throws SQLException {
        ds = new BasicDataSource();
        ds.setUrl("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");
        ds.setUsername("r");
        ds.setPassword("r");
        ds.setDriverClassName("org.h2.Driver");
        try (Connection conn = ds.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE products (\n" +
                    "\tproductid CHAR(6),\n" +
                    "    name CHAR(64),\n" +
                    "    imagefile CHAR(64),\n" +
                    "    price DECIMAL(6,2)\n" +
                    ");\n");
            stmt.execute("\n" +
                    "INSERT INTO products VALUES\n" +
                    "\t(\'HC\',\'Classic Hoodie\',\'Hoodie.jpg\',40),\n" +
                    "    (\'HLE\', \'Limited Edition Hood\',\'LimitedEdHood.jpg\',54.95),\n" +
                    "\t(\'TC\', \'Classic Tee\',\'TShirt.jpg\',13.95),\n" +
                    "\t(\'TS\',\'Seal Tee\',\'SealTShirt.jpg\',19.95),\n" +
                    "\t(\'TLJa\',\'Japanese Tee\',\'JapaneseTShirt.jpg\',17.95)");
        }
    }
@BeforeEach
public void setUp()  {
        dao = new ProductsDAO(ds);
}

    @Test
    public void testGetAll() {
        List<Product> products = dao.getAll();
        assertEquals(5, products.size());
        StringBuilder sb = new StringBuilder();
        for(Product p : products) {
          //  System.out.println(p.getProductId());
            sb.append(p.getName()).append(" ");
        }
        assertTrue(sb.toString().contains("Seal Tee"));
        assertTrue(sb.toString().contains("Classic Tee"));
        assertTrue(sb.toString().contains("Japanese Tee"));
        assertTrue(sb.toString().contains("Limited Edition Hood"));

        assertFalse(sb.toString().contains("Thermos"));
        assertNotEquals("", sb.toString());



    }

    @Test
    public void testGetById() {
        Product product = dao.getById("HC");
       assertEquals("Classic Hoodie", product.getName().trim());
        System.out.println(product.getName());
       assertEquals((double) 40, product.getPrice());
        Product product2 = dao.getById("HLE");
        assertEquals("Limited Edition Hood", product2.getName().trim());
        Product product3 = dao.getById("ALn");
        assertNull(product3);
        Product p = dao.getById("TS");

        assertEquals("TS", p.getProductId().trim());
        assertEquals("Seal Tee", p.getName().trim());
        assertEquals("SealTShirt.jpg", p.getImageFile().trim());
        assertEquals(19.95, p.getPrice(), 0);
    }



    }





