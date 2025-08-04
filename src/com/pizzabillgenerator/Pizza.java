package com.pizzabillgenerator;
import java.util.Scanner;

class Pizza {
 private String size;
 private double basePrice;
 private boolean extraCheese;
 private boolean extraToppings;
 private final double cheesePrice = 50;   // Extra cheese cost
 private final double toppingsPrice = 70; // Extra toppings cost

 // Constructor
 public Pizza(String size) {
     this.size = size;
     setBasePrice();
     this.extraCheese = false;
     this.extraToppings = false;
 }

 // Set base price based on size
 private void setBasePrice() {
     switch (size.toLowerCase()) {
         case "small":
             basePrice = 200;
             break;
         case "medium":
             basePrice = 300;
             break;
         case "large":
             basePrice = 400;
             break;
         default:
             basePrice = 300; // Default to medium
     }
 }

 // Add extra cheese
 public void addExtraCheese() {
     this.extraCheese = true;
 }

 // Add extra toppings
 public void addExtraToppings() {
     this.extraToppings = true;
 }

 // Calculate final bill
 public double calculateBill() {
     double total = basePrice;
     if (extraCheese) total += cheesePrice;
     if (extraToppings) total += toppingsPrice;
     return total;
 }

 // Print bill
 public void printBill() {
     System.out.println("\n========= Pizza Bill =========");
     System.out.println("Size: " + size.toUpperCase());
     System.out.println("Base Price: ₹" + basePrice);
     if (extraCheese) System.out.println("Extra Cheese: ₹" + cheesePrice);
     if (extraToppings) System.out.println("Extra Toppings: ₹" + toppingsPrice);
     System.out.println("-----------------------------");
     System.out.println("Total: ₹" + calculateBill());
     System.out.println("==============================\n");
 }
}
