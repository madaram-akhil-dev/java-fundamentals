package com.java.fundamentals;

public class Operators {
    public static void main(String[] args) {
        byte no1 = 100;
        byte no2;
        no2 = no1;
        System.out.println(no2);
        //Mathematical Operators
        //Operator Precedence
        int res = 10 + 20 - 30 * 40 / 50 % 60;
        System.out.println(res);
        //Type Casting
        byte b1 = 127;
        byte b2 = 127;
        short res1 = (short) (b1 + b2);
        System.out.println(res1);
        int num1 = 12345678;
        int num2 = 78945612;
        long sum = num1 + num2;
        System.out.println(sum);
        //Compound Assignment
        float discountPercentage = 10.5F;
        discountPercentage = discountPercentage + 5.5f;
        System.out.println(discountPercentage);
        int number1 = 10;
        int number2 = 20;
        int result = --number1 + ++number1 - number1-- + number1++ - --number2 + ++number2;
        System.out.println(result);
        System.out.println(number1);
        System.out.println(number2);
        //Relational Operators == != > < >= <= Comparing Purpose
        int a = 10;
        int b = 20;
        System.out.println("a:" + a + " b:" + b);
        System.out.println("a == b : " + (a == b));  // false
        System.out.println("a != b : " + (a != b));  // true
        System.out.println("a > b  : " + (a > b));   // false
        System.out.println("a < b  : " + (a < b));   // true
        System.out.println("a >= b : " + (a >= b));  // false
        System.out.println("a <= b : " + (a <= b));  // true
        //Logical Operators && || ^
        int age = 20;
        boolean hasLicense = true;
        // AND (&&)
        System.out.println("Can drive (age > 18 && hasLicense): "
                + (age > 18 && hasLicense));  // true
        // OR (||)
        System.out.println("Eligible for discount (age < 18 || age > 60): "
                + (age < 18 || age > 60));   // false
        // NOT (!)
        System.out.println("Does NOT have license: "
                + (!hasLicense));            // false


    }
}