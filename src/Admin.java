import java.util.ArrayList;

class Admin extends User {
    public Admin(int id, String name) {
        super(id, name);
    }

    public void addProduct(ArrayList<Product> catalog, Product product) {
        catalog.add(product);
        System.out.println("Product added successfully: " + product.getName());
    }

    public void removeProduct(ArrayList<Product> catalog, int productId) {
        catalog.removeIf(product -> product.getId() == productId);
        System.out.println("Product removed successfully!");
    }
}

