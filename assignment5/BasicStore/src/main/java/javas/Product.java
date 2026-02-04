package javas;

public class Product {
    private String productId, name,imageFile;
    private double price;
   public  Product(String productId, String name, String imageFile, double price) {
        this.productId = productId;
        this.name = name;
        this.imageFile = imageFile;
        this.price = price;
    }
    public String getProductId() {
        return productId;
    }
    public String getName() {
        return name;

    }
    public String getImageFile() {
        return imageFile;
    }
    public double getPrice() {
        return price;
    }
}
