import java.util.ArrayList;

class Order {
    private int orderId;
    private ArrayList<Product> products;
    private double totalAmount;

    public Order(int orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>();
        this.totalAmount = 0.0;
    }

    public int getOrderId() {
        return orderId;
    }

    public void addProduct(Product product, int quantity) {
        if (product.getStock() >= quantity) {
            products.add(product);
            totalAmount += product.getPrice() * quantity;
            product.setStock(product.getStock() - quantity);
        } else {
            System.out.println("Insufficient stock for product: " + product.getName());
        }
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Products in the Order:");
        for (Product product : products) {
            System.out.println("- " + product.getName() + " | Price: $" + product.getPrice());
        }
        System.out.printf("Total Amount: $%.2f\n", totalAmount);
    }
}