/**
 * Lesson 1: Java Basics from Scratch
 * Topics: Program structure, main method, primitive data types, String,
 *         type casting, operators, conditionals, and loops.
 *
 * Run in terminal:
 *   javac 01_Java_Basics/Lesson01_HelloAndTypes.java
 *   java -cp 01_Java_Basics Lesson01_HelloAndTypes
 */
public class Lesson01_HelloAndTypes {

    public static void main(String[] args) {
        // 1. Printing output
        System.out.println("=== Lesson 1: Java from Scratch ===");

        // 2. Primitive Data Types (stored directly as values)
        int age = 22;                    // 32-bit integer (-2B to +2B)
        long population = 8_000_000_000L; // 64-bit integer (note the 'L' suffix)
        double cgpa = 8.75;              // 64-bit decimal (default for decimals)
        boolean isReady = true;          // true or false
        char grade = 'A';                // single 16-bit Unicode character

        // Reference type: String (sequence of characters)
        String targetRole = "SDE-1";

        System.out.println("Target: " + targetRole + " | Age: " + age + " | CGPA: " + cgpa);
        System.out.println("Population: " + population + " | Grade: " + grade + " | Ready: " + isReady);

        // 3. Type Casting
        int wholeCgpa = (int) cgpa; // Narrowing cast (manual): 8.75 -> 8 (truncates decimal)
        double exactAge = age;      // Widening cast (automatic): 22 -> 22.0
        System.out.println("Narrowed CGPA: " + wholeCgpa + ", Widened Age: " + exactAge);

        // 4. Conditionals (if / else if / else)
        int problemsSolvedToday = 3;
        if (problemsSolvedToday >= 3) {
            System.out.println("Great job! Daily DSA target met.");
        } else if (problemsSolvedToday >= 1) {
            System.out.println("Good start, try to reach 3 problems.");
        } else {
            System.out.println("Time to open LeetCode!");
        }

        // 5. Loops (for loop & while loop)
        System.out.print("Countdown to April readiness (months): ");
        for (int month = 1; month <= 5; month++) {
            System.out.print(month + " ");
        }
        System.out.println();

        // 6. Calling a helper method
        int sum = sumUpTo(5);
        System.out.println("Sum of 1..5 = " + sum);
    }

    // Method: takes an int n, returns the sum 1 + 2 + ... + n
    public static int sumUpTo(int n) {
        int total = 0;
        int i = 1;
        while (i <= n) {
            total += i;
            i++;
        }
        return total;
    }
}
