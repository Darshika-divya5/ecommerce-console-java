package eComAppV2;

import eComAppV2.model.*;
import eComAppV2.service.*;

import java.util.Scanner;

/**
 * Application entry point
 */
public class MainApp {

    public static void main(String[] args) {

        System.out.println("===================================");
        System.out.println("🛍️  Welcome to E-Commerce Console App");
        System.out.println("===================================");

        Scanner sc = new Scanner(System.in);

        // Shared service
        ProductService productService = new ProductService();

        // Seed initial products
        seedProducts(productService);

        // Services
        AdminService adminService = new AdminService(productService);
        UserService userService = new UserService(productService);

        boolean exit = false;

        while (!exit) {
            System.out.println("\nLogin as:");
            System.out.println("- Admin");
            System.out.println("- User");
            System.out.println("- Exit");

            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("admin")) {
                System.out.println("🔐 Admin Login Successful");
                adminService.startAdminMenu();

            } else if (choice.equalsIgnoreCase("user")) {
                System.out.println("👤 User Login Successful");
                userService.startUserMenu();

            } else if (choice.equalsIgnoreCase("exit")) {
                exit = true;
                System.out.println("👋 Thank you for using the application!");

            } else {
                System.out.println("❌ Invalid choice. Please type Admin, User, or Exit.");
            }
        }

        sc.close();
    }

    /**
     * Adds initial products to the system
     */
    private static void seedProducts(ProductService productService) {

        productService.addProduct("P101",
                new Shirt("Polo", 1999, 40, "Blue", "Full"));

        productService.addProduct("P102",
                new Mobile("Samsung", 15999, 6, 128, "Black"));

        productService.addProduct("P103",
                new Laptop("Dell", 55999, 8, 512, "Silver"));

        productService.addProduct("P104",
                new Shirt("Levis", 2499, 42, "White", "Half"));

        productService.addProduct("P105",
                new Mobile("Apple", 69999, 8, 256, "White"));
    }
}
