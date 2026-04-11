package com.java;
import java.util.Scanner;


public class BillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double price;
        int age;
        char membership;
        double membershipDiscount = 0;
        double ageDiscount = 0;

        System.out.println("Enter The Product Price:");
         price = sc.nextDouble();
         //membership discount
        System.out.println("Enter The Membership Type: G for Gold, S for Silver, B for Bronze, D for Diamond");
        membership = sc.next().charAt(0);
        System.out.println("Enter Customer Age: ");
        age = sc.nextInt();
        if (membership == 'G'|| membership == 'g'){
            membershipDiscount = 20;
        } else if (membership == 'S'|| membership == 's') {
            membershipDiscount = 15;
        } else if (membership == 'B'|| membership == 'b') {
            membershipDiscount = 10;
        } else if (membership == 'D'|| membership == 'd') {
            membershipDiscount = 50;
        } else {
            System.out.println("Invalid Membership! No discount applied. ");
        }
        //age discount
        if (age>65){
            ageDiscount = 10;
        } else if (age>=45 && age<=65) {
            ageDiscount = 8;
        } else if (age>=20 && age<=25) {
            ageDiscount = 5;
        } else {
            ageDiscount = 0;
        }
        //total discount
        double totalDiscount = membershipDiscount + ageDiscount;
        //discounted price
        double discountedPrice = price - (price*totalDiscount/100);
        // tax: state tax = 2.5; , central tax = 2.5; total = 5;
        double tax = discountedPrice * 5/100;
        // final price
        double finalPrice = discountedPrice + tax;
        System.out.println("Final Price After Discount And Tax :"  + finalPrice);
        // bill
        System.out.println("\n-------    BILL    -------");
        System.out.println("Original Price: " + price);
        System.out.println("Total Discount: " + totalDiscount + "%");
        System.out.println("Price After Discount: " + discountedPrice);
        System.out.println("Tax: " + tax);
        System.out.println("Final Price: " + finalPrice);
    }
}
