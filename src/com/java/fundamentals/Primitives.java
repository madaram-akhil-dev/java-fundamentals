package com.java.fundamentals;

public class Primitives {
    public static void main(String[] args) {
        //Primitives
        //byte
        //stores 1 byte of memory
        //range : -128 to 127
        byte age;
        byte subject1Marks, subject2Marks, subject3Marks, subject4marks, subject5Marks;
        byte discountPercentage;
        age=24;
        subject1Marks = 90;
        subject2Marks = 88;
        subject3Marks = 99;
        subject4marks = 88;
        subject5Marks = 97;
        System.out.println("Age: " +age);
        System.out.println("Subject 1 Marks: " + subject1Marks + " , Subject 2 Marks: " + subject2Marks + " , Subject 3 Marks: "+ subject3Marks + " ,Subject 4 Marks:" + subject4marks + " , Subject 5 Marks:" + subject5Marks);
        short totalMarks = 462;
        System.out.println("Total Marks: " +totalMarks);
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        //manufacturing year,days in expiry
        short manufacturingYear = 2022;
        short daysInExpiry =222;
        System.out.println("Manufacturing Year : " +manufacturingYear + " Days In Expiry: " +daysInExpiry);
        System.out.println("------------------------------------------------------------------------------------------------------------------------");
        /*
        salary
        bonus
        totalSalary
         */
        int salary = 30000;
        int bonus = 5000;
        int totalSalary = 420000;
        System.out.println("Salary Per Month: "+salary);
        System.out.println("Bonus every Month: "+bonus);
        System.out.println("TotalSalary Including Bonus: "+totalSalary);
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        /* long 8 bytes
         */
        long mobileNo = 9866476371L;
        long aadharNumber = 408202550698L;
        long insuranceCover = 5000000L;
        System.out.println("Moblie Number: "+mobileNo);
        System.out.println("Aadhar Number: "+aadharNumber);
        System.out.println("Insurance Cover: "+insuranceCover);
        /* float 4 bytes
         */
        float temperature = 36.7f;
        System.out.println("Temperatute : " + temperature);
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        /* double 8 bytes
         */
        double employeeSalary = 45000.75;
        double price = 9999.99;
        double measurement = 30.45;
        System.out.println("Employee Salary: " + employeeSalary + " Price: " + price + " Measurement: " + measurement);
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        /* char 2 bytes
         */
        char grade = 'A';
        System.out.println("Grade: " + grade);
        /* boolean true/false

         */
        boolean isActive = true;
        System.out.println("Is Active " + isActive);
        System.out.println("------------------------------------------------------------------------------------------------------------------------0");

    }
}