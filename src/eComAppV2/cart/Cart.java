package eComAppV2.cart;

import eComAppV2.model.Product;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Cart class represents user's shopping cart
 */
public class Cart {

    private final Map<String, Product> items = new LinkedHashMap<>();

    // Add product to cart
    public void addToCart(String productId, Product product) {
        if (!product.isAvailable()) {
            System.out.println("❌ This product is currently unavailable.");
            return;
        }

        items.put(productId, product);
        System.out.println("✅ Product added to cart successfully!");
        System.out.println("🛒 Total items in cart: " + items.size());
    }

    // Remove product from cart
    public void removeFromCart(String productId) {
        if (items.remove(productId) != null) {
            System.out.println("🗑️ Product removed from cart.");
        } else {
            System.out.println("❌ Product not found in cart.");
        }
    }

    // View cart
    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("🛒 Your cart is empty.");
            return;
        }

        System.out.println("🛍️ Items in your cart:");
        items.forEach((id, product) ->
                System.out.println(id + " -> " + product)
        );
    }

    // Checkout
    public void checkout() {
        if (items.isEmpty()) {
            System.out.println("❌ Cart is empty. Nothing to checkout.");
            return;
        }

        System.out.println("💳 Processing your order...");
        double totalAmount = 0;

        for (Product product : items.values()) {
            product.buy();
            totalAmount += product.getPrice();
        }

        items.clear();
        System.out.println("🎉 Order placed successfully!");
        System.out.println("💰 Total Amount Paid: ₹" + totalAmount);
        System.out.println("🙏 Thank you for shopping with us!");
    }

    // Check if cart is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
