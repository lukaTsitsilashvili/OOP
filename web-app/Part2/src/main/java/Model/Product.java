package Model;

public class Product {
    private String name;
    private String id;
    private String imageUrl;
    private double price;
    public Product(String name, String id, String imageUrl, double price) {
        this.name = name;
        this.id = id;
        this.imageUrl = imageUrl;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public double getPrice() {
        return price;
    }



}
