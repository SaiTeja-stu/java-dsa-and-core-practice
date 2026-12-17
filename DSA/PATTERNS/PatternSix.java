import java.util.*;
class PatternSix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n value:");
        int n = sc.nextInt();
        pattern2(n); 
        sc.close();
    }

    public static void pattern2(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i ; j++) {
                System.out.print(j);
            }
            System.out.println(); 
        }
    }
}