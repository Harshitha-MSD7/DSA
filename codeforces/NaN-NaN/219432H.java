// Problem: One rime
// Platform: codeforces
// Contest: Sheet-2-Loops
// Rating/Difficulty: Sheet-2-Loops
// Language: Java
// Verdict: Accepted
// URL: https://codeforces.com/group/MWSDmqGsZm/contest/219432/my
// Solved on: 2026-12-22T18:35:34.428Z

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt(); 
        
        for(int i = 2; i*i <= n; i++){
            if(n % i == 0){
                System.out.println("NO");
                return;
            }
        }
        
        System.out.println("YES");
        
        sc.close();
    }
}