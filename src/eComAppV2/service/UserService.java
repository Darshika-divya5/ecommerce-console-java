package eComAppV2.service;

import eComAppV2.cart.Cart;
import eComAppV2.exception.ProductNotFoundException;
import eComAppV2.model.Product;

import java.util.Scanner;

/**
 * Handles all user related operations and interactions
 */
public class UserService {

    private final ProductService productService;
    private final Cart cart;
    private final Scanner sc;

    public UserService(ProductService productService) {
        this.productService = productService;
        this.cart = new Cart();
        this.sc = new Scanner(System.in);
    }

    public void startUserMenu() {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== USER MENU =====");
            System.out.println("1. View All Products");
            System.out.println("2. Search Product by Type");
            System.out.println("3. Search Product by Price Range");
            System.out.println("4. Add Product to Cart");
            System.out.println("5. View Cart");
            System.out.println("6. Checkout");
            System.out.println("7. Exit");

            int choice;

            try {
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Please enter numbers only.");
                continue; // menu repeat
            }

            switch (choice) {
                case 1:
                    productService.viewAllProducts();
                    break;

                case 2:
                    searchByTypeFlow();
                    break;

                case 3:
                    searchByPriceFlow();
                    break;

                case 4:
                    addToCartFlow();
                    break;

                case 5:
                    cart.viewCart();
                    break;

                case 6:
                    cart.checkout();
                    break;

                case 7:
                    exit = true;
                    System.out.println("👋 Thank you for visiting! Have a great day!");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    // ---------------- Helper Methods ----------------

    private void searchByTypeFlow() {
        System.out.print("Enter product type (Shirt/Mobile/Laptop): ");
        String type = sc.nextLine();

        productService.searchByType(type);

        System.out.print("Didn't find what you were looking for? (Yes/No): ");
        String response = sc.nextLine();

        if (response.equalsIgnoreCase("yes")) {
            raiseProductRequest(type);
        }
    }

    private void searchByPriceFlow() {
        double min, max;

        try {
            System.out.print("Enter minimum price: ");
            min = Double.parseDouble(sc.nextLine());

            System.out.print("Enter maximum price: ");
            max = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Please enter valid numeric price.");
            return;
        }

        productService.searchByPrice(min, max);

        System.out.print("Didn't find a suitable product? (Yes/No): ");
        String response = sc.nextLine();

        if (response.equalsIgnoreCase("yes")) {
            System.out.print("Which product type are you looking for? ");
            String type = sc.nextLine();
            raiseProductRequest(type);
        }
    }

    private void addToCartFlow() {
        System.out.print("Enter Product ID to add to cart: ");
        String productId = sc.nextLine();

        try {
            Product product = productService.getProductById(productId);

            if (product == null) {
                throw new ProductNotFoundException("Product ID does not exist.");
            }

            cart.addToCart(productId, product);

        } catch (ProductNotFoundException e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    private void raiseProductRequest(String type) {
        double expectedPrice;

        try {
            System.out.print("Enter expected price: ");
            expectedPrice = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid price entered.");
            return;
        }

        productService.addProductRequest(type, expectedPrice);
    }
}
