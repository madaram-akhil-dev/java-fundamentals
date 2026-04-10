package com.java.fundamentals;
import java.util.Scanner;

public class PrintEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter  The Input (1-100): ");
        int range = sc.nextInt();
        int number = 1;
        while (number <= range) {
            if (number % 2 == 0) {
                System.out.println(number);
            }
            number++;


        }
    }
}





