package eComAppV2.model;

import java.util.Objects;

/**
 * Abstract base class for all products
 */
public abstract class Product implements Buyable {

    private final String brand;
    private double price;
    private boolean available;

    public Product(String brand, double price) {
        this.brand = brand;
        this.price = price;
        this.available = true; // by default product is available
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    // Business methods
    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public void markUnavailable() {
        this.available = false;
    }

    public void markAvailable() {
        this.available = true;
    }

    @Override
    public String toString() {
        return "Brand: " + brand +
               ", Price: ₹" + price +
               ", Available: " + (available ? "Yes" : "No");
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product other = (Product) obj;
        return Objects.equals(brand, other.brand)
                && Double.compare(price, other.price) == 0;
    }
}
