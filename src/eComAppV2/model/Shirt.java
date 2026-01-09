package eComAppV2.model;

/**
 * Shirt product
 */
public class Shirt extends Product {

    private final int size;
    private final String color;
    private final String type; // Half / Full

    public Shirt(String brand, double price, int size, String color, String type) {
        super(brand, price);
        this.size = size;
        this.color = color;
        this.type = type;
    }

    public int getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getType() {
        return type;
    }

    @Override
    public void buy() {
        if (!isAvailable()) {
            System.out.println("❌ Sorry! This shirt is currently out of stock.");
            return;
        }

        System.out.println("✅ Shirt purchased successfully!");
        System.out.println("🧥 Brand: " + getBrand() +
                           ", Size: " + size +
                           ", Color: " + color +
                           ", Type: " + type +
                           ", Price: ₹" + getPrice());
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Size: " + size +
                ", Color: " + color +
                ", Type: " + type;
    }
}
