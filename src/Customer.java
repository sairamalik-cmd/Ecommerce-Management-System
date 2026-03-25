import java.util.ArrayList;

class Customer extends User {
    private ArrayList<Order> orders;

    public Customer(int id, String name) {
        super(id, name);
        this.orders = new ArrayList<>();
    }

    public void placeOrder(Order order) {
        orders.add(order);
        System.out.println("Order placed successfully!");
    }

    public void displayOrders() {
        System.out.println("Order History:");
        for (Order order : orders) {
            order.displayOrder();
        }
    }
}