package baitaplon_shopthoitrang;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Order {
    private String orderId;
    private String customerId;
    private String customerName;
    private Date orderDate;
    private double totalAmount;
    private String status;
    private List<OrderItem> items;
    
    public Order() {
        this.items = new ArrayList<>();
        this.orderDate = new Date();
        this.status = "Chờ xử lý";
    }
    
    public Order(String orderId, String customerId, String customerName) {
        this();
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerName = customerName;
    }
    
    // Inner class cho OrderItem
    public static class OrderItem {
        private String productId;
        private String productName;
        private int quantity;
        private double price;
        
        public OrderItem() {}
        
        public OrderItem(String productId, String productName, int quantity, double price) {
            this.productId = productId;
            this.productName = productName;
            this.quantity = quantity;
            this.price = price;
        }
        
        // Getters và Setters
        public String getProductId() { return productId; }
        public void setProductId(String productId) { this.productId = productId; }
        
        public String getProductName() { return productName; }
        public void setProductName(String productName) { this.productName = productName; }
        
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        
        public double getSubtotal() { return quantity * price; }
    }
    
    // Methods
    public void addItem(OrderItem item) {
        items.add(item);
        calculateTotal();
    }
    
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            calculateTotal();
        }
    }
    
    private void calculateTotal() {
        totalAmount = 0;
        for (OrderItem item : items) {
            totalAmount += item.getSubtotal();
        }
    }
    
    // Getters và Setters
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    
    public Date getOrderDate() { return orderDate; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { 
        this.items = items; 
        calculateTotal();
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s - %.0f VNĐ - %s", orderId, customerName, totalAmount, status);
    }
}
