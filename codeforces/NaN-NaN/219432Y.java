// Problem: Easy Fibonacci
// Platform: codeforces
// Contest: Sheet-2-Loops
// Rating/Difficulty: Sheet-2-Loops
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/219432/my
// Solved on: 2026-12-22T23:54:22.952Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();

        int fib1 = 0;
        System.out.print(fib1 + " ");
        if(n==1){
            return;   
        }
        
        int fib2 = 1;
        System.out.print(fib2 + " ");
        
        for(int i = 3; i <= n; i++){
            int fib3 = fib1+fib2;
            System.out.print(fib3 + " ");
            fib1 = fib2;
            fib2 = fib3;
            
        }
        
    }
}