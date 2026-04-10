package com.java.fundamentals;
import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------------------------------------");
        System.out.println("Welcome To E-commerce App");
        System.out.println("--------------------------------------");
        System.out.println("Menu");
        System.out.println("1.Customer");
        System.out.println("2.Order");
        System.out.println("3.Product");
        System.out.println("4.Payment");
        System.out.println("5.Exit");

        System.out.println("Enter Your Input (1-5:)");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("----------------------------");
                System.out.println("Welcome to Customer Section");
                System.out.println("----------------------------");
                System.out.println("1.Signup");
                System.out.println("2.Login");
                int customerChoice = sc.nextInt();
                switch (customerChoice){
                    case 1:
                        System.out.println("Signup Successful");
                        break;
                    case 2:
                        System.out.println("Logged In Successfully");
                    default:
                        System.out.println("Invalid Customer Choice");
                }
                break;
            case 2:
                System.out.println("-------------------------");
                System.out.println("Welcome to Order Section");
                System.out.println("-------------------------");
                System.out.println("1.Place Order");
                System.out.println("2.View Order");
                System.out.println("3.Cancel Order");
                int orderChoice = sc.nextInt();
                switch (orderChoice){
                    case 1:
                        System.out.println("Order Placed Successfully");
                        break;
                    case 2:
                        System.out.println("Displaying Order Details");
                        break;
                    case 3:
                        System.out.println("Order Cancelled Successfully");
                        break;
                    default:
                        System.out.println("invalid Order Choice");

                }
                break;
            case 3:
                System.out.println("---------------------------");
                System.out.println("Welcome to Product Section");
                System.out.println("---------------------------");
                System.out.println("1.Add Product");
                System.out.println("2.Delete Product");
                System.out.println("3.Update Product");
                int productChoice = sc.nextInt();
                switch (productChoice){
                    case 1:
                        System.out.println("Product Added Successfully");
                        break;
                    case 2:
                        System.out.println("Product Updated Successfully");
                        break;
                    case 3:
                        System.out.println("Product Deleted Successfully");
                        break;
                    default:
                        System.out.println("Invalid Product Choice");

                }
                break;
            case 4:
                System.out.println("---------------------------");
                System.out.println("Welcome to Payment Section");
                System.out.println("---------------------------");
                System.out.println("1.Make Payment");
                System.out.println("2.View Payment Status");
                System.out.println("3.Refund");
                int paymentChoice = sc.nextInt();
                switch (paymentChoice){
                    case 1:
                        System.out.println("Payment Successful");
                        break;
                    case 2:
                        System.out.println("Payment Status: Completed");
                        break;
                    case 3:
                        System.out.println("Refund Processed Successfully");
                        break;
                    default:
                        System.out.println("Invalid Payment choice");
                }
                break;
            case 5:
                System.out.println("Exiting Application... Thank You!");
                break;
            default:
                System.out.println("Invalid Input");

        }
    }
}
