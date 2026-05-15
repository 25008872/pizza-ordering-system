/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pizzaorder;

/**
 *
 * @author muhashela Masindi
 */
import java.util.Scanner; 

public class PizzaOrder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 

        // 1. Greet the customer
        System.out.println("Hello! Welcome to the Pizza Shop!");

        // 2. Choose pizza size
        System.out.println("What size pizza would you like? (small, medium, large, extra large)");
        String size = input.nextLine();

        // 3. Choose a crust
        System.out.println("What type of crust do you want? (thin crust or stuffed crust)");
        String crust = input.nextLine();

        // 4. Select toppings
        System.out.println("Pick your toppings ( pepperoni, mushrooms, onions, sausage, extra cheese, pineapple, spinach, chicken):");
        String toppings = input.nextLine();
        
         // 5. Order quantity
        System.out.println("How many pizzas would you like?");
        int quantity = input.nextInt();
        input.nextLine();

        // 6. Delivery or pickup
        System.out.println("Do you want delivery or pickup?");
        String method = input.nextLine();

        // 7. Show order summary
        System.out.println("Here is your order summary:");
        System.out.println("Size: " + size);
        System.out.println("Crust: " + crust);
        System.out.println("Toppings: " + toppings);
        System.out.println("Quantity: " + quantity);
        System.out.println("Method: " + method);

        System.out.println("Thank you for your order!");

      
    }


        

       
        
    }

