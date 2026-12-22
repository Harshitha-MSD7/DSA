// Problem: Sequence of Numbers and Sum
// Platform: codeforces
// Contest: Sheet-2-Loops
// Rating/Difficulty: Sheet-2-Loops
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/219432/my
// Solved on: 2026-12-22T22:02:46.114Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            
            if (n <= 0 || m <= 0) break;
            
            int min = Math.min(n,m);
            int max = Math.max(n,m);
        
            int sum = 0;
            
            for(int i = min; i <= max; i++){
                System.out.print(i + " ");
                sum += i;
            }
            
            System.out.println("sum =" + sum);
            
        }
        
    }
}