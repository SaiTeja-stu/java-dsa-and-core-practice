import java.util.Scanner;

class PatternSeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        pattern7(n);
        sc.close();
    }

    public static void pattern7(int n) {
        for (int i = 0; i < n; i++) {
            // 1. Print leading spaces: (n - i - 1)
            for (int s = 0; s < n - i - 1; s++) {
                System.out.print(" ");
            }
            // 2. Print stars: (2 * i + 1)
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            // 3. Move to next line
            System.out.println();
        }
    }
}