package eComAppV2.service;

import eComAppV2.model.Product;
import eComAppV2.model.ProductRequest;

import java.util.*;

/**
 * Handles all product related operations
 */
public class ProductService {

    private final Map<String, Product> products = new HashMap<>();
    private final List<ProductRequest> requests = new ArrayList<>();

    // Add product (Admin use)
    public void addProduct(String productId, Product product) {
        products.put(productId, product);
        System.out.println("✅ Product added successfully!");
    }

    // View all products
    public void viewAllProducts() {
        if (products.isEmpty()) {
            System.out.println("❌ No products available.");
            return;
        }

        System.out.println("📦 Available Products:");
        products.forEach((id, product) ->
                System.out.println(id + " -> " + product)
        );
    }

    // Get product by ID
    public Product getProductById(String productId) {
        return products.get(productId);
    }

    // Smart search by type
    public void searchByType(String type) {
        boolean found = false;

        for (Product product : products.values()) {
            if (product.getClass().getSimpleName().equalsIgnoreCase(type)
                    && product.isAvailable()) {
                System.out.println(product);
                found = true;
            }
        }

        if (!found) {
            System.out.println("❌ Sorry! No " + type + " products available right now.");
        }
    }

    // Search by price range (SMART)
    public void searchByPrice(double min, double max) {
        boolean found = false;

        for (Product product : products.values()) {
            if (product.getPrice() >= min && product.getPrice() <= max
                    && product.isAvailable()) {
                System.out.println(product);
                found = true;
            }
        }

        if (!found) {
            System.out.println("❌ No products found in this price range.");
        }
    }

    // Store user request if product not found
    public void addProductRequest(String type, double expectedPrice) {
        ProductRequest request = new ProductRequest(type, expectedPrice);
        requests.add(request);

        System.out.println("📌 Your request has been noted!");
        System.out.println("🙏 We will try to make this product available soon.");
    }

    // Admin can view all product requests
    public void viewProductRequests() {
        if (requests.isEmpty()) {
            System.out.println("📭 No product requests from users.");
            return;
        }

        System.out.println("📊 User Product Requests:");
        requests.forEach(System.out::println);
    }

    // Seed initial products (for demo)
    public Map<String, Product> getProducts() {
        return products;
    }
}
