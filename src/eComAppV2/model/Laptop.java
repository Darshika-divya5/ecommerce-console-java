package eComAppV2.model;

/**
 * Laptop product
 */
public class Laptop extends Product {

    private final int ram;
    private final int storage;
    private final String color;

    public Laptop(String brand, double price, int ram, int storage, String color) {
        super(brand, price);
        this.ram = ram;
        this.storage = storage;
        this.color = color;
    }

    public int getRam() {
        return ram;
    }

    public int getStorage() {
        return storage;
    }

    public String getColor() {
        return color;
    }

    @Override
    public void buy() {
        if (!isAvailable()) {
            System.out.println("❌ Sorry! This laptop is currently out of stock.");
            return;
        }

        System.out.println("💻 Laptop purchased successfully!");
        System.out.println("Brand: " + getBrand() +
                           ", RAM: " + ram + "GB" +
                           ", Storage: " + storage + "GB" +
                           ", Color: " + color +
                           ", Price: ₹" + getPrice());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", RAM: " + ram + "GB" +
                ", Storage: " + storage + "GB" +
                ", Color: " + color;
    }
}
