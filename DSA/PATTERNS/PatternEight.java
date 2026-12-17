import java.util.Scanner;

class PatternEight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        pattern8(n);
        sc.close();
    }

    public static void pattern8(int n) {
        for (int i = 0; i < n; i++) {
            // 1. Print leading spaces: i
            for (int s = 0; s < i; s++) {
                System.out.print(" ");
            }
            // 2. Print stars: 2 * (n - i) - 1
            for (int j = 0; j < 2 * (n - i) - 1; j++) {
                System.out.print("*");
            }
            // 3. Move to next line
            System.out.println();
        }
    }
}