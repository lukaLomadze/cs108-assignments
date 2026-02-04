import javas.Cart;
import javas.Product;
import junit.framework.TestCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class testCart extends TestCase {
   Cart c ;
    @BeforeEach
    public void setUp(){
       c = new Cart();
   }


    @Test
    public void testAdd(){
        c.addProduct("prod1");
        c.addProduct("prod2");
        c.addProduct("prod3");
        c.addProduct("prod2");
        Map<String,Integer> hm =  c.getProducts();
        assertEquals(3, hm.size());
        assertEquals(1, (int)hm.get("prod1"));
        assertEquals(2, (int)hm.get("prod2"));
        assertEquals(1, (int)hm.get("prod3"));

    }
@Test
public void testget(){

    Map<String,Integer> hm =  c.getProducts();
        assertEquals(0, hm.size());
        for(int i =1; i<=100; i++){
            c.addProduct("prod"+i%10);
        }
         hm =  c.getProducts();
        for(int i =0; i<10; i++) {
            assertEquals(10, (int) hm.get("prod" + i));
        }
        assertEquals(10,hm.size());
}

    @Test
    public void testset() {
    Map<String,Integer> hm = new HashMap<>();
    hm.put("prod1", 4);
    hm.put("prod2", 5);
    hm.put("prod3", 6);
    c.setProducts((HashMap<String, Integer>) hm);
    Map<String,Integer> hm2 =  c.getProducts();
    assertEquals(3, hm2.size());
    assertEquals(hm,hm2);


    }
    @Test
    public void testProduct() {
        Product p = new Product("hh", "hood","hood.jpg",29.90);
        assertEquals("hh", p.getProductId());
        assertEquals("hood", p.getName());
        assertEquals("hood.jpg", p.getImageFile());
        assertEquals(29.90, p.getPrice(), 0);
    }


}
