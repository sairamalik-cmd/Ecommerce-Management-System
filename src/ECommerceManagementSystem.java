
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ECommerceManagementSystem {
    private static ArrayList<Product> productCatalog = new ArrayList<>();
    private static ArrayList<Customer> customers = new ArrayList<>();
    private static Admin admin = new Admin(1, "System Admin");
    private static int orderIdCounter = 1;

    public static void main(String[] args) {
        // Add initial data
        productCatalog.add(new ElectronicProduct(1, "Laptop", 1000.00, 10, 2));
        productCatalog.add(new ElectronicProduct(2, "Smartphone", 700.00, 20, 1));
        productCatalog.add(new ElectronicProduct(3, "Tablet", 300.00, 15, 1));
        productCatalog.add(new ClothingProduct(4, "T-Shirt", 20.00, 50, "M", "Cotton"));
        productCatalog.add(new ClothingProduct(5, "Jeans", 50.00, 30, "L", "Denim"));
        productCatalog.add(new ClothingProduct(6, "Jacket", 80.00, 20, "XL", "Leather"));
        customers.add(new Customer(1, "Alice"));
        customers.add(new Customer(2, "Bob"));

        // Launch the GUI
        SwingUtilities.invokeLater(ECommerceManagementSystem::showMainMenu);
    }

    private static void showMainMenu() {
        JFrame frame = new JFrame("E-Commerce Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(4, 1));

        JButton viewProductsButton = new JButton("View Products");
        JButton placeOrderButton = new JButton("Place Order");
        JButton adminOptionsButton = new JButton("Admin Options");
        JButton exitButton = new JButton("Exit");

        viewProductsButton.addActionListener(e -> showProductCatalog(frame));
        placeOrderButton.addActionListener(e -> showPlaceOrder(frame));
        adminOptionsButton.addActionListener(e -> showAdminOptions(frame));
        exitButton.addActionListener(e -> System.exit(0));

        frame.add(viewProductsButton);
        frame.add(placeOrderButton);
        frame.add(adminOptionsButton);
        frame.add(exitButton);

        frame.setVisible(true);
    }

    private static void showProductCatalog(JFrame parent) {
        JFrame frame = new JFrame("Product Catalog");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 300);

        String[] columnNames = {"ID", "Name", "Price", "Stock"};
        String[][] data = new String[productCatalog.size()][4];
        for (int i = 0; i < productCatalog.size(); i++) {
            Product p = productCatalog.get(i);
            data[i][0] = String.valueOf(p.getId());
            data[i][1] = p.getName();
            data[i][2] = String.valueOf(p.getPrice());
            data[i][3] = String.valueOf(p.getStock());
        }

        JTable table = new JTable(data, columnNames);
        JScrollPane scrollPane = new JScrollPane(table);

        frame.add(scrollPane);
        frame.setVisible(true);
    }

    private static void showPlaceOrder(JFrame parent) {
        JFrame frame = new JFrame("Place Order");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel(new GridLayout(0, 2));

        JLabel customerIdLabel = new JLabel("Customer ID:");
        JTextField customerIdField = new JTextField();
        panel.add(customerIdLabel);
        panel.add(customerIdField);

        JLabel productIdLabel = new JLabel("Product ID:");
        JTextField productIdField = new JTextField();
        panel.add(productIdLabel);
        panel.add(productIdField);

        JLabel quantityLabel = new JLabel("Quantity:");
        JTextField quantityField = new JTextField();
        panel.add(quantityLabel);
        panel.add(quantityField);

        JButton addProductButton = new JButton("Add Product");
        JButton placeOrderButton = new JButton("Place Order");
        panel.add(addProductButton);
        panel.add(placeOrderButton);

        Order order = new Order(orderIdCounter++);

        addProductButton.addActionListener(e -> {
            int customerId = Integer.parseInt(customerIdField.getText());
            int productId = Integer.parseInt(productIdField.getText());
            int quantity = Integer.parseInt(quantityField.getText());

            Customer customer = findCustomerById(customerId);
            if (customer == null) {
                JOptionPane.showMessageDialog(frame, "Customer not found.");
                return;
            }

            Product product = findProductById(productId);
            if (product == null) {
                JOptionPane.showMessageDialog(frame, "Product not found.");
                return;
            }

            order.addProduct(product, quantity);
            JOptionPane.showMessageDialog(frame, "Product added to order.");
        });

        placeOrderButton.addActionListener(e -> {
            int customerId = Integer.parseInt(customerIdField.getText());
            Customer customer = findCustomerById(customerId);

            if (customer == null) {
                JOptionPane.showMessageDialog(frame, "Customer not found.");
                return;
            }

            customer.placeOrder(order);
            JOptionPane.showMessageDialog(frame, "Order placed successfully!");
            frame.dispose();
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    private static void showAdminOptions(JFrame parent) {
        JFrame frame = new JFrame("Admin Options");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JButton addProductButton = new JButton("Add Product");
        JButton removeProductButton = new JButton("Remove Product");

        addProductButton.addActionListener(e -> showAddProduct(frame));
        removeProductButton.addActionListener(e -> showRemoveProduct(frame));

        frame.setLayout(new GridLayout(2, 1));
        frame.add(addProductButton);
        frame.add(removeProductButton);

        frame.setVisible(true);
    }

    private static void showAddProduct(JFrame parent) {
        JFrame frame = new JFrame("Add Product");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel(new GridLayout(0, 2));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        panel.add(nameLabel);
        panel.add(nameField);

        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField();
        panel.add(priceLabel);
        panel.add(priceField);

        JLabel stockLabel = new JLabel("Stock:");
        JTextField stockField = new JTextField();
        panel.add(stockLabel);
        panel.add(stockField);

        JButton addButton = new JButton("Add");
        panel.add(addButton);

        addButton.addActionListener(e -> {
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int stock = Integer.parseInt(stockField.getText());

            Product newProduct = new Product(productCatalog.size() + 1, name, price, stock);
            admin.addProduct(productCatalog, newProduct);
            JOptionPane.showMessageDialog(frame, "Product added successfully!");
            frame.dispose();
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    private static void showRemoveProduct(JFrame parent) {
        JFrame frame = new JFrame("Remove Product");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 200);

        JPanel panel = new JPanel(new GridLayout(2, 2));

        JLabel productIdLabel = new JLabel("Product ID:");
        JTextField productIdField = new JTextField();
        panel.add(productIdLabel);
        panel.add(productIdField);

        JButton removeButton = new JButton("Remove");
        panel.add(removeButton);

        removeButton.addActionListener(e -> {
            int productId = Integer.parseInt(productIdField.getText());
            admin.removeProduct(productCatalog, productId);
            JOptionPane.showMessageDialog(frame, "Product removed successfully!");
            frame.dispose();
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    private static Customer findCustomerById(int customerId) {
        for (Customer customer : customers) {
            if (customer.getId() == customerId) {
                return customer;
            }
        }
        return null;
    }

    private static Product findProductById(int productId) {
        for (Product product : productCatalog) {
            if (product.getId() == productId) {
                return product;
            }
        }
        return null;
    }
}
