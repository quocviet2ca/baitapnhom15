package baitaplon_shopthoitrang;

public class Product {
    private String id;
    private String name;
    private String category;
    private double price;
    private int quantity;
    private String size;
    private String color;
    private String description;
    
    public Product() {}
    
    public Product(String id, String name, String category, double price, int quantity, 
                   String size, String color, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.size = size;
        this.color = color;
        this.description = description;
    }
    
    // Getters và Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    @Override
    public String toString() {
        return String.format("%s - %s - %.0f VNĐ - SL: %d", id, name, price, quantity);
    }
}
