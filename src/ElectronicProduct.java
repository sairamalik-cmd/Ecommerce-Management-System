
class ElectronicProduct extends Product {
    private int warrantyInYears;

    public ElectronicProduct(int id, String name, double price, int stock, int warrantyInYears) {
        super(id, name, price, stock);
        this.warrantyInYears = warrantyInYears;
    }

    @Override
    public void displayProduct() {
        super.displayProduct();
        System.out.println("Warranty: " + warrantyInYears + " years");
    }
}
