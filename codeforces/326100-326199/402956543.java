// Problem: I - Lucky Numbers
// Platform: codeforces
// Contest: 326175
// Rating/Difficulty: 326175
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/326175/my
// Solved on: 2026-12-20T14:50:10.059Z

import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Two digit int
        int num = sc.nextInt();
        // 56 % 10 = 6
        int digit1 = num%10;
        // 56/10 = 5
        num = num/10;
        int digit2 = num;
        
        if((digit1 % digit2 == 0) || (digit2 % digit1 == 0)){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
 
        
        sc.close();
    }
}