/*
 * Exercise 03: Data Types
 *
 * Write a Java program that declares and initializes
 * one variable for each of the 8 primitive data types
 * and a String, then displays their values on the console.
 */

public class DataTypes {
    public static void main(String[] args) {
        byte age = 127;
        short year = 2026;
        int salary = 25_000;
        long views = 1_200_000_000L;
        float price = 99.50f;
        double rating = 4.85;
        char grade = 'A';
        boolean isActive = true;

        String name = "Blanco";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Year: " + year);
        System.out.println("Salary: " + salary);
        System.out.println("Views: " + views);
        System.out.println("Price: " + price);
        System.out.println("Rating: " + rating);
        System.out.println("Grade: " + grade);
        System.out.println("Active: " + isActive);
    }
}