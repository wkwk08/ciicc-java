/*
 * Task 2: Print H3110 w0r1d 2.0 true Using Primitives
 */

public class Task2 {
    public static void main(String[] args) {
        byte zero = 0;
        short one = 1;
        int three = 3;
        float twoPointZero = 2.0f;
        char h = 'H';
        char w = 'w';
        char r = 'r';
        char d = 'd';
        boolean isTrue = true;

        String output = "" + h + three + one + one + zero + " " + w + zero + r + one + d + " " + twoPointZero + " " + isTrue;
        System.out.println(output);
    }
}