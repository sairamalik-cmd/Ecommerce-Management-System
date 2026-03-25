
class ClothingProduct extends Product {
    private String size;
    private String material;

    public ClothingProduct(int id, String name, double price, int stock, String size, String material) {
        super(id, name, price, stock);
        this.size = size;
        this.material = material;
    }

    @Override
    public void displayProduct() {
        super.displayProduct();
        System.out.println("Size: " + size + " | Material: " + material);
    }
}

