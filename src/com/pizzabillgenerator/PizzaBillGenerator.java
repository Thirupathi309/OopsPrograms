package com.pizzabillgenerator;
import java.util.Scanner;


public class PizzaBillGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🍕 Welcome to Pizza Hut 🍕");
        System.out.print("Enter Pizza Size (Small/Medium/Large): ");
        String size = scanner.nextLine();

        System.out.print("Do you want a Deluxe Pizza? (yes/no): ");
        String deluxeChoice = scanner.nextLine();

        Pizza pizza;
        if (deluxeChoice.equalsIgnoreCase("yes")) {
            pizza = new DeluxePizza(size);
            System.out.println("✅ Deluxe Pizza Selected (Includes Extra Cheese & Toppings)");
        } else {
            pizza = new Pizza(size);
            System.out.print("Add Extra Cheese? (yes/no): ");
            if (scanner.nextLine().equalsIgnoreCase("yes")) pizza.addExtraCheese();

            System.out.print("Add Extra Toppings? (yes/no): ");
            if (scanner.nextLine().equalsIgnoreCase("yes")) pizza.addExtraToppings();
        }

        // Print the final bill
        pizza.printBill();
        scanner.close();
    }
}