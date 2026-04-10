package com.pluralsight;

public class Receipt {
    public static void main(String[] args) {

        System.out.println();

        // Create variables for an item name (String) and item price (double)

        String itemName = ("Apple");
        double itemPrice = 2.367;
        // Create a quantity variable (int)
        int quantity = 3;

        // Build and print: EX. "You bought 3 apples for $7.10"

        System.out.println( "You bought " + quantity + " " + itemName + "s for $ " + itemPrice * 3);




    }
}

