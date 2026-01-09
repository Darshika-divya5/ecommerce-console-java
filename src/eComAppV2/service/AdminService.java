package eComAppV2.service;

import eComAppV2.model.*;

import java.util.Scanner;

/**
 * Handles all admin related operations
 */
public class AdminService {

    private final ProductService productService;
    private final Scanner sc;

    public AdminService(ProductService productService) {
        this.productService = productService;
        this.sc = new Scanner(System.in);
    }

    public void startAdminMenu() {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Mark Product Available / Unavailable");
            System.out.println("4. View User Product Requests");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addProductFlow();
                    break;

                case 2:
                    productService.viewAllProducts();
                    break;

                case 3:
                    updateAvailabilityFlow();
                    break;

                case 4:
                    productService.viewProductRequests();
                    break;

                case 5:
                    exit = true;
                    System.out.println("👋 Admin logged out.");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }

    // -------- Helper Flows --------

    private void addProductFlow() {
        System.out.print("Enter Product ID: ");
        String productId = sc.nextLine();

        System.out.println("Select Product Type:");
        System.out.println("1. Shirt");
        System.out.println("2. Mobile");
        System.out.println("3. Laptop");
        int typeChoice = Integer.parseInt(sc.nextLine());

        Product product = null;

        switch (typeChoice) {
            case 1:
                product = createShirt();
                break;
            case 2:
                product = createMobile();
                break;
            case 3:
                product = createLaptop();
                break;
            default:
                System.out.println("❌ Invalid product type.");
                return;
        }

        productService.addProduct(productId, product);
    }

    private void updateAvailabilityFlow() {
        System.out.print("Enter Product ID: ");
        String productId = sc.nextLine();

        Product product = productService.getProductById(productId);

        if (product == null) {
            System.out.println("❌ Product not found.");
            return;
        }

        System.out.println("1. Mark Available");
        System.out.println("2. Mark Unavailable");
        int choice = Integer.parseInt(sc.nextLine());

        if (choice == 1) {
            product.markAvailable();
            System.out.println("✅ Product marked as available.");
        } else if (choice == 2) {
            product.markUnavailable();
            System.out.println("🚫 Product marked as unavailable.");
        } else {
            System.out.println("❌ Invalid choice.");
        }
    }

    // -------- Product Creation --------

    private Shirt createShirt() {
        System.out.print("Brand: ");
        String brand = sc.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Size: ");
        int size = Integer.parseInt(sc.nextLine());
        System.out.print("Color: ");
        String color = sc.nextLine();
        System.out.print("Type (Half/Full): ");
        String type = sc.nextLine();

        return new Shirt(brand, price, size, color, type);
    }

    private Mobile createMobile() {
        System.out.print("Brand: ");
        String brand = sc.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("RAM (GB): ");
        int ram = Integer.parseInt(sc.nextLine());
        System.out.print("Storage (GB): ");
        int storage = Integer.parseInt(sc.nextLine());
        System.out.print("Color: ");
        String color = sc.nextLine();

        return new Mobile(brand, price, ram, storage, color);
    }

    private Laptop createLaptop() {
        System.out.print("Brand: ");
        String brand = sc.nextLine();
        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("RAM (GB): ");
        int ram = Integer.parseInt(sc.nextLine());
        System.out.print("Storage (GB): ");
        int storage = Integer.parseInt(sc.nextLine());
        System.out.print("Color: ");
        String color = sc.nextLine();

        return new Laptop(brand, price, ram, storage, color);
    }
}
