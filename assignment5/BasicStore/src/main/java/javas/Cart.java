package javas;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    HashMap<String, Integer> products ;
    public Cart() {
        products = new HashMap<>();
    }
    public void addProduct(String productName) {
        products.put(productName,products.getOrDefault(productName,0)+1);
    }
    public Map<String, Integer> getProducts() {
        return  Collections.unmodifiableMap(products);
    }
    public void setProducts(HashMap<String, Integer> products) {
        this.products = new HashMap<>(products);
    }
}
