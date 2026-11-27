/*
 * Exercise 02: Variables
 *
 * Write a Java program that declares and initializes
 * variables for personal information and displays
 * their values on the console.
 */

public class Variables {

    public static void main(String[] args) {
        String strName = "Pedro Penduko";
        int intAge = 75;
        double dblHeight = 1.65;
        char chrGender = 'M';
        boolean boolIsTrainee = true;
        String strCourse = "Programming (Java) NC III";

        System.out.println("Name: " + strName);
        System.out.println("Age: " + intAge);
        System.out.println("Height: " + dblHeight);
        System.out.println("Gender: " + chrGender);
        System.out.println("Trainee: " + boolIsTrainee);
        System.out.println("Course: " + strCourse);
    }
}