package org.example.design.structural.decoratorPattern;

import java.util.Scanner;

public class EcommerceClientTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product product= new Laptop();

        // Dynamic add-ons
        System.out.println("Do you want Gift Wrap? (yes/no)");
        if(sc.next().equalsIgnoreCase("yes"))
        {
            product=new GiftWrapDecorator(product);
        }


        System.out.println("Do you want Extended Warranty? (yes/no)");
        if (sc.next().equalsIgnoreCase("yes")) {
            product = new WarrantyDecorator(product);
        }

        // Final product
        System.out.println("\nFinal Order: " + product.getDescription());
        System.out.println("Total Cost: ₹" + product.getCost());
    }
}




