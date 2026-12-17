import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        // 1. Read the number of test cases (T)
        int t = sc.nextInt();
 
        // 2. Loop T times for each test case
        for (int test = 0; test < t; test++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
 
            int small = Math.min(x, y);
            int large = Math.max(x, y);
            int sum = 0;
 
            for (int i = small + 1; i < large; i++) {
                if (i % 2 == 1) {
                    sum += i;
                }
            }
 
            System.out.println(sum);
        }
 
        sc.close();
    }
}
